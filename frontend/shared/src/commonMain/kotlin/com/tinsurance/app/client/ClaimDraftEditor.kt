package com.tinsurance.app.client

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.tinsurance.app.data.ApiException
import com.tinsurance.app.data.MobileApiClient
import com.tinsurance.app.data.StoredClaimDraft
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import ru.tinsurance.api.ClaimField
import ru.tinsurance.api.UserDto
import ru.tinsurance.api.mobile.ClaimDetails
import ru.tinsurance.api.mobile.UpdateClaimRequest
import kotlin.coroutines.coroutineContext
import kotlin.uuid.Uuid

internal class ClaimDraftEditor(
    private val api: MobileApiClient,
    private val scope: CoroutineScope,
    initialOnline: Boolean?,
    private val onDetails: (ClaimDetails) -> Unit,
    private val onError: (ApiException) -> Unit,
) {
    var state by mutableStateOf(DraftState())
        private set
    var recoveredScreen by mutableStateOf<ClientScreen?>(null)
        private set
    var offline by mutableStateOf(initialOnline == false)
        private set

    private var networkAvailable = initialOnline
    private var owner: UserDto? = null
    private var active by mutableStateOf<StoredClaimDraft?>(null)
    private var retryPending = false
    private var loadPending: Long? = null
    private var saveJob: Job? = null
    private var syncJob: Job? = null
    private var openJob: Job? = null
    private var typesJob: Job? = null
    private val writes = Mutex()

    val localScreen: ClientScreen?
        get() = active?.takeIf { it.claimId == null && it.pending }?.screen

    fun attach(user: UserDto?) {
        stopEditing()
        typesJob?.cancel()
        owner = user
        state = DraftState()
        if (user == null) return
        loadEventTypes()
        val saved = api.claimDrafts.read(user.id).lastOrNull() ?: return
        active = saved
        state = state.copy(form = saved.form)
        recoveredScreen = saved.screen
        retryPending = saved.pending
        if (networkAvailable == true) retry()
    }

    fun acknowledgeRecovery() {
        recoveredScreen = null
    }

    fun startNew(policyId: Long?) {
        val user = owner ?: return
        stopEditing()
        val form = ClaimForm(policyId = policyId, text = user.phone?.let {
            mapOf(ClaimField.CONTACT_PHONE.apiName to it)
        }.orEmpty())
        active = StoredClaimDraft(Uuid.random().toString(), form = form)
        state = DraftState(eventTypes = state.eventTypes, form = form)
        loadEventTypes()
    }

    fun open(claimId: Long) {
        val user = owner ?: return
        stopEditing()
        val saved = api.claimDrafts.read(user.id).lastOrNull { it.claimId == claimId }
        val draft = saved ?: StoredClaimDraft(Uuid.random().toString(), claimId = claimId)
        active = draft
        state = DraftState(eventTypes = state.eventTypes, form = draft.form, loading = saved == null && !offline)
        retryPending = draft.pending
        loadPending = claimId
        if (networkAvailable == false) {
            if (saved == null) state = state.copy(error = "Подключитесь к сети, чтобы открыть черновик")
            return
        }
        loadEventTypes()
        openJob = scope.launch {
            try {
                val remote = api.claim(claimId)
                coroutineContext.ensureActive()
                loadPending = null
                state = state.copy(error = null)
                onDetails(remote)
                if (!remote.isEditableDraft) {
                    removeActive()
                    return@launch
                }
                if (active?.pending == false) {
                    val form = remote.toForm(user.phone)
                    active = draft.copy(form = form)
                    state = state.copy(form = form)
                }
                retry()
            } catch (error: ApiException) {
                handleError(error)
            } finally {
                if (active?.clientRequestId == draft.clientRequestId) state = state.copy(loading = false)
            }
        }
    }

    fun update(change: (ClaimForm) -> ClaimForm) {
        val draft = active ?: return
        val form = change(state.form)
        if (form == state.form) return
        state = state.copy(form = form, errors = emptyMap(), error = null)
        rememberDraft(draft.copy(form = form, pending = true))
        if (offline) retryPending = true
    }

    fun saveContract(onSaved: () -> Unit) {
        val draft = active ?: return
        if (state.saving) return
        if (!draft.form.hasContract) {
            state = state.copy(error = "Выберите договор и что случилось")
            return
        }
        if (offline && networkAvailable == false) {
            rememberDraft(draft.copy(eventStep = true, pending = true))
            retryPending = true
            onSaved()
            return
        }
        save(includeEvent = false) {
            active?.let { rememberDraft(it.copy(eventStep = true)) }
            onSaved()
        }
    }

    fun saveEvent(onSaved: () -> Unit) {
        if (state.saving) return
        val errors = validateForm(state.form, state.selectedType)
        if (errors.isNotEmpty()) {
            state = state.copy(errors = errors)
            return
        }
        if (networkAvailable == false) {
            state = state.copy(error = "Черновик сохранён. Подключитесь к сети, чтобы добавить материалы.")
            return
        }
        save(includeEvent = true, onSaved)
    }

    fun setNetworkAvailable(online: Boolean) {
        networkAvailable = online
        offline = !online
        retryPending = true
        if (online) {
            if (active != null) loadEventTypes()
            retry()
        }
    }

    fun retry() {
        val draft = active ?: return
        val toLoad = loadPending
        if (toLoad != null && networkAvailable != false && openJob?.isActive != true) {
            open(toLoad)
            return
        }
        if (networkAvailable == false || !retryPending || !draft.pending || !draft.form.hasContract ||
            saveJob?.isActive == true || syncJob?.isActive == true) return
        syncJob = scope.launch {
            try {
                exchange(draft.clientRequestId, includeEvent = true)
            } catch (error: ApiException) {
                handleError(error)
            }
        }
    }

    fun submitted(claimId: Long) {
        if (active?.claimId == claimId) removeActive()
    }

    private fun save(includeEvent: Boolean, onSaved: () -> Unit) {
        val draft = active ?: return
        rememberDraft(draft.copy(pending = true))
        state = state.copy(saving = true, error = null)
        saveJob = scope.launch {
            try {
                if (exchange(draft.clientRequestId, includeEvent)) onSaved()
            } catch (error: ApiException) {
                handleError(error)
            } finally {
                if (active?.clientRequestId == draft.clientRequestId) state = state.copy(saving = false)
            }
        }
    }

    private suspend fun exchange(requestId: String, includeEvent: Boolean): Boolean = writes.withLock {
        val draft = active?.takeIf { it.clientRequestId == requestId } ?: return@withLock false
        val user = owner ?: return@withLock false
        val form = draft.form
        if (includeEvent && state.eventTypes.isEmpty()) state = state.copy(eventTypes = api.eventTypes())
        val type = state.eventTypes.firstOrNull { it.code == form.eventType }
        val update = if (includeEvent) form.toUpdate(type, user.fullName, user.phone)
            else UpdateClaimRequest(policyId = form.policyId, eventType = form.eventType,
                contactPhone = form.text[ClaimField.CONTACT_PHONE.apiName])
        val remote = draft.claimId?.let { api.claim(it) } ?: api.createClaim(update.toDraftCreate(requestId))
        coroutineContext.ensureActive()
        if (!remote.isEditableDraft) return@withLock alreadySent(remote)
        rememberDraft(current(requestId).copy(claimId = remote.id))
        val changes = update.changesAgainst(remote)
        val saved = if (changes == UpdateClaimRequest()) remote else try {
            api.updateClaim(remote.id, changes, draftOnly = true)
        } catch (error: ApiException) {
            if (error.status != 409) throw error
            val refreshed = api.claim(remote.id)
            if (refreshed.isEditableDraft) throw error
            return@withLock alreadySent(refreshed)
        }
        coroutineContext.ensureActive()
        if (!saved.isEditableDraft) return@withLock alreadySent(saved)
        val current = current(requestId)
        val pending = current.form != form || (!includeEvent && draft.eventStep && draft.pending)
        rememberDraft(current.copy(pending = pending))
        onDetails(saved)
        offline = networkAvailable == false
        retryPending = retryPending && pending
        state = state.copy(error = null)
        true
    }

    private fun current(requestId: String): StoredClaimDraft =
        checkNotNull(active?.takeIf { it.clientRequestId == requestId })

    private fun rememberDraft(draft: StoredClaimDraft) {
        active = draft
        owner?.let { api.claimDrafts.put(it.id, draft) }
    }

    private fun alreadySent(claim: ClaimDetails): Boolean {
        onDetails(claim)
        removeActive()
        state = state.copy(error = "Обращение уже отправлено")
        return false
    }

    private fun removeActive() {
        val draft = active ?: return
        owner?.let { api.claimDrafts.remove(it.id, draft.clientRequestId) }
        active = null
        recoveredScreen = null
        retryPending = false
        state = DraftState(eventTypes = state.eventTypes)
    }

    private fun stopEditing() {
        saveJob?.cancel()
        syncJob?.cancel()
        openJob?.cancel()
        loadPending = null
        active = null
        recoveredScreen = null
        retryPending = false
    }

    private fun loadEventTypes() {
        if (networkAvailable == false || state.eventTypes.isNotEmpty() || typesJob?.isActive == true) return
        typesJob = scope.launch {
            try {
                state = state.copy(eventTypes = api.eventTypes())
            } catch (error: ApiException) {
                handleError(error)
            }
        }
    }

    private fun handleError(error: ApiException) {
        val unavailable = error.status == 0
        if (unavailable) {
            offline = true
            retryPending = true
        } else retryPending = false
        state = state.copy(error = if (unavailable) "Нет связи с сервером. Введённые данные сохранены на устройстве." else error.message)
        onError(error)
    }

    private val ClaimForm.hasContract get() = policyId != null && eventType != null
    private val StoredClaimDraft.screen get() = if (eventStep) ClientScreen.Event else ClientScreen.Contract
}
