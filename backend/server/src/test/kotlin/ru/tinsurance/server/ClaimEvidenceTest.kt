package ru.tinsurance.server

import io.ktor.client.call.body
import io.ktor.client.request.*
import io.ktor.http.*
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import ru.tinsurance.api.*
import ru.tinsurance.api.operator.ClaimAuditEvent
import ru.tinsurance.api.operator.ClaimCard
import ru.tinsurance.api.operator.PhotoQualityReviewRequest
import ru.tinsurance.server.demo.DemoData
import kotlin.test.*

class ClaimEvidenceTest {
    @Test
    fun staffCanPageThroughAuditButDraftsAndClientTokensAreExcluded() = claimFlowTest {
        val claim = glassDraft()
        val path = OperatorApi.CLAIM_AUDIT.path("id" to claim.id)
        val operator = http.loginOperator()
        val admin = http.loginOperator(DemoData.ADMIN)
        assertEquals(HttpStatusCode.Unauthorized, http.get(path) { bearerAuth(token) }.status)
        assertEquals(HttpStatusCode.NotFound, http.get(path) { bearerAuth(operator.accessToken) }.status)
        submit(claim.id)
        runWorker()

        val page = http.get(path) {
            bearerAuth(admin.accessToken)
            parameter("limit", 1)
        }.body<Page<ClaimAuditEvent>>()
        assertTrue(page.total > 1)
        assertEquals(1, page.items.size)
        val log = http.get(path) { bearerAuth(operator.accessToken) }.body<Page<ClaimAuditEvent>>().items
        assertTrue(log.any { it.action == "STATUS_CHANGE" && it.newValue?.jsonPrimitive?.content == "NEEDS_INFO" })
        val delivered = log.filter { it.action == "NOTIFICATION_SENT" && it.entityType == "NOTIFICATION" }
        assertEquals(listOf("IN_APP", "IN_APP", "PUSH", "PUSH", "SMS"),
            delivered.map { it.newValue?.jsonPrimitive?.content }.sortedBy { it })
        assertEquals(delivered.size, delivered.map { it.entityId }.toSet().size)
        assertTrue(log.any { it.actorId == userId && !it.actorName.isNullOrBlank() })
    }

    @Test
    fun photoQualityReviewKeepsOriginalAnalysisAndRequiresClaimAccess() = FakeMl().use { ml ->
        claimFlowTest("analysis.mlUrl" to ml.url, "assignment.autoAssign" to "false") {
            val (claim, files) = readyClaim()
            try {
                submit(claim.id)
                runWorker()
                val operator = http.loginOperator()
                val outsider = http.loginOperator(DemoData.OPERATOR_1)
                assertEquals(HttpStatusCode.OK, http.post(OperatorApi.CLAIM_TAKE.path("id" to claim.id)) {
                    bearerAuth(operator.accessToken)
                }.status)
                val file = files.first()
                val path = OperatorApi.CLAIM_FILE_QUALITY.path("id" to claim.id, "fileId" to file.id)
                val request = PhotoQualityReviewRequest(false, "Снимок не показывает участок повреждения")
                suspend fun review(token: String, payload: PhotoQualityReviewRequest) = http.post(path) {
                    bearerAuth(token)
                    contentType(ContentType.Application.Json)
                    setBody(payload)
                }

                assertEquals(HttpStatusCode.Forbidden, review(outsider.accessToken, request).status)
                assertEquals(HttpStatusCode.BadRequest, review(operator.accessToken, request.copy(reason = " ")).status)
                val card = review(operator.accessToken, request).body<ClaimCard>()
                val updated = card.files.single { it.file.id == file.id }
                assertEquals(true, updated.analysis?.qualityOk)
                assertEquals(false, updated.qualityReview?.acceptable)
                assertEquals(request.reason, updated.qualityReview?.reason)
                assertEquals(HttpStatusCode.Conflict, review(operator.accessToken, request).status)

                val audit = http.get(OperatorApi.CLAIM_AUDIT.path("id" to claim.id)) {
                    bearerAuth(operator.accessToken)
                }.body<Page<ClaimAuditEvent>>().items.single { it.action == "PHOTO_QUALITY_REVIEW" }
                assertEquals("true", audit.oldValue?.jsonObject?.get("acceptable")?.jsonPrimitive?.content)
                assertEquals("false", audit.newValue?.jsonObject?.get("acceptable")?.jsonPrimitive?.content)
                assertEquals(file.id, audit.entityId)
                assertEquals(operator.user.id, audit.actorId)
            } finally {
                sql("""
                    update claims set status = 'CANCELLED', closed_at = now()
                     where id = ${claim.id} and status in ('IN_ANALYSIS', 'QUEUED', 'ASSIGNED', 'IN_REVIEW')
                """.trimIndent())
            }
        }
    }
}
