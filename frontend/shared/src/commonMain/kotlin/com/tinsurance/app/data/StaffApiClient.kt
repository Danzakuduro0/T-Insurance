package com.tinsurance.app.data

import io.ktor.client.HttpClient
import io.ktor.client.HttpClientConfig
import io.ktor.client.call.body
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.ResponseException
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.HttpRequestBuilder
import io.ktor.client.request.bearerAuth
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.TimeZone
import kotlinx.datetime.minus
import kotlinx.datetime.offsetAt
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock
import kotlinx.serialization.json.Json
import ru.tinsurance.api.AuthResponse
import ru.tinsurance.api.ErrorResponse
import ru.tinsurance.api.OperatorApi
import ru.tinsurance.api.OperatorAvailability
import ru.tinsurance.api.OperatorLoginRequest
import ru.tinsurance.api.Page
import ru.tinsurance.api.RefreshRequest
import ru.tinsurance.api.Role
import ru.tinsurance.api.UserDto
import ru.tinsurance.api.path
import ru.tinsurance.api.operator.AssignClaimRequest
import ru.tinsurance.api.operator.AvailabilityRequest
import ru.tinsurance.api.operator.ClaimAuditEvent
import ru.tinsurance.api.operator.ClaimCard
import ru.tinsurance.api.operator.DashboardDto
import ru.tinsurance.api.operator.DirectionDto
import ru.tinsurance.api.operator.OperatorDto
import ru.tinsurance.api.operator.QueueItem

internal class StaffApiClient(
    private val store: KeyValueStore,
    baseUrl: String = defaultApiBaseUrl,
    engine: (HttpClientConfig<*>.() -> Unit) -> HttpClient = { HttpClient(it) },
) : OperatorWorkApi, AdminApi {
    private val baseUrl = baseUrl.trimEnd('/')
    private val sessionLock = Mutex()
    private var currentSession = StaffSession()

    private val http: HttpClient = engine {
        expectSuccess = true
        followRedirects = false
        install(HttpTimeout) { requestTimeoutMillis = 10_000 }
        install(ContentNegotiation) { json(Json { ignoreUnknownKeys = true }) }
    }

    val hasStoredSession get() = store.get(RefreshTokenKey) != null

    suspend fun login(email: String, password: String): UserDto {
        val session = sessionLock.withLock { replaceSession() }
        return request("Неверный email или пароль.") {
            val response = http.post(baseUrl + OperatorApi.LOGIN) {
                jsonBody(OperatorLoginRequest(email.trim(), password))
            }.body<AuthResponse>()
            remember(session, response)
        }
    }

    suspend fun restore(): UserDto? {
        val (session, token) = sessionLock.withLock {
            val stored = store.get(RefreshTokenKey) ?: return null
            replaceSession(clearStored = false) to stored
        }
        return try {
            refresh(session, token)
        } catch (error: ApiException) {
            if (!error.sessionRejected) throw error
            null
        }
    }

    suspend fun logout() {
        val session = sessionLock.withLock { currentSession }
        try {
            if (sessionLock.withLock { session.auth != null }) {
                authorized(session) { token -> http.post(baseUrl + OperatorApi.LOGOUT) { bearerAuth(token) } }
            }
        } finally {
            withContext(NonCancellable) {
                sessionLock.withLock { if (currentSession === session) replaceSession() }
            }
        }
    }

    override suspend fun setAvailability(availability: OperatorAvailability): UserDto = authorized { token ->
        http.put(baseUrl + OperatorApi.ME_AVAILABILITY) {
            bearerAuth(token)
            jsonBody(AvailabilityRequest(availability))
        }.body()
    }

    override suspend fun queue(filters: OperatorQueueFilters, limit: Int, offset: Long): Page<QueueItem> = authorized { token ->
        http.get(baseUrl + OperatorApi.QUEUE) {
            bearerAuth(token)
            parameter("search", filters.search.trim().takeIf { it.isNotEmpty() })
            parameter("status", filters.status?.name)
            parameter("direction", filters.direction)
            parameter("minPriority", filters.minPriority)
            parameter("eventType", filters.eventType)
            parameter("assigned", filters.assignment.queryValue)
            if (filters.overdue) parameter("overdue", true)
            if (filters.manualReview) parameter("manualReview", true)
            filters.period.days?.let { period(it) }
            parameter("limit", limit)
            parameter("offset", offset)
        }.body()
    }

    override suspend fun directions(): List<DirectionDto> = authorized { token ->
        http.get(baseUrl + OperatorApi.DIRECTIONS) { bearerAuth(token) }.body()
    }

    override suspend fun audit(claimId: Long, limit: Int, offset: Long): Page<ClaimAuditEvent> = authorized { token ->
        http.get(baseUrl + OperatorApi.CLAIM_AUDIT.path("id" to claimId)) {
            bearerAuth(token)
            parameter("limit", limit)
            parameter("offset", offset)
        }.body()
    }

    override suspend fun claim(id: Long): ClaimCard = authorized { token ->
        http.get(baseUrl + OperatorApi.CLAIM.path("id" to id)) { bearerAuth(token) }.body()
    }

    override suspend fun attachment(claimId: Long, fileId: Long): ByteArray = authorized { token ->
        http.get(baseUrl + OperatorApi.CLAIM_FILE_CONTENT.path("id" to claimId, "fileId" to fileId)) { bearerAuth(token) }.body()
    }

    override suspend fun execute(claimId: Long, command: OperatorClaimCommand): ClaimCard = authorized { token ->
        fun actionUrl(route: String) = baseUrl + route.path("id" to claimId)
        when (command) {
            OperatorClaimCommand.Take -> http.post(actionUrl(OperatorApi.CLAIM_TAKE)) { bearerAuth(token) }
            OperatorClaimCommand.StartReview -> http.post(actionUrl(OperatorApi.CLAIM_START_REVIEW)) { bearerAuth(token) }
            is OperatorClaimCommand.Complete -> http.post(actionUrl(OperatorApi.CLAIM_COMPLETE)) {
                bearerAuth(token)
                parameter("reviewResultId", command.reviewResultId)
            }
            is OperatorClaimCommand.Release -> http.post(actionUrl(OperatorApi.CLAIM_RELEASE)) {
                bearerAuth(token)
                jsonBody(command.request)
            }
            is OperatorClaimCommand.RequestMaterials -> http.post(actionUrl(OperatorApi.CLAIM_REQUEST_MATERIALS)) {
                bearerAuth(token)
                jsonBody(command.request)
            }
            is OperatorClaimCommand.SaveReviewResult -> http.put(actionUrl(OperatorApi.CLAIM_REVIEW_RESULT)) {
                bearerAuth(token)
                jsonBody(command.request)
            }
            is OperatorClaimCommand.Cancel -> http.post(actionUrl(OperatorApi.CLAIM_CANCEL)) {
                bearerAuth(token)
                jsonBody(command.request)
            }
            is OperatorClaimCommand.Reopen -> http.post(actionUrl(OperatorApi.CLAIM_REOPEN)) {
                bearerAuth(token)
                jsonBody(command.request)
            }
            is OperatorClaimCommand.ReturnToQueue -> http.post(actionUrl(OperatorApi.CLAIM_RETURN_TO_QUEUE)) {
                bearerAuth(token)
                jsonBody(command.request)
            }
            is OperatorClaimCommand.ReviewPhoto -> http.post(
                baseUrl + OperatorApi.CLAIM_FILE_QUALITY.path("id" to claimId, "fileId" to command.fileId),
            ) {
                bearerAuth(token)
                jsonBody(command.request)
            }
            is OperatorClaimCommand.Confirm -> http.post(actionUrl(OperatorApi.CLAIM_DECISION_CONFIRM)) {
                bearerAuth(token)
                jsonBody(command.request)
            }
            is OperatorClaimCommand.Override -> http.post(actionUrl(OperatorApi.CLAIM_DECISION_OVERRIDE)) {
                bearerAuth(token)
                jsonBody(command.request)
            }
        }.body()
    }

    override suspend fun dashboard(): DashboardDto = authorized { token ->
        http.get(baseUrl + OperatorApi.DASHBOARD) { bearerAuth(token) }.body()
    }

    override suspend fun operators(): List<OperatorDto> = authorized { token ->
        http.get(baseUrl + OperatorApi.OPERATORS) { bearerAuth(token) }.body()
    }

    override suspend fun assign(claimId: Long, request: AssignClaimRequest): ClaimCard = authorized { token ->
        http.post(baseUrl + OperatorApi.CLAIM_ASSIGN.path("id" to claimId)) {
            bearerAuth(token)
            jsonBody(request)
        }.body()
    }

    private inline fun <reified T : Any> HttpRequestBuilder.jsonBody(payload: T) {
        contentType(ContentType.Application.Json)
        setBody(payload)
    }

    suspend fun clearSession() {
        sessionLock.withLock { replaceSession() }
    }

    fun close() = http.close()

    private suspend fun <T> authorized(block: suspend (String) -> T): T =
        authorized(sessionLock.withLock { currentSession }, block)

    private suspend fun <T> authorized(session: StaffSession, block: suspend (String) -> T): T {
        val sent = authFor(session)
        return try {
            val response = try {
                request { block(sent.accessToken) }
            } catch (error: ApiException) {
                if (!error.unauthorized) throw error
                renew(session, sent)
                request { block(authFor(session).accessToken) }
            }
            sessionLock.withLock { requireCurrent(session) }
            response
        } catch (error: ApiException) {
            sessionLock.withLock { requireCurrent(session) }
            throw error
        }
    }

    private suspend fun renew(session: StaffSession, sent: AuthResponse) {
        session.refreshLock.withLock {
            val latest = authFor(session)
            if (latest === sent) {
                withContext(NonCancellable) { refresh(session, latest.refreshToken) }
            }
        }
    }

    private suspend fun authFor(session: StaffSession): AuthResponse = sessionLock.withLock {
        requireCurrent(session)
        session.auth ?: throw ApiException(HttpStatusCode.Unauthorized.value, "Сессия истекла. Войдите снова.")
    }

    private fun HttpRequestBuilder.period(days: Int) {
        val now = Clock.System.now()
        val zone = TimeZone.currentSystemDefault()
        val today = now.toLocalDateTime(zone).date
        parameter("createdFrom", today.minus(days - 1, DateTimeUnit.DAY).toString())
        parameter("createdTo", today.toString())
        parameter("tz", if (zone.id == "SYSTEM") zone.offsetAt(now).toString() else zone.id)
    }

    private suspend fun refresh(session: StaffSession, refreshToken: String): UserDto = try {
        val response = request {
            http.post(baseUrl + OperatorApi.REFRESH) { jsonBody(RefreshRequest(refreshToken)) }.body<AuthResponse>()
        }
        remember(session, response)
    } catch (error: ApiException) {
        sessionLock.withLock {
            requireCurrent(session)
            if (error.sessionRejected) {
                session.auth = null
                store.set(RefreshTokenKey, null)
            }
        }
        throw error
    }

    private val ApiException.sessionRejected: Boolean
        get() = unauthorized || status == HttpStatusCode.Forbidden.value

    private suspend fun remember(session: StaffSession, response: AuthResponse): UserDto = sessionLock.withLock {
        requireCurrent(session)
        if (response.user.role != Role.OPERATOR && response.user.role != Role.ADMIN) {
            throw ApiException(HttpStatusCode.Forbidden.value, "Вход доступен только сотрудникам.")
        }
        store.set(RefreshTokenKey, response.refreshToken)
        session.auth = response
        response.user
    }

    private fun replaceSession(clearStored: Boolean = true): StaffSession = StaffSession().also {
        currentSession = it
        if (clearStored) store.set(RefreshTokenKey, null)
    }

    private fun requireCurrent(session: StaffSession) {
        if (currentSession !== session) throw CancellationException("Staff session changed")
    }

    private class StaffSession {
        var auth: AuthResponse? = null
        val refreshLock = Mutex()
    }

    private suspend fun <T> request(
        unauthorizedMessage: String = "Сессия истекла. Войдите снова.",
        block: suspend () -> T,
    ): T = try {
        block()
    } catch (cancelled: CancellationException) {
        throw cancelled
    } catch (error: ApiException) {
        throw error
    } catch (error: ResponseException) {
        val status = error.response.status
        if (status == HttpStatusCode.TooManyRequests) {
            val seconds = error.response.headers[HttpHeaders.RetryAfter]?.toIntOrNull()?.takeIf { it > 0 }
            if (seconds != null) {
                throw ApiException(status.value, "Слишком много попыток. Повторите через $seconds с.")
            }
        }
        val message = try {
            error.response.body<ErrorResponse>().message
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (_: Throwable) {
            null
        }
        val fallback = when (status) {
            HttpStatusCode.Unauthorized -> unauthorizedMessage
            HttpStatusCode.TooManyRequests -> "Слишком много попыток. Попробуйте позже."
            else -> "Сервер не смог выполнить запрос. Попробуйте позже."
        }
        throw ApiException(status.value, message ?: fallback)
    } catch (_: Throwable) {
        throw ApiException(0, "Нет связи с сервером. Проверьте подключение и попробуйте снова.")
    }

    private companion object {
        const val RefreshTokenKey = "tinsurance.staff.refreshToken"
    }
}
