package com.tinsurance.app

import com.tinsurance.app.data.AdminApi
import com.tinsurance.app.data.ApiException
import com.tinsurance.app.data.MemoryStore
import com.tinsurance.app.data.StaffApiClient
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.MockRequestHandleScope
import io.ktor.client.engine.mock.respond
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpMethod
import io.ktor.http.HttpStatusCode
import io.ktor.http.content.OutgoingContent
import io.ktor.http.headersOf
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import ru.tinsurance.api.AuthResponse
import ru.tinsurance.api.ClaimStatus
import ru.tinsurance.api.OperatorAvailability
import ru.tinsurance.api.Role
import ru.tinsurance.api.UserDto
import ru.tinsurance.api.operator.AssignClaimRequest
import ru.tinsurance.api.operator.DashboardDto
import ru.tinsurance.api.operator.OperatorDto
import ru.tinsurance.api.operator.ProcessingMetricsDto
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs

class StaffAdminApiTest {
    @Test
    fun sendsAuthorizedAdminRequestsAndDecodesResponses() = runTest {
        val operator = UserDto(OperatorId, Role.OPERATOR, "Мария Иванова", null, "operator@operator.test")
        val operators = listOf(OperatorDto(operator.id, operator.fullName, OperatorAvailability.ONLINE, listOf("STANDARD"), 1, 3))
        val dashboard = DashboardDto(
            generatedAt = "2026-10-10T00:00:00Z",
            queues = emptyList(),
            operators = operators,
            metrics = ProcessingMetricsDto(
                submittedClaims = 2,
                assignedSamples = 1,
                averageFirstAssignmentSeconds = 15.0,
                completedSamples = 0,
                averageCompletionSeconds = null,
                needsInfoClaims = 0,
                needsInfoShare = 0.0,
            ),
            overloadWarning = false,
            recommendations = emptyList(),
            queuedThreshold = 10,
            overdueThreshold = 2,
        )
        val assigned = operatorClaimCard(ClaimId).copy(
            status = ClaimStatus.ASSIGNED,
            statusTitle = "Назначено",
            assignedOperator = operator,
            version = 4,
        )
        val engine = MockEngine { request ->
            when (request.url.encodedPath) {
                LoginPath -> respondJson(SessionJson)
                DashboardPath -> respondJson(Json.encodeToString(dashboard))
                OperatorsPath -> respondJson(Json.encodeToString(operators))
                AssignPath -> respondJson(Json.encodeToString(assigned))
                else -> error("Unexpected path " + request.url.encodedPath)
            }
        }

        engine.withAdminApi { api ->
            assertEquals(dashboard, api.dashboard())
            assertEquals(operators, api.operators())
            assertEquals(assigned, api.assign(ClaimId, AssignClaimRequest(OperatorId, "Срочная проверка")))

            val requests = engine.requestHistory.drop(1)
            assertEquals(
                listOf(HttpMethod.Get to DashboardPath, HttpMethod.Get to OperatorsPath, HttpMethod.Post to AssignPath),
                requests.map { it.method to it.url.encodedPath },
            )
            requests.forEach {
                assertEquals("Bearer staff-access", it.headers[HttpHeaders.Authorization], it.url.encodedPath)
            }
            val body = assertIs<OutgoingContent.ByteArrayContent>(requests.last().body)
            assertEquals(ContentType.Application.Json, body.contentType?.withoutParameters())
            assertEquals(
                Json.parseToJsonElement("""{"operatorId":$OperatorId,"reason":"Срочная проверка"}"""),
                Json.parseToJsonElement(body.bytes().decodeToString()),
            )
        }
    }

    @Test
    fun preservesServerStatusAndMessage() = runTest {
        val engine = MockEngine { request ->
            when (request.url.encodedPath) {
                LoginPath -> respondJson(SessionJson)
                DashboardPath -> respondJson(
                    """{"error":"FORBIDDEN","message":"Dashboard доступен только администратору"}""",
                    HttpStatusCode.Forbidden,
                )
                AssignPath -> respondJson(
                    """{"error":"CONFLICT","message":"Назначить можно обращение из очереди или в работе"}""",
                    HttpStatusCode.Conflict,
                )
                else -> error("Unexpected path " + request.url.encodedPath)
            }
        }

        engine.withAdminApi { api ->
            val forbidden = assertFailsWith<ApiException> { api.dashboard() }
            assertEquals(403, forbidden.status)
            assertEquals("Dashboard доступен только администратору", forbidden.message)

            val conflict = assertFailsWith<ApiException> { api.assign(ClaimId, AssignClaimRequest(OperatorId, "Срочная проверка")) }
            assertEquals(409, conflict.status)
            assertEquals("Назначить можно обращение из очереди или в работе", conflict.message)
        }
    }

    private suspend fun MockEngine.withAdminApi(test: suspend (AdminApi) -> Unit) {
        val client = StaffApiClient(MemoryStore(), "https://operator.test/staff") { HttpClient(this, it) }
        try {
            client.login(AdminEmail, "password")
            test(client)
        } finally {
            client.close()
            close()
        }
    }

    private fun MockRequestHandleScope.respondJson(body: String, status: HttpStatusCode = HttpStatusCode.OK) =
        respond(body, status, headersOf(HttpHeaders.ContentType, "application/json"))

    private companion object {
        const val ClaimId = 4_294_967_298L
        const val OperatorId = 4_294_967_303L
        const val AdminEmail = "admin@operator.test"
        const val LoginPath = "/staff/api/operator/auth/login"
        const val DashboardPath = "/staff/api/operator/dashboard"
        const val OperatorsPath = "/staff/api/operator/operators"
        const val AssignPath = "/staff/api/operator/claims/$ClaimId/assign"

        val SessionJson = Json.encodeToString(
            AuthResponse("staff-access", 900, "staff-refresh", UserDto(9, Role.ADMIN, "Администратор", null, AdminEmail)),
        )
    }
}
