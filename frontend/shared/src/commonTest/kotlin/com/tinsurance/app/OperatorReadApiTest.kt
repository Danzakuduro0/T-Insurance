package com.tinsurance.app

import com.tinsurance.app.data.ApiException
import com.tinsurance.app.data.MemoryStore
import com.tinsurance.app.data.OperatorQueueFilters
import com.tinsurance.app.data.QueueAssignment
import com.tinsurance.app.data.StaffApiClient
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.MockRequestHandleScope
import io.ktor.client.engine.mock.respond
import io.ktor.client.request.HttpRequestData
import io.ktor.client.request.HttpResponseData
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpMethod
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.yield
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.buildJsonObject
import ru.tinsurance.api.AuthResponse
import ru.tinsurance.api.ClaimStatus
import ru.tinsurance.api.OperatorApi
import ru.tinsurance.api.Page
import ru.tinsurance.api.Role
import ru.tinsurance.api.UserDto
import ru.tinsurance.api.operator.ClaimCard
import ru.tinsurance.api.operator.DirectionDto
import ru.tinsurance.api.operator.QueueItem
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull

class OperatorReadApiTest {
    @Test
    fun queueSendsFiltersAndUsesServerPagination() = runTest {
        val client = client { request ->
            assertGet(request, "/api/operator/queue")
            val params = request.url.parameters
            assertEquals("Мария № & К", params["search"])
            assertEquals("IN_REVIEW", params["status"])
            assertEquals("MANUAL_REVIEW", params["direction"])
            assertEquals("2", params["minPriority"])
            assertEquals("me", params["assigned"])
            assertEquals("true", params["overdue"])
            assertEquals("true", params["manualReview"])
            assertEquals("20", params["limit"])
            assertEquals("40", params["offset"])
            respondJson(Json.encodeToString(Page(listOf(operatorQueueItem(41)), 93, 20, 40)))
        }
        try {
            val filters = OperatorQueueFilters(
                search = " Мария № & К ",
                status = ClaimStatus.IN_REVIEW,
                direction = "MANUAL_REVIEW",
                minPriority = 2,
                assignment = QueueAssignment.MINE,
                overdue = true,
                manualReview = true,
            )
            val page = client.queue(filters, limit = 20, offset = 40)
            assertEquals(93L, page.total)
            assertEquals(40L, page.offset)
            assertEquals(listOf(41L), page.items.map { it.id })
        } finally {
            client.close()
        }
    }

    @Test
    fun opensClaimAndDirectionsWithStaffToken() = runTest {
        val client = client { request ->
            when (request.url.encodedPath) {
                "/api/operator/claims/42" -> {
                    assertGet(request, "/api/operator/claims/42")
                    respondJson(Json.encodeToString(operatorClaimCard(42)))
                }
                "/api/operator/directions" -> {
                    assertGet(request, "/api/operator/directions")
                    respondJson("""[{"code":"STANDARD","name":"Стандартная проверка","description":null}]""")
                }
                else -> error("Unexpected path ${request.url.encodedPath}")
            }
        }
        try {
            val card = client.claim(42)
            assertEquals("TS-0000042", card.claimNumber)
            assertEquals("Левое крыло", card.description)
            assertEquals(listOf(DirectionDto("STANDARD", "Стандартная проверка", null)), client.directions())
        } finally {
            client.close()
        }
    }

    @Test
    fun readsAttachmentBytesFromClaimScopedRoute() = runTest {
        val expected = byteArrayOf(37, 80, 68, 70, 0, -1)
        val client = client { request ->
            assertGet(request, "/api/operator/claims/42/files/7/content")
            respond(expected, HttpStatusCode.OK, headersOf(HttpHeaders.ContentType, "application/pdf"))
        }
        try {
            assertContentEquals(expected, client.attachment(42, 7))
        } finally {
            client.close()
        }
    }

    @Test
    fun missingAttachmentReturnsServerError() = runTest {
        val client = client { request ->
            assertGet(request, "/api/operator/claims/42/files/8/content")
            respondJson("""{"error":"NOT_FOUND","message":"Файл не найден"}""", HttpStatusCode.NotFound)
        }
        try {
            val error = assertFailsWith<ApiException> { client.attachment(42, 8) }
            assertEquals(404, error.status)
            assertEquals("Файл не найден", error.message)
        } finally {
            client.close()
        }
    }

    @Test
    fun expiredAccessTokenIsRefreshedForQueue() = runTest {
        val usedTokens = mutableListOf<String>()
        var refreshRequests = 0
        val client = client { request ->
            val bearer = request.headers[HttpHeaders.Authorization]
            when (request.url.encodedPath) {
                OperatorApi.REFRESH -> {
                    assertNull(bearer)
                    refreshRequests++
                    respondJson(session("next-access", "next-refresh"))
                }
                OperatorApi.QUEUE -> {
                    usedTokens += checkNotNull(bearer)
                    if (bearer == "Bearer next-access") {
                        respondJson("""{"items":[],"total":0,"limit":20,"offset":0}""")
                    } else {
                        respondJson("""{"error":"UNAUTHORIZED"}""", HttpStatusCode.Unauthorized)
                    }
                }
                else -> error("Unexpected path ${request.url.encodedPath}")
            }
        }
        try {
            assertEquals(0L, client.queue(OperatorQueueFilters(), limit = 20, offset = 0).total)
            assertEquals(listOf("Bearer staff-access", "Bearer next-access"), usedTokens)
            assertEquals(1, refreshRequests)
        } finally {
            client.close()
        }
    }

    @Test
    fun cancellingQueueReadDoesNotLoseRotatedSession() = runTest {
        val refreshStarted = CompletableDeferred<Unit>()
        val releaseRefresh = CompletableDeferred<Unit>()
        var refreshRequests = 0
        val client = client { request ->
            when (request.url.encodedPath) {
                OperatorApi.REFRESH -> {
                    refreshRequests++
                    if (refreshRequests == 1) {
                        refreshStarted.complete(Unit)
                        releaseRefresh.await()
                        respondJson(session("next-access", "next-refresh"))
                    } else {
                        respondJson("""{"error":"UNAUTHORIZED"}""", HttpStatusCode.Unauthorized)
                    }
                }
                OperatorApi.QUEUE ->
                    if (request.headers[HttpHeaders.Authorization] == "Bearer next-access") {
                        respondJson("""{"items":[],"total":0,"limit":5,"offset":0}""")
                    } else {
                        respondJson("""{"error":"UNAUTHORIZED"}""", HttpStatusCode.Unauthorized)
                    }
                else -> error("Unexpected request")
            }
        }
        try {
            val obsolete = launch { client.queue(OperatorQueueFilters(search = "old"), 5, 0) }
            refreshStarted.await()
            obsolete.cancel()
            yield()
            releaseRefresh.complete(Unit)
            obsolete.join()

            assertEquals(0L, client.queue(OperatorQueueFilters(search = "new"), 5, 0).total)
            assertEquals(1, refreshRequests)
        } finally {
            releaseRefresh.complete(Unit)
            client.close()
        }
    }

    @Test
    fun parallelExpiredRequestsShareOneRefresh() = runTest {
        val bothExpired = CompletableDeferred<Unit>()
        var expiredRequests = 0
        var refreshRequests = 0
        val client = client { request ->
            when (request.url.encodedPath) {
                OperatorApi.REFRESH -> {
                    refreshRequests++
                    check(refreshRequests == 1)
                    respondJson(session("next-access", "next-refresh"))
                }
                OperatorApi.QUEUE -> {
                    if (request.headers[HttpHeaders.Authorization] == "Bearer next-access") {
                        respondJson(Json.encodeToString(Page(listOf(operatorQueueItem(42)), 1, 5, 0)))
                    } else {
                        expiredRequests++
                        if (expiredRequests == 2) bothExpired.complete(Unit)
                        bothExpired.await()
                        respondJson("""{"error":"UNAUTHORIZED"}""", HttpStatusCode.Unauthorized)
                    }
                }
                else -> error("Unexpected request")
            }
        }
        try {
            val first = async { client.queue(OperatorQueueFilters(), 5, 0) }
            val second = async { client.queue(OperatorQueueFilters(), 5, 0) }
            assertEquals(1L, first.await().total)
            assertEquals(1L, second.await().total)
            assertEquals(1, refreshRequests)
        } finally {
            client.close()
        }
    }

    private suspend fun client(
        handle: suspend MockRequestHandleScope.(HttpRequestData) -> HttpResponseData,
    ): StaffApiClient {
        val client = StaffApiClient(MemoryStore(), "http://operator.test") { config ->
            HttpClient(MockEngine { request ->
                if (request.url.encodedPath == OperatorApi.LOGIN) respondJson(session()) else handle(request)
            }, config)
        }
        client.login("staff@operator.test", "password")
        return client
    }

    private fun assertGet(request: HttpRequestData, path: String) {
        assertEquals(HttpMethod.Get, request.method)
        assertEquals(path, request.url.encodedPath)
        assertEquals("Bearer staff-access", request.headers[HttpHeaders.Authorization])
    }

    private fun MockRequestHandleScope.respondJson(body: String, status: HttpStatusCode = HttpStatusCode.OK) =
        respond(body, status, headersOf(HttpHeaders.ContentType, "application/json"))

    private fun session(access: String = "staff-access", refresh: String = "staff-refresh") =
        Json.encodeToString(AuthResponse(access, 900, refresh, staffUser))
}

private const val ExampleTime = "2026-11-29T09:15:00Z"
private val staffUser = UserDto(9, Role.OPERATOR, "Мария Иванова", null, "staff@operator.test")
private val clientUser = UserDto(13, Role.CLIENT, "Виктор Петров", "+79000000103", null)

internal fun operatorQueueItem(id: Long) = QueueItem(
    id = id,
    claimNumber = "TS-" + id.toString().padStart(7, '0'),
    status = ClaimStatus.IN_REVIEW,
    directionCode = "MANUAL_REVIEW",
    directionName = "Ручная проверка",
    priority = 2,
    requiresManualReview = true,
    eventType = "CAR_DAMAGE",
    eventTypeName = "Повреждение автомобиля",
    clientName = clientUser.fullName,
    policyNumber = "KASKO-0042",
    assignedOperatorId = staffUser.id,
    assignedOperatorName = staffUser.fullName,
    submittedAt = ExampleTime,
    createdAt = ExampleTime,
    statusChangedAt = ExampleTime,
    dueAt = ExampleTime,
    isOverdue = true,
    filesCount = 1,
    analysesPending = 0,
    hasDuplicate = false,
    updatedAt = ExampleTime,
)

internal fun operatorClaimCard(id: Long) = ClaimCard(
    id = id,
    claimNumber = "TS-" + id.toString().padStart(7, '0'),
    status = ClaimStatus.IN_REVIEW,
    statusTitle = "На рассмотрении",
    eventType = "CAR_DAMAGE",
    eventTypeName = "Повреждение автомобиля",
    eventAt = ExampleTime,
    eventLocation = "Крытая парковка",
    description = "Левое крыло",
    contactPhone = clientUser.phone,
    directionCode = "MANUAL_REVIEW",
    priority = 2,
    requiresManualReview = true,
    assignedOperator = staffUser,
    duplicateOfClaimId = null,
    statusChangedAt = ExampleTime,
    dueAt = ExampleTime,
    isOverdue = true,
    details = buildJsonObject { },
    submittedAt = ExampleTime,
    createdAt = ExampleTime,
    updatedAt = ExampleTime,
    version = 3,
    client = clientUser,
    policy = null,
    participants = emptyList(),
    files = emptyList(),
    decisions = emptyList(),
    history = emptyList(),
    comments = emptyList(),
    infoRequests = emptyList(),
)
