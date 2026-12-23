package ru.tinsurance.server

import io.ktor.client.call.body
import io.ktor.client.request.*
import io.ktor.client.statement.readRawBytes
import io.ktor.http.*
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import ru.tinsurance.api.*
import ru.tinsurance.api.mobile.NotificationsPage
import ru.tinsurance.api.mobile.TimelineEvent
import ru.tinsurance.api.operator.*
import ru.tinsurance.server.demo.DemoData
import ru.tinsurance.server.files.StubS3Bucket
import java.net.URI
import kotlin.test.*

class WebWorkflowTest {
    @Test
    fun clientSubmissionCanBeReadCorrectedAndClosedByStaff() = StubS3Bucket().use { bucket ->
        FakeMl().use { ml ->
            ml.respond = { HttpStatusCode.OK.value to FakeMl.ok("DENT", 0.4) }
            claimFlowTest("analysis.mlUrl" to ml.url, "assignment.autoAssign" to "false", *bucket.settings()) {
                val (claim, files) = readyClaim()
                val operator = http.loginOperator()
                val administrator = http.loginOperator(DemoData.ADMIN)
                val claimId = "id" to claim.id

                assertEquals(ClaimStatus.IN_ANALYSIS, submit(claim.id).status)
                runWorker()
                val queued = http.get(OperatorApi.CLAIM.path(claimId)) {
                    bearerAuth(operator.accessToken)
                }.body<ClaimCard>()
                assertEquals(ClaimStatus.QUEUED, queued.status)
                assertEquals("MANUAL_REVIEW", queued.directionCode)
                assertTrue(queued.requiresManualReview)

                val material = files.first()
                val content = http.get(OperatorApi.CLAIM_FILE_CONTENT.path(claimId, "fileId" to material.id)) {
                    bearerAuth(operator.accessToken)
                }
                val mlRequest = ml.requests.first { it["document_id"]?.jsonPrimitive?.content == material.id.toString() }
                val storageKey = mlRequest.getValue("storage_key").jsonPrimitive.content
                val imageUrl = URI(mlRequest.getValue("image_url").jsonPrimitive.content)
                assertEquals("/test-bucket/$storageKey", imageUrl.path)
                assertTrue(imageUrl.rawQuery.contains("X-Amz-Signature="))
                assertTrue(imageUrl.rawQuery.contains("X-Amz-Expires=120"))
                val storedBytes = bucket.objects.getValue(storageKey)
                val mlImage = imageUrl.toURL().openConnection().apply {
                    connectTimeout = 2_000
                    readTimeout = 2_000
                }.getInputStream().use { it.readBytes() }
                assertContentEquals(storedBytes, mlImage)
                assertEquals(HttpStatusCode.OK, content.status)
                assertContentEquals(storedBytes, content.readRawBytes())

                assertEquals(HttpStatusCode.Forbidden, http.get(OperatorApi.DASHBOARD) { bearerAuth(operator.accessToken) }.status)
                assertEquals(HttpStatusCode.OK, http.get(OperatorApi.DASHBOARD) { bearerAuth(administrator.accessToken) }.status)
                val assigned = http.post(OperatorApi.CLAIM_ASSIGN.path(claimId)) {
                    bearerAuth(administrator.accessToken)
                    contentType(ContentType.Application.Json)
                    setBody(AssignClaimRequest(operator.user.id, "Назначение для ручной проверки"))
                }.body<ClaimCard>()
                assertEquals(ClaimStatus.ASSIGNED, assigned.status)
                assertEquals(operator.user.id, assigned.assignedOperator?.id)

                assertEquals(ClaimStatus.IN_REVIEW, http.post(OperatorApi.CLAIM_START_REVIEW.path(claimId)) {
                    bearerAuth(operator.accessToken)
                }.body<ClaimCard>().status)
                val original = queued.decisions.single { it.kind == DecisionKind.DAMAGE && it.isCurrent }
                val corrected = http.post(OperatorApi.CLAIM_DECISION_OVERRIDE.path(claimId)) {
                    bearerAuth(operator.accessToken)
                    contentType(ContentType.Application.Json)
                    setBody(OverrideDecisionRequest(DecisionKind.DAMAGE, "На снимке видна царапина", damageType = DamageType.SCRATCH))
                }.body<ClaimCard>()
                val override = corrected.decisions.single { it.kind == DecisionKind.DAMAGE && it.isCurrent }
                assertEquals(original.id, override.supersedesId)
                assertEquals(DecisionAction.OVERRIDE, override.action)
                val savedOriginal = corrected.decisions.single { it.id == original.id }
                assertFalse(savedOriginal.isCurrent)
                assertEquals("DENT", savedOriginal.value.jsonObject.getValue("damageType").jsonPrimitive.content)

                val notice = "Рассмотрение учебного обращения завершено"
                val review = http.put(OperatorApi.CLAIM_REVIEW_RESULT.path(claimId)) {
                    bearerAuth(operator.accessToken)
                    contentType(ContentType.Application.Json)
                    setBody(ReviewResultRequest("Материалы проверены", notice))
                }.body<ClaimCard>().decisions.single { it.kind == DecisionKind.REVIEW_RESULT && it.isCurrent }
                val completed = http.post(OperatorApi.CLAIM_COMPLETE.path(claimId)) {
                    bearerAuth(operator.accessToken)
                    parameter("reviewResultId", review.id)
                }.body<ClaimCard>()
                assertEquals(ClaimStatus.COMPLETED, completed.status)

                val timeline = http.get(MobileApi.CLAIM_TIMELINE.path(claimId)) { bearerAuth(token) }.body<List<TimelineEvent>>()
                assertEquals(notice, timeline.single { it.status == ClaimStatus.COMPLETED }.comment)
                assertTrue(timeline.none { it.status in setOf(ClaimStatus.QUEUED, ClaimStatus.ASSIGNED) })
                val inbox = http.get(MobileApi.NOTIFICATIONS) { bearerAuth(token) }.body<NotificationsPage>()
                val notification = inbox.items.single { it.claimId == claim.id && it.body == notice }
                assertNull(notification.readAt)
                val reader = http.loginClient()
                val readPath = MobileApi.NOTIFICATION_READ.path("id" to notification.id)
                assertEquals(HttpStatusCode.NotFound, http.post(readPath) { bearerAuth(reader.accessToken) }.status)
                assertEquals(HttpStatusCode.OK, http.post(readPath) { bearerAuth(token) }.status)
            }
        }
    }
}
