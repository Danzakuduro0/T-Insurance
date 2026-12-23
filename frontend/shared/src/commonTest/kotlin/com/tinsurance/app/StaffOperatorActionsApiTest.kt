package com.tinsurance.app

import com.tinsurance.app.data.ApiException
import com.tinsurance.app.data.MemoryStore
import com.tinsurance.app.data.OperatorClaimCommand
import com.tinsurance.app.data.OperatorWorkApi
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
import ru.tinsurance.api.DecisionKind
import ru.tinsurance.api.Role
import ru.tinsurance.api.UserDto
import ru.tinsurance.api.operator.CancelClaimRequest
import ru.tinsurance.api.operator.ConfirmDecisionRequest
import ru.tinsurance.api.operator.OverrideDecisionRequest
import ru.tinsurance.api.operator.PhotoQualityReviewRequest
import ru.tinsurance.api.operator.ReopenClaimRequest
import ru.tinsurance.api.operator.ReleaseClaimRequest
import ru.tinsurance.api.operator.RequestMaterialsRequest
import ru.tinsurance.api.operator.RequestedMaterial
import ru.tinsurance.api.operator.ReviewResultRequest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertNull

class StaffOperatorActionsApiTest {
    @Test
    fun sendsAuthenticatedActionsAndDecodesReturnedClaimCard() = runTest {
        val actions = listOf(
            Action(OperatorClaimCommand.Take, "take"),
            Action(OperatorClaimCommand.StartReview, "start-review"),
            Action(OperatorClaimCommand.Complete(77), "complete"),
            Action(
                OperatorClaimCommand.Release(ReleaseClaimRequest("Передать в очередь")),
                "release",
                """{"reason":"Передать в очередь"}""",
            ),
            Action(
                OperatorClaimCommand.RequestMaterials(
                    RequestMaterialsRequest(
                        message = "Пришлите фотографии",
                        items = listOf(RequestedMaterial(documentType = "PHOTO", minCount = 2, comment = "Фото сбоку")),
                    ),
                ),
                "request-materials",
                """{"message":"Пришлите фотографии","items":[{"documentType":"PHOTO","minCount":2,"comment":"Фото сбоку"}]}""",
            ),
            Action(
                OperatorClaimCommand.SaveReviewResult(ReviewResultRequest("Проверено", "Решение принято")),
                "review-result",
                """{"summary":"Проверено","clientComment":"Решение принято"}""",
                method = HttpMethod.Put,
            ),
            Action(
                OperatorClaimCommand.Cancel(CancelClaimRequest("Дубликат", "Обращение уже зарегистрировано")),
                "cancel",
                """{"reason":"Дубликат","clientComment":"Обращение уже зарегистрировано"}""",
            ),
            Action(
                OperatorClaimCommand.Reopen(ReopenClaimRequest("Повторная проверка", 21)),
                "reopen",
                """{"reason":"Повторная проверка","operatorId":21}""",
            ),
            Action(
                OperatorClaimCommand.ReturnToQueue(ReleaseClaimRequest("Исправление статуса")),
                "return-to-queue",
                """{"reason":"Исправление статуса"}""",
            ),
            Action(
                OperatorClaimCommand.ReviewPhoto(18, PhotoQualityReviewRequest(false, "Нужен общий план")),
                "files/18/quality",
                """{"acceptable":false,"reason":"Нужен общий план"}""",
            ),
            Action(
                OperatorClaimCommand.Confirm(ConfirmDecisionRequest(DecisionKind.ROUTING)),
                "decisions/confirm",
                """{"kind":"ROUTING"}""",
            ),
            Action(
                OperatorClaimCommand.Override(OverrideDecisionRequest(DecisionKind.PRIORITY, "Срочная проверка", priority = 3)),
                "decisions/override",
                """{"kind":"PRIORITY","reason":"Срочная проверка","priority":3}""",
            ),
        )
        val returnedCard = operatorClaimCard(ClaimId).copy(version = 4)
        val cardJson = Json.encodeToString(returnedCard)
        val engine = MockEngine { request ->
            respondJson(if (request.url.encodedPath == LoginPath) SessionJson else cardJson)
        }

        engine.withStaffApi { api ->
            for (action in actions) {
                assertEquals(returnedCard, api.execute(ClaimId, action.command), action.suffix)
            }

            val actionRequests = engine.requestHistory.drop(1)
            assertEquals(actions.size, actionRequests.size)
            for ((action, request) in actions.zip(actionRequests)) {
                val path = "$ClaimPath/" + action.suffix
                assertEquals(path, request.url.encodedPath)
                assertEquals(action.method, request.method, path)
                if (action.command is OperatorClaimCommand.Complete) {
                    assertEquals("77", request.url.parameters["reviewResultId"], path)
                }
                assertEquals("Bearer staff-access", request.headers[HttpHeaders.Authorization], path)
                if (action.json == null) {
                    assertIs<OutgoingContent.NoContent>(request.body, path)
                    assertNull(request.headers[HttpHeaders.ContentType], path)
                } else {
                    val body = assertIs<OutgoingContent.ByteArrayContent>(request.body, path)
                    assertEquals(ContentType.Application.Json, body.contentType?.withoutParameters(), path)
                    assertEquals(
                        Json.parseToJsonElement(action.json),
                        Json.parseToJsonElement(body.bytes().decodeToString()),
                        path,
                    )
                }
            }
        }
    }

    @Test
    fun preservesForbiddenAndConflictStatusAndMessage() = runTest {
        val engine = MockEngine { request ->
            when (request.url.encodedPath) {
                LoginPath -> respondJson(SessionJson)
                "$ClaimPath/complete" -> respondJson(
                    """{"error":"CONFLICT","message":"Сначала сохраните итог текущего рассмотрения"}""",
                    HttpStatusCode.Conflict,
                )
                "$ClaimPath/cancel" -> respondJson(
                    """{"error":"FORBIDDEN","message":"Закрыть обращение может назначенный оператор или администратор"}""",
                    HttpStatusCode.Forbidden,
                )
                else -> error("Unexpected path " + request.url.encodedPath)
            }
        }

        engine.withStaffApi { api ->
            val conflict = assertFailsWith<ApiException> { api.execute(ClaimId, OperatorClaimCommand.Complete(77)) }
            assertEquals(409, conflict.status)
            assertEquals("Сначала сохраните итог текущего рассмотрения", conflict.message)
            assertFalse(conflict.unauthorized)

            val cancel = OperatorClaimCommand.Cancel(CancelClaimRequest("Дубликат", "Ошибка регистрации"))
            val forbidden = assertFailsWith<ApiException> { api.execute(ClaimId, cancel) }
            assertEquals(403, forbidden.status)
            assertEquals("Закрыть обращение может назначенный оператор или администратор", forbidden.message)
            assertFalse(forbidden.unauthorized)
            assertEquals(3, engine.requestHistory.size)
        }
    }

    private suspend fun MockEngine.withStaffApi(test: suspend (OperatorWorkApi) -> Unit) {
        val client = StaffApiClient(MemoryStore(), "https://operator.test/staff") { HttpClient(this, it) }
        try {
            client.login("staff@operator.test", "password")
            test(client)
        } finally {
            client.close()
            close()
        }
    }

    private fun MockRequestHandleScope.respondJson(body: String, status: HttpStatusCode = HttpStatusCode.OK) =
        respond(body, status, headersOf(HttpHeaders.ContentType, "application/json"))

    private data class Action(
        val command: OperatorClaimCommand,
        val suffix: String,
        val json: String? = null,
        val method: HttpMethod = HttpMethod.Post,
    )

    private companion object {
        const val ClaimId = 4_294_967_298L
        const val ClaimPath = "/staff/api/operator/claims/$ClaimId"
        const val LoginPath = "/staff/api/operator/auth/login"

        val SessionJson = Json.encodeToString(
            AuthResponse("staff-access", 900, "staff-refresh", UserDto(9, Role.OPERATOR, "Мария Иванова", null, "staff@operator.test")),
        )
    }
}
