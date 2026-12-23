package com.tinsurance.app.operator

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tinsurance.app.data.ApiException
import com.tinsurance.app.data.OperatorQueueFilters
import com.tinsurance.app.data.OperatorClaimCommand
import com.tinsurance.app.data.OperatorWorkApi
import io.ktor.http.HttpStatusCode
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.tinsurance.api.ClaimStatus
import ru.tinsurance.api.OperatorAvailability
import ru.tinsurance.api.Page
import ru.tinsurance.api.operator.ClaimCard
import ru.tinsurance.api.operator.DirectionDto
import ru.tinsurance.api.operator.QueueItem
import ru.tinsurance.api.operator.ReviewResultRequest

internal sealed interface OperatorLoad<out T> {
    data object Loading : OperatorLoad<Nothing>
    data class Ready<T>(val value: T) : OperatorLoad<T>
    data class Failed(val message: String) : OperatorLoad<Nothing>
}

internal data class OperatorCardState(
    val id: Long,
    val number: String,
    val result: OperatorLoad<ClaimCard> = OperatorLoad.Loading,
)

internal data class OperatorViewState(
    val filters: OperatorQueueFilters = OperatorQueueFilters(),
    val page: OperatorLoad<Page<QueueItem>> = OperatorLoad.Loading,
    val directions: OperatorLoad<List<DirectionDto>> = OperatorLoad.Loading,
    val card: OperatorCardState? = null,
    val offset: Long = 0,
    val action: OperatorLoad<Unit>? = null,
    val availability: OperatorAvailability? = null,
    val savingAvailability: Boolean = false,
    val availabilityError: String? = null,
)

internal class OperatorViewModel(
    private val api: OperatorWorkApi,
    initialAvailability: OperatorAvailability? = null,
    private val onSessionExpired: suspend (String?) -> Unit,
) : ViewModel() {
    private val _state = MutableStateFlow(OperatorViewState(availability = initialAvailability))
    val state = _state.asStateFlow()
    private var queueJob: Job? = null
    private var directionsJob: Job? = null
    private var cardJob: Job? = null
    private val photoCache = linkedMapOf<Long, ByteArray>()
    private var selectionGeneration = 0L

    init {
        loadQueue(0)
        loadDirections()
    }

    fun filter(filters: OperatorQueueFilters) {
        val previous = _state.value.filters
        if (previous == filters) return
        _state.update { it.copy(filters = filters) }
        loadQueue(0, debounceSearch = previous.search != filters.search)
    }

    fun refreshQueue() {
        loadQueue(_state.value.offset)
        if (_state.value.directions is OperatorLoad.Failed) loadDirections()
    }

    fun setAvailability(availability: OperatorAvailability) {
        val current = _state.value
        if (current.savingAvailability || current.availability == availability) return
        _state.update { it.copy(savingAvailability = true, availabilityError = null) }

        viewModelScope.launch {
            try {
                val user = api.setAvailability(availability)
                ensureActive()
                _state.update { it.copy(availability = user.availability) }
                refreshQueue()
                val openCard = (_state.value.card?.result as? OperatorLoad.Ready)?.value
                if (user.availability == OperatorAvailability.ONLINE && openCard?.status == ClaimStatus.QUEUED) refreshCard()
            } catch (error: ApiException) {
                handleAuthError(error)
                if (!error.unauthorized) {
                    _state.update {
                        it.copy(availabilityError = error.message ?: "Не удалось изменить статус смены")
                    }
                }
            } finally {
                _state.update { it.copy(savingAvailability = false) }
            }
        }
    }

    fun nextPage() {
        val page = (_state.value.page as? OperatorLoad.Ready)?.value ?: return
        val next = page.offset + page.limit
        if (next < page.total) loadQueue(next)
    }

    fun previousPage() {
        val offset = _state.value.offset
        if (offset > 0) loadQueue((offset - PageSize).coerceAtLeast(0))
    }

    fun openClaim(item: QueueItem) = loadCard(OperatorCardState(item.id, item.claimNumber))

    fun refreshCard() {
        _state.value.card?.let { loadCard(it.copy(result = OperatorLoad.Loading)) }
    }

    fun closeCard() {
        cardJob?.cancel()
        resetPhotoCache()
        _state.update { it.copy(card = null) }
    }

    fun clearActionFeedback() {
        _state.update { if (it.action == OperatorLoad.Loading) it else it.copy(action = null) }
    }

    fun perform(claimId: Long, command: OperatorClaimCommand) = perform(claimId, listOf(command))

    fun perform(claimId: Long, commands: List<OperatorClaimCommand>) {
        if (commands.isEmpty()) return
        performAction(claimId, openFromQueue = commands.first() == OperatorClaimCommand.Take) { publish ->
            for (command in commands) publish(api.execute(claimId, command))
        }
    }

    fun complete(claimId: Long, result: ReviewResultRequest) {
        val selected = (_state.value.card?.result as? OperatorLoad.Ready)?.value ?: return
        if (selected.id != claimId) return
        val normalized = ReviewResultRequest(result.summary.trim(), result.clientComment.trim())
        performAction(claimId) { publish ->
            val current = selected.currentReviewDecision()
            val decision = if (current?.reviewResult() == normalized) current else {
                val saved = api.execute(claimId, OperatorClaimCommand.SaveReviewResult(normalized))
                publish(saved)
                saved.currentReviewDecision()
            } ?: throw ApiException(HttpStatusCode.Conflict.value, "Не удалось подтвердить сохранение итога")
            publish(api.execute(claimId, OperatorClaimCommand.Complete(decision.id)))
        }
    }

    private fun performAction(
        claimId: Long,
        openFromQueue: Boolean = false,
        work: suspend ((ClaimCard) -> Unit) -> Unit,
    ) {
        if (_state.value.action == OperatorLoad.Loading) return
        val generation = selectionGeneration
        _state.update { it.copy(action = OperatorLoad.Loading) }

        viewModelScope.launch {
            try {
                work { updated ->
                    coroutineContext.ensureActive()
                    if (_state.value.card?.id == claimId || (openFromQueue && selectionGeneration == generation)) {
                        cardJob?.cancel()
                        showUpdatedCard(updated)
                    }
                }
                _state.update { it.copy(action = OperatorLoad.Ready(Unit)) }
                refreshQueue()
            } catch (error: ApiException) {
                handleAuthError(error)
                if (error.unauthorized) return@launch
                reconcileCard(claimId)
                refreshQueue()
                _state.update { it.copy(action = OperatorLoad.Failed(error.message ?: "Не удалось выполнить действие")) }
            }
        }
    }

    private suspend fun reconcileCard(claimId: Long) {
        if (_state.value.card?.id != claimId) return
        val generation = selectionGeneration
        val latest = load { api.claim(claimId) }
        currentCoroutineContext().ensureActive()
        if (latest is OperatorLoad.Ready && selectionGeneration == generation) {
            cardJob?.cancel()
            showUpdatedCard(latest.value)
        }
    }

    private fun showUpdatedCard(card: ClaimCard) {
        _state.update { it.copy(card = OperatorCardState(card.id, card.claimNumber, OperatorLoad.Ready(card))) }
    }

    suspend fun photoPreview(claimId: Long, fileId: Long): ByteArray {
        val generation = selectionGeneration
        if (_state.value.card?.id == claimId) {
            photoCache.remove(fileId)?.let {
                photoCache[fileId] = it
                return it
            }
        }
        val bytes = attachment(claimId, fileId)
        currentCoroutineContext().ensureActive()
        if (generation == selectionGeneration && _state.value.card?.id == claimId && bytes.size <= PhotoCacheBytes) {
            photoCache[fileId] = bytes
            while (photoCache.size > MaxCachedPhotos || photoCache.values.sumOf { it.size } > PhotoCacheBytes) {
                photoCache.remove(photoCache.keys.first())
            }
        }
        return bytes
    }

    private fun resetPhotoCache() {
        photoCache.clear()
        selectionGeneration++
    }

    suspend fun audit(claimId: Long, limit: Int, offset: Long) = try {
        OperatorLoad.Ready(api.audit(claimId, limit, offset))
    } catch (error: ApiException) {
        handleAuthError(error)
        OperatorLoad.Failed(error.message ?: "Не удалось загрузить журнал")
    }

    suspend fun attachment(claimId: Long, fileId: Long): ByteArray = try {
        api.attachment(claimId, fileId)
    } catch (error: ApiException) {
        handleAuthError(error)
        throw error
    }

    private fun loadQueue(offset: Long, debounceSearch: Boolean = false) {
        queueJob?.cancel()
        val filters = _state.value.filters
        _state.update { it.copy(offset = offset, page = OperatorLoad.Loading) }
        queueJob = viewModelScope.launch {
            if (debounceSearch) delay(250)
            val result = load { api.queue(filters, PageSize, offset) }
            ensureActive()
            _state.update { it.copy(page = result) }
        }
    }

    private fun loadDirections() {
        directionsJob?.cancel()
        _state.update { it.copy(directions = OperatorLoad.Loading) }
        directionsJob = viewModelScope.launch {
            val result = load(api::directions)
            ensureActive()
            _state.update { it.copy(directions = result) }
        }
    }

    private fun loadCard(card: OperatorCardState) {
        cardJob?.cancel()
        resetPhotoCache()
        _state.update { it.copy(card = card) }
        cardJob = viewModelScope.launch {
            val result = load { api.claim(card.id) }
            ensureActive()
            _state.update { it.copy(card = card.copy(result = result)) }
        }
    }

    private suspend fun <T> load(request: suspend () -> T): OperatorLoad<T> = try {
        OperatorLoad.Ready(request())
    } catch (error: ApiException) {
        handleAuthError(error)
        OperatorLoad.Failed(error.message ?: "Не удалось загрузить данные")
    }

    private suspend fun handleAuthError(error: ApiException) {
        currentCoroutineContext().ensureActive()
        if (error.unauthorized) onSessionExpired(error.message)
    }

    private companion object {
        const val PageSize = 5
        const val PhotoCacheBytes = 16 * 1024 * 1024
        const val MaxCachedPhotos = 4
    }
}
