package com.tinsurance.app.admin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tinsurance.app.data.AdminApi
import com.tinsurance.app.data.ApiException
import com.tinsurance.app.data.OperatorClaimCommand
import com.tinsurance.app.data.OperatorQueueFilters
import com.tinsurance.app.data.QueueAssignment
import com.tinsurance.app.operator.OperatorLoad
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.tinsurance.api.ClaimStatus
import ru.tinsurance.api.Page
import ru.tinsurance.api.operator.AssignClaimRequest
import ru.tinsurance.api.operator.ClaimCard
import ru.tinsurance.api.operator.DashboardDto
import ru.tinsurance.api.operator.DirectionDto
import ru.tinsurance.api.operator.OperatorDto
import ru.tinsurance.api.operator.QueueItem

internal data class AdminViewState(
    val dashboard: OperatorLoad<DashboardDto> = OperatorLoad.Loading,
    val directions: List<DirectionDto> = emptyList(),
    val operators: OperatorLoad<List<OperatorDto>> = OperatorLoad.Loading,
    val filters: OperatorQueueFilters = OperatorQueueFilters(),
    val queue: OperatorLoad<Page<QueueItem>> = OperatorLoad.Loading,
    val candidatePage: OperatorLoad<Page<QueueItem>> = OperatorLoad.Loading,
    val selected: List<QueueItem> = emptyList(),
    val assigning: Boolean = false,
    val assignedCount: Int = 0,
    val assignmentError: String? = null,
) {
    val directionNames: Map<String, String> get() = directions.associate { it.code to it.name }
}

internal val QueueItem.canAssign: Boolean
    get() = when (status) {
        ClaimStatus.QUEUED -> assignedOperatorId == null
        ClaimStatus.ASSIGNED, ClaimStatus.IN_REVIEW -> true
        else -> false
    }

internal class AdminViewModel(
    private val api: AdminApi,
    private val onSessionExpired: suspend (String?) -> Unit,
) : ViewModel() {
    private val _state = MutableStateFlow(AdminViewState())
    val state = _state.asStateFlow()

    private var dashboardJob: Job? = null
    private var operatorsJob: Job? = null
    private var queueJob: Job? = null
    private var candidatesJob: Job? = null
    private var directionsJob: Job? = null
    private var queueOffset = 0L
    private var candidatesOffset = 0L
    private var sessionExpired = false

    init {
        refreshDashboard()
        loadQueue(0)
    }

    fun refreshDashboard() {
        refreshDirections()
        dashboardJob?.cancel()
        _state.update { it.copy(dashboard = OperatorLoad.Loading) }
        dashboardJob = viewModelScope.launch {
            val result = read { api.dashboard() }
            ensureActive()
            _state.update { it.copy(dashboard = result) }
        }
    }

    fun refreshOperators() {
        operatorsJob?.cancel()
        _state.update { it.copy(operators = OperatorLoad.Loading) }
        operatorsJob = viewModelScope.launch {
            val result = read { api.operators() }
            ensureActive()
            _state.update { it.copy(operators = result) }
        }
    }

    fun filter(filters: OperatorQueueFilters) {
        val previous = state.value.filters
        if (previous == filters) return
        _state.update { it.copy(filters = filters) }
        loadQueue(0, debounceSearch = previous.search != filters.search)
    }

    fun refreshQueue() {
        refreshDirections()
        loadQueue(queueOffset)
    }

    fun refreshCandidates() = loadCandidates(candidatesOffset)

    fun loadCandidates(offset: Long) {
        candidatesJob?.cancel()
        candidatesOffset = offset
        _state.update { it.copy(candidatePage = OperatorLoad.Loading) }
        candidatesJob = viewModelScope.launch {
            val result = read { fetchPage(CandidateFilters, offset) }
            ensureActive()
            if (result is OperatorLoad.Ready) candidatesOffset = result.value.offset
            _state.update { current ->
                current.copy(candidatePage = result, selected = current.updatedSelection(result))
            }
        }
    }

    suspend fun claim(id: Long): OperatorLoad<ClaimCard> = read { api.claim(id) }

    suspend fun audit(claimId: Long, limit: Int, offset: Long) = read { api.audit(claimId, limit, offset) }

    suspend fun execute(claimId: Long, command: OperatorClaimCommand): ClaimCard = try {
        api.execute(claimId, command).also {
            refreshDashboard()
            refreshQueue()
            if (state.value.operators is OperatorLoad.Ready) refreshOperators()
        }
    } catch (error: ApiException) {
        expireSession(error)
        throw error
    }

    suspend fun attachment(claimId: Long, fileId: Long): ByteArray = try {
        api.attachment(claimId, fileId)
    } catch (error: ApiException) {
        expireSession(error)
        throw error
    }

    fun nextPage() {
        val page = (state.value.queue as? OperatorLoad.Ready)?.value ?: return
        val next = page.offset + page.limit
        if (next < page.total) loadQueue(next)
    }

    fun previousPage() {
        if (queueOffset > 0) loadQueue((queueOffset - PageSize).coerceAtLeast(0))
    }

    fun select(item: QueueItem, checked: Boolean = true) {
        if (state.value.assigning || !item.canAssign) return
        _state.update { current ->
            val selected = if (checked) (current.selected + item).distinctBy { it.id }
                else current.selected.filterNot { it.id == item.id }
            current.copy(selected = selected, assignedCount = 0, assignmentError = null)
        }
    }

    fun clearSelection() {
        if (!state.value.assigning) {
            _state.update { it.copy(selected = emptyList(), assignedCount = 0, assignmentError = null) }
        }
    }

    fun assign(operatorId: Long, reason: String) {
        val current = state.value
        val operators = (current.operators as? OperatorLoad.Ready)?.value.orEmpty()
        if (current.assigning || current.selected.isEmpty() || reason.isBlank() ||
            operators.none { it.id == operatorId } || current.selected.any { it.assignedOperatorId == operatorId }
        ) return

        _state.update { it.copy(assigning = true, assignedCount = 0, assignmentError = null) }
        val request = AssignClaimRequest(operatorId, reason.trim())
        viewModelScope.launch {
            var claimNumber = ""
            try {
                for (item in current.selected) {
                    claimNumber = item.claimNumber
                    api.assign(item.id, request)
                    ensureActive()
                    _state.update { result ->
                        result.copy(selected = result.selected.filterNot { it.id == item.id },
                            assignedCount = result.assignedCount + 1)
                    }
                }
            } catch (error: ApiException) {
                expireSession(error)
                _state.update { it.copy(assignmentError = "$claimNumber · ${error.message.orEmpty()}") }
            } finally {
                _state.update { it.copy(assigning = false) }
            }
            if (!sessionExpired) {
                refreshDashboard()
                refreshOperators()
                refreshQueue()
                refreshCandidates()
            }
        }
    }

    private fun loadQueue(offset: Long, debounceSearch: Boolean = false) {
        queueJob?.cancel()
        val filters = state.value.filters.copy(search = state.value.filters.search.trim())
        queueOffset = offset
        _state.update { it.copy(queue = OperatorLoad.Loading) }
        queueJob = viewModelScope.launch {
            if (debounceSearch) delay(300)
            val result = read { fetchPage(filters, offset) }
            ensureActive()
            if (result is OperatorLoad.Ready) queueOffset = result.value.offset
            _state.update { current ->
                current.copy(queue = result, selected = current.updatedSelection(result))
            }
        }
    }

    private suspend fun fetchPage(filters: OperatorQueueFilters, offset: Long): Page<QueueItem> {
        val page = api.queue(filters, PageSize, offset)
        return if (offset > 0 && page.items.isEmpty()) api.queue(filters, PageSize, 0) else page
    }

    private fun AdminViewState.updatedSelection(result: OperatorLoad<Page<QueueItem>>): List<QueueItem> {
        if (result !is OperatorLoad.Ready || selected.isEmpty()) return selected
        val latest = result.value.items.associateBy { it.id }
        return selected.map { latest[it.id] ?: it }.filter { it.canAssign }
    }

    private fun refreshDirections() {
        if (state.value.directions.isNotEmpty() || directionsJob?.isActive == true) return
        directionsJob = viewModelScope.launch {
            val result = read { api.directions() }
            if (result is OperatorLoad.Ready) _state.update { it.copy(directions = result.value) }
        }
    }

    private suspend fun <T> read(call: suspend () -> T): OperatorLoad<T> = try {
        OperatorLoad.Ready(call())
    } catch (error: ApiException) {
        expireSession(error)
        OperatorLoad.Failed(error.message ?: "Не удалось получить данные")
    }

    private suspend fun expireSession(error: ApiException) {
        if (error.unauthorized && !sessionExpired) {
            sessionExpired = true
            onSessionExpired(error.message)
        }
    }

    private companion object {
        const val PageSize = 8
        val CandidateFilters = OperatorQueueFilters(status = ClaimStatus.QUEUED, assignment = QueueAssignment.UNASSIGNED)
    }
}
