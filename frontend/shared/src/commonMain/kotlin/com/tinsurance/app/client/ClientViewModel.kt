package com.tinsurance.app.client

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tinsurance.app.data.ApiException
import com.tinsurance.app.data.MobileApiClient
import com.tinsurance.app.data.normalizePhone
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import ru.tinsurance.api.ClaimStatus
import ru.tinsurance.api.InfoRequestItemDto
import ru.tinsurance.api.PolicyDto
import ru.tinsurance.api.UserDto
import ru.tinsurance.api.mobile.ClaimDetails
import ru.tinsurance.api.mobile.ClaimListItem
import ru.tinsurance.api.mobile.CompletenessDto
import ru.tinsurance.api.mobile.EventTypeDto
import ru.tinsurance.api.mobile.NotificationDto
import ru.tinsurance.api.mobile.TimelineEvent

data class LoginState(val loading: Boolean = false, val error: String? = null)

data class ClaimsState(
    val loading: Boolean = false,
    val error: String? = null,
    val claims: List<ClaimListItem> = emptyList(),
) {
    val active get() = claims.filter { !it.isFinal && it.status != ClaimStatus.DRAFT }
    val drafts get() = claims.filter { it.status == ClaimStatus.DRAFT }
    val completed get() = claims.filter { it.isFinal }
}

data class PoliciesState(
    val items: List<PolicyDto> = emptyList(),
    val loading: Boolean = true,
    val error: String? = null,
)

/** Открытое обращение: экраны «Ход обработки» и «Обработка завершена». */
data class ClaimState(
    val id: Long? = null,
    val loading: Boolean = false,
    val error: String? = null,
    val details: ClaimDetails? = null,
    val timeline: List<TimelineEvent> = emptyList(),
)

data class NotificationsState(
    val loading: Boolean = false,
    val loadingMore: Boolean = false,
    val error: String? = null,
    val items: List<NotificationDto> = emptyList(),
    /** null — загружены все. */
    val nextBeforeId: Long? = null,
    val unreadCount: Int = 0,
)

/** Новое обращение: справочник типов, форма, ошибки полей и общий статус сохранения. */
data class DraftState(
    val eventTypes: List<EventTypeDto> = emptyList(),
    val form: ClaimForm = ClaimForm(),
    val errors: Map<String, String> = emptyMap(),
    val loading: Boolean = false,
    val saving: Boolean = false,
    val error: String? = null,
) {
    val selectedType get() = eventTypes.find { it.code == form.eventType }
}

/** Экран 06: проверка полноты черновика и отправка. */
data class ReviewState(
    val loading: Boolean = false,
    val sending: Boolean = false,
    val completeness: CompletenessDto? = null,
    val error: String? = null,
) {
    /** Без основных полей сервер отправку не примет (400) — кнопку не даём. */
    val blocked get() = completeness?.missingFields?.isNotEmpty() == true
}

// ReplyState, UploadedFile, isTextField и fieldsUpdate — в ReplyState.kt.

class ClientViewModel(
    private val api: MobileApiClient = MobileApiClient(),
    initialOnline: Boolean? = null,
) : ViewModel() {
    private var networkAvailable = initialOnline
    private var editingDraft = false
    private var logoutJob: Job? = null
    private var connectionError by mutableStateOf(false)
    var user by mutableStateOf<UserDto?>(null)
        private set

    var login by mutableStateOf(LoginState())
        private set

    /** Идёт вход по сохранённой сессии: вместо формы входа показываем ожидание. */
    var restoring by mutableStateOf(false)
        private set

    private fun restoreSession() {
        if (networkAvailable == false || !api.hasStoredSession || restoring || login.loading || user != null ||
            logoutJob?.isActive == true) return
        restoring = true
        viewModelScope.launch {
            try {
                updateSignedInUser(api.restore())
                login = LoginState()
            } catch (error: ApiException) {
                connectionError = error.status == 0
                login = LoginState(error = error.message)
            } finally {
                restoring = false
            }
        }
    }

    private fun updateSignedInUser(value: UserDto?) {
        editingDraft = value != null
        user = value
        draftEditor.attach(value)
    }

    fun onConnectivityChanged(online: Boolean) {
        networkAvailable = online
        connectionError = !online
        draftEditor.setNetworkAvailable(online)
        if (online) restoreSession()
    }

    fun retryDraft() {
        if (user == null && connectionError) restoreSession()
        draftEditor.retry()
    }

    var claims by mutableStateOf(ClaimsState())
        private set

    var policies by mutableStateOf(PoliciesState())
        private set

    private var claimsJob: Job? = null
    private var policiesJob: Job? = null

    var claim by mutableStateOf(ClaimState())
        private set

    var notifications by mutableStateOf(NotificationsState())
        private set

    var reply by mutableStateOf(ReplyState())
        private set

    /** Загрузка по пункту запроса: тип документа и, если просили, файл на замену. */
    fun uploadReplyFiles(files: List<Pair<String, ByteArray>>, item: InfoRequestItemDto) {
        val documentType = item.documentType ?: return
        uploadFiles(files, documentType, item.documentTypeName ?: documentType, item.fileId)
    }

    /**
     * Загружает файлы в открытое обращение (черновик или ответ на запрос). После загрузки
     * обновляем обращение: сервер сам отмечает выполненные пункты и проверяет качество фото.
     */
    fun uploadFiles(
        files: List<Pair<String, ByteArray>>,
        documentType: String,
        documentTypeName: String,
        replacesFileId: Long? = null,
    ) {
        val claimId = claim.id ?: return
        if (reply.uploading || files.isEmpty()) return
        reply = reply.copy(uploading = true, error = null)
        viewModelScope.launch {
            var uploads = reply.uploads
            var error: String? = null
            for ((name, bytes) in files) {
                try {
                    val result = api.uploadFile(claimId, documentType, name, bytes, replacesFileId)
                    uploads = uploads + UploadedFile(name, documentTypeName, result)
                } catch (e: ApiException) {
                    checkSession(e)
                    error = "$name: ${e.message}"
                }
            }
            reply = reply.copy(uploading = false, uploads = uploads, error = error)
            refreshClaimDetails()
            // Качество фото сервер проверяет в фоне за несколько секунд: подтягиваем итог.
            for (pause in listOf(2_000L, 4_000L)) {
                delay(pause)
                refreshClaimDetails()
            }
        }
    }

    /** Сохраняет ответы на запрошенные поля и отправляет обращение повторно. */
    fun sendReply(fields: Map<String, String>, onSent: () -> Unit) {
        val claimId = claim.id ?: return
        if (reply.sending || reply.uploading) return
        reply = reply.copy(sending = true, error = null)
        viewModelScope.launch {
            try {
                if (fields.isNotEmpty()) api.updateClaim(claimId, fieldsUpdate(fields))
                api.submit(claimId)
                reply = ReplyState()
                openClaim(claimId)
                onSent()
            } catch (e: ApiException) {
                checkSession(e)
                reply = reply.copy(sending = false, error = e.message)
                refreshClaimDetails()
            }
        }
    }

    fun resetReply() {
        reply = ReplyState()
    }

    private val draftEditor = ClaimDraftEditor(api, viewModelScope, initialOnline, onDetails = { details ->
        connectionError = false
        if (editingDraft) claim = claim.copy(id = details.id, loading = false, details = details)
    }, onError = ::checkSession)

    val draft get() = draftEditor.state
    val offline get() = connectionError || draftEditor.offline
    val recoveredDraftScreen get() = draftEditor.recoveredScreen
    val localDraftScreen get() = draftEditor.localScreen

    fun acknowledgeDraftRecovery() = draftEditor.acknowledgeRecovery()

    fun resumeLocalDraft() {
        openClaim(null)
        editingDraft = true
    }

    fun startNewClaim() {
        resumeLocalDraft()
        reply = ReplyState()
        draftEditor.startNew(policies.items.singleOrNull()?.id)
    }

    fun openDraft(id: Long) {
        claimJob?.cancel()
        claim = ClaimState(id = id)
        reply = ReplyState()
        editingDraft = true
        draftEditor.open(id)
    }

    fun updateForm(change: (ClaimForm) -> ClaimForm) = draftEditor.update(change)

    fun saveContract(onSaved: () -> Unit) = draftEditor.saveContract(onSaved)

    fun saveEvent(onSaved: () -> Unit) = draftEditor.saveEvent(onSaved)

    /** Экран 04: лишний файл в черновике удаляется (на сервере помечается DELETED). */
    fun deleteDraftFile(fileId: Long) {
        val claimId = claim.id ?: return
        viewModelScope.launch {
            try {
                api.deleteFile(claimId, fileId)
                reply = reply.copy(uploads = reply.uploads.filterNot { it.result.id == fileId })
            } catch (e: ApiException) {
                checkSession(e)
                reply = reply.copy(error = e.message)
            }
            refreshClaimDetails()
        }
    }

    // ---- Экраны 05–07: проверка и отправка ----

    var review by mutableStateOf(ReviewState())
        private set

    /** Экран 06: что сервер посчитает неполным, плюс свежие данные черновика для сводки. */
    fun loadReview() {
        val claimId = claim.id ?: return
        review = ReviewState(loading = true)
        viewModelScope.launch {
            review =
                try {
                    coroutineScope {
                        val check = async { api.completeness(claimId) }
                        refreshClaimDetails()
                        ReviewState(completeness = check.await())
                    }
                } catch (e: ApiException) {
                    checkSession(e)
                    ReviewState(error = e.message)
                }
        }
    }

    /**
     * Экран 06 → 07. Без части документов сервер всё равно примет обращение и сразу запросит
     * недостающее — экран 07 покажет это по статусу.
     */
    fun submitDraft(onSent: () -> Unit) {
        val claimId = claim.id ?: return
        if (review.sending) return
        review = review.copy(sending = true, error = null)
        viewModelScope.launch {
            try {
                api.submit(claimId)
                review = ReviewState()
                draftEditor.submitted(claimId)
                reply = ReplyState()
                // Экран 07 показывает номер, новый статус и первые шаги истории.
                openClaim(claimId)
                onSent()
            } catch (e: ApiException) {
                checkSession(e)
                review = review.copy(sending = false, error = e.message)
            }
        }
    }

    private suspend fun refreshClaimDetails() {
        val id = claim.id ?: return
        try {
            val details = api.claim(id)
            if (claim.id == id) claim = claim.copy(details = details)
        } catch (e: ApiException) {
            checkSession(e)
        }
    }

    private var claimJob: Job? = null

    /** null — демо-сценарий макета (например, после отправки локального черновика). */
    fun openClaim(id: Long?) {
        editingDraft = false
        claimJob?.cancel()
        claim = ClaimState(id = id, loading = id != null)
        if (id == null) return
        claimJob =
            viewModelScope.launch {
                claim =
                    try {
                        coroutineScope {
                            val details = async { api.claim(id) }
                            val timeline = async { api.timeline(id) }
                            ClaimState(id, details = details.await(), timeline = timeline.await())
                        }
                    } catch (e: ApiException) {
                        checkSession(e)
                        ClaimState(id, error = e.message)
                    }
            }
    }

    fun reloadClaim() = openClaim(claim.id)

    fun login(phone: String, password: String) {
        if (login.loading || restoring || networkAvailable == false) return
        if (phone.isBlank() || password.isBlank()) {
            login = LoginState(error = "Введите телефон и пароль")
            return
        }
        login = LoginState(loading = true)
        viewModelScope.launch {
            logoutJob?.join()
            login =
                try {
                    // Данные загрузятся при открытии нужного экрана.
                    updateSignedInUser(api.login(normalizePhone(phone), password))
                    connectionError = false
                    LoginState()
                } catch (e: ApiException) {
                    LoginState(error = e.message)
                }
        }
    }

    fun logout() {
        updateSignedInUser(null)
        logoutJob = viewModelScope.launch { api.logout() }
        clearClientLists()
        notifications = NotificationsState()
        review = ReviewState()
        openClaim(null)
    }

    fun loadClaims() {
        if (user == null || claimsJob?.isActive == true) return
        claims = claims.copy(loading = true, error = null)
        claimsJob = viewModelScope.launch {
            try {
                claims = ClaimsState(claims = api.claims())
            } catch (e: ApiException) {
                checkSession(e)
                if (!e.unauthorized) claims = claims.copy(loading = false, error = e.message)
            }
        }
    }

    fun loadPolicies() {
        if (user == null || policiesJob?.isActive == true) return
        policies = policies.copy(loading = true, error = null)
        policiesJob = viewModelScope.launch {
            try {
                policies = PoliciesState(items = api.policies(), loading = false)
            } catch (e: ApiException) {
                checkSession(e)
                if (!e.unauthorized) policies = policies.copy(loading = false, error = e.message)
            }
        }
    }

    fun loadNotifications() {
        if (notifications.loading) return
        notifications = notifications.copy(loading = true, error = null)
        viewModelScope.launch {
            notifications =
                try {
                    coroutineScope {
                        val page = async { api.notifications() }
                        val unread = async { unreadCount() }
                        val first = page.await()
                        NotificationsState(
                            items = first.items,
                            nextBeforeId = first.nextBeforeId,
                            unreadCount = unread.await(),
                        )
                    }
                } catch (e: ApiException) {
                    checkSession(e)
                    notifications.copy(loading = false, error = e.message)
                }
        }
    }

    fun loadMoreNotifications() {
        val before = notifications.nextBeforeId ?: return
        if (notifications.loading || notifications.loadingMore) return
        notifications = notifications.copy(loadingMore = true, error = null)
        viewModelScope.launch {
            notifications =
                try {
                    val page = api.notifications(beforeId = before)
                    notifications.copy(
                        loadingMore = false,
                        items = notifications.items + page.items,
                        nextBeforeId = page.nextBeforeId,
                    )
                } catch (e: ApiException) {
                    checkSession(e)
                    notifications.copy(loadingMore = false, error = e.message)
                }
        }
    }

    /**
     * Один шаг опроса (ТЗ 4.2.3: каждые 5 секунд). Тихий: без индикаторов загрузки и без ошибок
     * на экране — при сбое связи просто ждём следующего шага.
     * На экране уведомлений подмешивает новые в начало списка и обновляет отметки «прочитано»;
     * на списке обращений при новом уведомлении перезагружает список — у обращения сменился статус.
     */
    suspend fun pollNotifications(onNotifications: Boolean, onClaims: Boolean) {
        if (user == null || networkAvailable == false) return
        try {
            val unread = unreadCount()
            connectionError = false
            val grew = unread > notifications.unreadCount
            if (onNotifications && !notifications.loading) {
                val page = api.notifications()
                notifications =
                    notifications.copy(
                        items = mergeNewest(page.items, notifications.items),
                        // Пока ничего не подгружали «Показать ещё», берём курсор свежей страницы.
                        nextBeforeId =
                            if (notifications.items.isEmpty()) page.nextBeforeId else notifications.nextBeforeId,
                        unreadCount = unread,
                    )
            } else notifications = notifications.copy(unreadCount = unread)
            if (grew && onClaims) loadClaims()
        } catch (e: ApiException) {
            checkSession(e)
        }
    }

    /** Для значка на колокольчике: вызывается при возврате к списку обращений. */
    fun refreshUnreadCount() {
        viewModelScope.launch {
            try {
                notifications = notifications.copy(unreadCount = unreadCount())
            } catch (e: ApiException) {
                checkSession(e)
            }
        }
    }

    fun markRead(id: Long) {
        val item = notifications.items.find { it.id == id } ?: return
        if (item.readAt != null) return
        viewModelScope.launch {
            try {
                val updated = api.markNotificationRead(id)
                notifications =
                    notifications.copy(
                        items = notifications.items.map { if (it.id == id) updated else it },
                        unreadCount = (notifications.unreadCount - 1).coerceAtLeast(0),
                    )
            } catch (e: ApiException) {
                checkSession(e)
            }
        }
    }

    // В API нет «прочитать все»: отмечаем загруженные непрочитанные по одному.
    fun markAllRead() {
        notifications.items.filter { it.readAt == null }.forEach { markRead(it.id) }
    }

    private suspend fun unreadCount(): Int =
        api.notifications(limit = MaxUnreadShown, unreadOnly = true).items.size

    private fun checkSession(e: ApiException) {
        if (e.status == 0) connectionError = true
        if (e.unauthorized) {
            updateSignedInUser(null)
            clearClientLists()
            notifications = NotificationsState()
            openClaim(null)
            login = LoginState(error = e.message)
        }
    }

    private fun clearClientLists() {
        claimsJob?.cancel()
        policiesJob?.cancel()
        claims = ClaimsState()
        policies = PoliciesState()
    }

    init {
        restoreSession()
    }
}

/** Больше значок не показывает: «99+». */
const val MaxUnreadShown = 100

/** Куда загрузить выбранные файлы: тип документа и, при замене, id старого файла. */
data class UploadTarget(val documentType: String, val name: String, val replacesFileId: Long? = null) {
    companion object {
        fun of(item: InfoRequestItemDto) =
            UploadTarget(
                item.documentType.orEmpty(),
                item.documentTypeName ?: item.documentType.orEmpty(),
                item.fileId,
            )
    }
}

/** Интервал опроса уведомлений из ТЗ (раздел 4.2.3). */
const val NotificationPollMillis = 5_000L

/**
 * Свежая первая страница поверх уже загруженного списка: новые и изменённые берём со страницы,
 * старые (подгруженные «Показать ещё») оставляем. Порядок — по id, новые сверху, как отдаёт сервер.
 */
fun mergeNewest(fresh: List<NotificationDto>, loaded: List<NotificationDto>): List<NotificationDto> {
    val freshIds = fresh.mapTo(HashSet()) { it.id }
    return (fresh + loaded.filter { it.id !in freshIds }).sortedByDescending { it.id }
}
