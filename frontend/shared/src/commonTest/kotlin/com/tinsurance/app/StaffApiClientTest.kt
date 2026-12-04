package com.tinsurance.app

import com.tinsurance.app.data.ApiException
import com.tinsurance.app.data.MemoryStore
import com.tinsurance.app.data.OperatorClaimCommand
import com.tinsurance.app.data.SessionStorage
import com.tinsurance.app.data.StaffApiClient
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.request.HttpRequestData
import io.ktor.http.ContentType
import io.ktor.http.Headers
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpMethod
import io.ktor.http.HttpStatusCode
import io.ktor.http.content.OutgoingContent
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.async
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import ru.tinsurance.api.AuthResponse
import ru.tinsurance.api.OperatorApi
import ru.tinsurance.api.OperatorAvailability
import ru.tinsurance.api.OperatorLoginRequest
import ru.tinsurance.api.RefreshRequest
import ru.tinsurance.api.Role
import ru.tinsurance.api.UserDto
import ru.tinsurance.api.path
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertNull

class StaffApiClientTest {
    private val store = MemoryStore()
    private val mobileSession = SessionStorage(store).apply { refreshToken = "mobile-refresh" }

    @Test
    fun signsInWithEmailAndUsesRoleFromServer() = runTest {
        val client = api { request ->
            assertEquals(OperatorApi.LOGIN, request.url.encodedPath)
            assertEquals(HttpMethod.Post, request.method)
            assertNull(request.headers[HttpHeaders.Authorization])
            assertEquals(OperatorLoginRequest("operator@tstrah.test", "password"), Json.decodeFromString(request.jsonBody()))
            HttpStatusCode.OK to session(Role.OPERATOR)
        }
        try {
            assertEquals(Role.OPERATOR, client.login(" operator@tstrah.test ", "password").role)
            assertEquals("staff-r1", store.get(StaffToken))
            assertEquals("mobile-refresh", mobileSession.refreshToken)
        } finally {
            client.close()
        }
    }

    @Test
    fun setsAvailabilityWithAuthorizedPutAndRetriesAfterRefresh() = runTest {
        val tokens = mutableListOf<String?>()
        val updated = UserDto(42, Role.OPERATOR, "Тестовый сотрудник", null, "staff@tstrah.test", OperatorAvailability.BREAK)
        val client = api { request ->
            when (request.url.encodedPath) {
                OperatorApi.LOGIN -> HttpStatusCode.OK to session(Role.OPERATOR)
                OperatorApi.REFRESH -> HttpStatusCode.OK to session(Role.OPERATOR, "a2", "staff-r2")
                "/api/operator/me/availability" -> {
                    assertEquals(HttpMethod.Put, request.method)
                    assertEquals(ContentType.Application.Json, request.body.contentType?.withoutParameters())
                    assertEquals(
                        Json.parseToJsonElement("""{"availability":"BREAK"}"""),
                        Json.parseToJsonElement(request.jsonBody()),
                    )
                    val token = request.headers[HttpHeaders.Authorization]
                    tokens += token
                    if (token == "Bearer a1") {
                        HttpStatusCode.Unauthorized to """{"error":"UNAUTHORIZED"}"""
                    } else {
                        HttpStatusCode.OK to Json.encodeToString(updated)
                    }
                }
                else -> error("Unexpected route")
            }
        }
        try {
            client.login("operator@tstrah.test", "password")
            assertEquals(updated, client.setAvailability(OperatorAvailability.BREAK))
            assertEquals(listOf<String?>("Bearer a1", "Bearer a2"), tokens)
        } finally {
            client.close()
        }
    }

    @Test
    fun restoresAdminWithRotatedRefreshTokenThenRevokesSession() = runTest {
        store.set(StaffToken, "staff-r1")
        val client = api { request ->
            when (request.url.encodedPath) {
                OperatorApi.REFRESH -> {
                    assertEquals(RefreshRequest("staff-r1"), Json.decodeFromString(request.jsonBody()))
                    assertNull(request.headers[HttpHeaders.Authorization])
                    HttpStatusCode.OK to session(Role.ADMIN, "a2", "staff-r2")
                }
                OperatorApi.LOGOUT -> {
                    assertEquals("Bearer a2", request.headers[HttpHeaders.Authorization])
                    HttpStatusCode.NoContent to ""
                }
                else -> error("Unexpected route ${request.url.encodedPath}")
            }
        }
        try {
            assertEquals(Role.ADMIN, client.restore()?.role)
            assertEquals("staff-r2", store.get(StaffToken))
            client.logout()
            assertFalse(client.hasStoredSession)
            assertEquals("mobile-refresh", mobileSession.refreshToken)
        } finally {
            client.close()
        }
    }

    @Test
    fun rejectsClientRoleFromStaffLoginResponse() = runTest {
        val client = api { HttpStatusCode.OK to session(Role.CLIENT) }
        try {
            val error = assertFailsWith<ApiException> { client.login("client@tstrah.test", "password") }
            assertEquals(403, error.status)
            assertFalse(client.hasStoredSession)
            assertEquals("mobile-refresh", mobileSession.refreshToken)
        } finally {
            client.close()
        }
    }

    @Test
    fun invalidCredentialsAreNotRetried() = runTest {
        var loginRequests = 0
        val client = api { request ->
            assertEquals(OperatorApi.LOGIN, request.url.encodedPath)
            loginRequests++
            HttpStatusCode.Unauthorized to """{"error":"UNAUTHORIZED","message":"Неверный email или пароль"}"""
        }
        try {
            val error = assertFailsWith<ApiException> { client.login("operator@tstrah.test", "bad") }
            assertEquals("Неверный email или пароль", error.message)
            assertEquals(1, loginRequests)
            assertFalse(client.hasStoredSession)
        } finally {
            client.close()
        }
    }

    @Test
    fun unauthorizedRefreshShowsCleanLoginAndClearsStaffSessionOnly() = runTest {
        store.set(StaffToken, "expired")
        var refreshRequests = 0
        val client = api {
            refreshRequests++
            HttpStatusCode.Unauthorized to """{"error":"UNAUTHORIZED","message":"Сессия истекла"}"""
        }
        try {
            assertNull(client.restore())
            assertEquals(1, refreshRequests)
            assertFalse(client.hasStoredSession)
            assertEquals("mobile-refresh", mobileSession.refreshToken)
        } finally {
            client.close()
        }
    }

    @Test
    fun unavailableServerKeepsRefreshTokenForRetry() = runTest {
        store.set(StaffToken, "staff-r1")
        val client = api { throw Error("Fail to fetch") }
        try {
            val error = assertFailsWith<ApiException> { client.restore() }
            assertEquals(0, error.status)
            assertEquals("staff-r1", store.get(StaffToken))
        } finally {
            client.close()
        }
    }

    @Test
    fun logoutRefreshesExpiredAccessTokenAndRetriesOnce() = runTest {
        val logoutTokens = mutableListOf<String?>()
        var refreshRequests = 0
        val client = api { request ->
            when (request.url.encodedPath) {
                OperatorApi.LOGIN -> HttpStatusCode.OK to session(Role.OPERATOR)
                OperatorApi.REFRESH -> {
                    refreshRequests++
                    assertEquals(RefreshRequest("staff-r1"), Json.decodeFromString(request.jsonBody()))
                    assertNull(request.headers[HttpHeaders.Authorization])
                    HttpStatusCode.OK to session(Role.OPERATOR, "a2", "staff-r2")
                }
                OperatorApi.LOGOUT -> {
                    val header = request.headers[HttpHeaders.Authorization]
                    logoutTokens += header
                    if (header == "Bearer a2") HttpStatusCode.NoContent to ""
                    else HttpStatusCode.Unauthorized to """{"error":"UNAUTHORIZED"}"""
                }
                else -> error("Unexpected route ${request.url.encodedPath}")
            }
        }
        try {
            client.login("operator@tstrah.test", "password")
            client.logout()
            assertEquals(1, refreshRequests)
            assertEquals(listOf<String?>("Bearer a1", "Bearer a2"), logoutTokens)
            assertFalse(client.hasStoredSession)
        } finally {
            client.close()
        }
    }

    @Test
    fun lateRefreshSuccessCannotReplaceNewLoginOrRetryOldWrite() = runTest {
        assertOldRefreshIsDiscarded(HttpStatusCode.OK, session(Role.OPERATOR, "old-a2", "old-r2"))
    }

    @Test
    fun lateRefreshRejectionCannotClearNewLogin() = runTest {
        assertOldRefreshIsDiscarded(HttpStatusCode.Unauthorized, """{"error":"UNAUTHORIZED"}""")
    }

    private suspend fun TestScope.assertOldRefreshIsDiscarded(status: HttpStatusCode, body: String) {
        val refreshStarted = CompletableDeferred<Unit>()
        val finishRefresh = CompletableDeferred<Unit>()
        val writeTokens = mutableListOf<String?>()
        val newRequestTokens = mutableListOf<String?>()
        val refreshTokens = mutableListOf<RefreshRequest>()
        val client = api { request ->
            val authorization = request.headers[HttpHeaders.Authorization]
            when (request.url.encodedPath) {
                OperatorApi.LOGIN -> {
                    val login = Json.decodeFromString<OperatorLoginRequest>(request.jsonBody())
                    HttpStatusCode.OK to if (login.email == "new@tstrah.test") {
                        session(Role.ADMIN, "new-a1", "new-r1")
                    } else {
                        session(Role.OPERATOR)
                    }
                }
                OperatorApi.CLAIM_TAKE.path("id" to 42) -> {
                    writeTokens += authorization
                    if (writeTokens.size == 1) HttpStatusCode.Unauthorized to """{"error":"UNAUTHORIZED"}"""
                    else HttpStatusCode.OK to Json.encodeToString(operatorClaimCard(42))
                }
                OperatorApi.REFRESH -> {
                    refreshTokens += Json.decodeFromString<RefreshRequest>(request.jsonBody())
                    refreshStarted.complete(Unit)
                    finishRefresh.await()
                    status to body
                }
                OperatorApi.LOGOUT -> HttpStatusCode.NoContent to ""
                OperatorApi.DIRECTIONS -> {
                    newRequestTokens += authorization
                    HttpStatusCode.OK to "[]"
                }
                else -> error("Unexpected route ${request.url.encodedPath}")
            }
        }
        try {
            client.login("old@tstrah.test", "password")
            val oldWrite = async {
                runCatching { client.execute(42, OperatorClaimCommand.Take) }.exceptionOrNull()
            }
            refreshStarted.await()
            client.logout()
            assertFalse(client.hasStoredSession)
            assertEquals(Role.ADMIN, client.login("new@tstrah.test", "password").role)

            finishRefresh.complete(Unit)
            val oldFailure = oldWrite.await()
            client.directions()

            assertEquals("new-r1", store.get(StaffToken))
            assertEquals(listOf<String?>("Bearer new-a1"), newRequestTokens)
            assertEquals(listOf<String?>("Bearer a1"), writeTokens)
            assertEquals(listOf(RefreshRequest("staff-r1")), refreshTokens)
            assertIs<CancellationException>(oldFailure)
        } finally {
            finishRefresh.complete(Unit)
            client.close()
        }
    }

    @Test
    fun logoutClearsLocalStaffSessionWhenServerIsUnavailable() = runTest {
        val client = api { request ->
            when (request.url.encodedPath) {
                OperatorApi.LOGIN -> HttpStatusCode.OK to session(Role.OPERATOR)
                OperatorApi.LOGOUT -> throw Error("Fail to fetch")
                else -> error("Unexpected route ${request.url.encodedPath}")
            }
        }
        try {
            client.login("operator@tstrah.test", "password")
            assertFailsWith<ApiException> { client.logout() }
            assertFalse(client.hasStoredSession)
            assertEquals("mobile-refresh", mobileSession.refreshToken)
        } finally {
            client.close()
        }
    }

    @Test
    fun rateLimitedLoginShowsSecondsFromResponseHeader() = runTest {
        val client = api(retryAfter = 42) {
            HttpStatusCode.TooManyRequests to """{"error":"TOO_MANY_ATTEMPTS","message":"Попробуйте позже"}"""
        }
        try {
            val error = assertFailsWith<ApiException> { client.login("operator@tstrah.test", "bad") }
            assertEquals(429, error.status)
            assertEquals("Слишком много попыток. Повторите через 42 с.", error.message)
        } finally {
            client.close()
        }
    }

    private fun api(retryAfter: Int? = null, handler: suspend (HttpRequestData) -> Pair<HttpStatusCode, String>) =
        StaffApiClient(store, "http://test") { config ->
            HttpClient(
                MockEngine { request ->
                    val (status, body) = handler(request)
                    respond(body, status, Headers.build {
                        append(HttpHeaders.ContentType, "application/json")
                        retryAfter?.let { append(HttpHeaders.RetryAfter, it.toString()) }
                    })
                },
                config,
            )
        }

    private fun session(role: Role, access: String = "a1", refresh: String = "staff-r1"): String =
        Json.encodeToString(
            AuthResponse(access, 900, refresh, UserDto(42, role, "Тестовый сотрудник", null, "staff@tstrah.test")),
        )

    private fun HttpRequestData.jsonBody() = (body as OutgoingContent.ByteArrayContent).bytes().decodeToString()

    private companion object {
        const val StaffToken = "tinsurance.staff.refreshToken"
    }
}
