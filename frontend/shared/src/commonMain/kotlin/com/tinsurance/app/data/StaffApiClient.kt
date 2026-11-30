package com.tinsurance.app.data

import io.ktor.client.HttpClient
import io.ktor.client.HttpClientConfig
import io.ktor.client.call.body
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.ResponseException
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.authProvider
import io.ktor.client.plugins.auth.providers.BearerAuthProvider
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.HttpRequestBuilder
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import io.ktor.http.Url
import io.ktor.http.encodedPath
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CancellationException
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
import ru.tinsurance.api.OperatorLoginRequest
import ru.tinsurance.api.Page
import ru.tinsurance.api.RefreshRequest
import ru.tinsurance.api.Role
import ru.tinsurance.api.UserDto
import ru.tinsurance.api.path
import ru.tinsurance.api.operator.ClaimCard
import ru.tinsurance.api.operator.DirectionDto
import ru.tinsurance.api.operator.QueueItem

internal class StaffApiClient(
    private val store: KeyValueStore,
    baseUrl: String = defaultApiBaseUrl,
    engine: (HttpClientConfig<*>.() -> Unit) -> HttpClient = { HttpClient(it) },
) : OperatorReadApi {
    private val baseUrl = baseUrl.trimEnd('/')
    private val basePath = Url(baseUrl).encodedPath.trimEnd('/')
    private var tokens: BearerTokens? = null

    private val http: HttpClient = engine {
        expectSuccess = true
        followRedirects = false
        install(HttpTimeout) { requestTimeoutMillis = 10_000 }
        install(ContentNegotiation) { json(Json { ignoreUnknownKeys = true }) }
        install(Auth) {
            reAuthorizeOnResponse { response ->
                response.status == HttpStatusCode.Unauthorized &&
                    isProtected(response.call.request.url.encodedPath)
            }
            bearer {
                nonCancellableRefresh = true
                loadTokens { tokens }
                sendWithoutRequest { isProtected(it.url.encodedPath) }
                refreshTokens {
                    val token = oldTokens?.refreshToken ?: return@refreshTokens null
                    refresh(client, token) { markAsRefreshTokenRequest() }
                    tokens
                }
            }
        }
    }

    val hasStoredSession get() = store.get(RefreshTokenKey) != null

    suspend fun login(email: String, password: String): UserDto = request("Неверный email или пароль.") {
        val session = http.post(baseUrl + OperatorApi.LOGIN) {
            contentType(ContentType.Application.Json)
            setBody(OperatorLoginRequest(email.trim(), password))
        }.body<AuthResponse>()
        remember(session).also { clearCachedTokens() }
    }

    suspend fun restore(): UserDto? = store.get(RefreshTokenKey)?.let { token ->
        try {
            refresh(http, token)
        } catch (error: ApiException) {
            if (!error.sessionRejected) throw error
            null
        }.also { clearCachedTokens() }
    }

    suspend fun logout() {
        try {
            if (tokens != null) request { http.post(baseUrl + OperatorApi.LOGOUT) }
        } finally {
            clearSession()
        }
    }

    override suspend fun queue(filters: OperatorQueueFilters, limit: Int, offset: Long): Page<QueueItem> = request {
        http.get(baseUrl + OperatorApi.QUEUE) {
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

    override suspend fun directions(): List<DirectionDto> = request {
        http.get(baseUrl + OperatorApi.DIRECTIONS).body()
    }

    override suspend fun claim(id: Long): ClaimCard = request {
        http.get(baseUrl + OperatorApi.CLAIM.path("id" to id)).body()
    }

    override suspend fun attachment(claimId: Long, fileId: Long): ByteArray = request {
        http.get(baseUrl + OperatorApi.CLAIM_FILE_CONTENT.path("id" to claimId, "fileId" to fileId)).body()
    }

    fun clearSession() {
        forget()
        clearCachedTokens()
    }

    fun close() = http.close()

    private fun clearCachedTokens() {
        http.authProvider<BearerAuthProvider>()?.clearToken()
    }

    private fun isProtected(encodedPath: String): Boolean {
        val path = encodedPath.removePrefix(basePath)
        return path.startsWith(OperatorApi.BASE + "/") && path != OperatorApi.LOGIN && path != OperatorApi.REFRESH
    }

    private fun HttpRequestBuilder.period(days: Int) {
        val now = Clock.System.now()
        val zone = TimeZone.currentSystemDefault()
        val today = now.toLocalDateTime(zone).date
        parameter("createdFrom", today.minus(days - 1, DateTimeUnit.DAY).toString())
        parameter("createdTo", today.toString())
        parameter("tz", if (zone.id == "SYSTEM") zone.offsetAt(now).toString() else zone.id)
    }

    private suspend fun refresh(
        client: HttpClient,
        refreshToken: String,
        configure: HttpRequestBuilder.() -> Unit = {},
    ): UserDto = try {
        request {
            val session = client.post(baseUrl + OperatorApi.REFRESH) {
                configure()
                contentType(ContentType.Application.Json)
                setBody(RefreshRequest(refreshToken))
            }.body<AuthResponse>()
            remember(session)
        }
    } catch (error: ApiException) {
        if (error.sessionRejected) forget()
        throw error
    }

    private val ApiException.sessionRejected: Boolean
        get() = unauthorized || status == HttpStatusCode.Forbidden.value

    private fun remember(session: AuthResponse): UserDto {
        if (session.user.role != Role.OPERATOR && session.user.role != Role.ADMIN) {
            forget()
            throw ApiException(HttpStatusCode.Forbidden.value, "Вход доступен только сотрудникам.")
        }
        store.set(RefreshTokenKey, session.refreshToken)
        tokens = BearerTokens(session.accessToken, session.refreshToken)
        return session.user
    }

    private fun forget() {
        tokens = null
        store.set(RefreshTokenKey, null)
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
