package ru.tinsurance.server

import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.*
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withTimeout
import ru.tinsurance.api.ClaimStatus
import ru.tinsurance.api.MobileApi
import ru.tinsurance.api.mobile.TimelineEvent
import ru.tinsurance.api.path
import kotlin.test.*

class InfoRequestExpiryTest {
    private suspend fun ClaimFlow.needsInfo(): Long = glassDraft().id.also {
        val submitted = submit(it)
        assertEquals(ClaimStatus.NEEDS_INFO, submitted.status)
        assertNotNull(submitted.openInfoRequest?.dueAt)
    }

    private fun overdue(claimId: Long) =
        sql("update info_requests set due_at = now() - interval '1 minute' where claim_id = $claimId")

    @Test
    fun maintenanceCancelsOverdueOpenRequestOnceAndNotifiesTheClient() = claimFlowTest {
        val id = needsInfo()
        overdue(id)

        worker.maintenance()
        worker.maintenance()

        val expired = claim(id)
        assertEquals(ClaimStatus.CANCELLED, expired.status)
        assertNull(expired.openInfoRequest)
        assertNotNull(query("select closed_at from claims where id = $id"))
        assertEquals("CANCELLED", query("select status from info_requests where claim_id = $id and closed_at is not null"))
        val reason = assertNotNull(query("""
            select reason from claim_status_history where claim_id = $id and from_status = 'NEEDS_INFO'
              and to_status = 'CANCELLED' and actor_type = 'SYSTEM' and actor_id is null
        """.trimIndent()))
        assertTrue(reason.isNotBlank())
        val timeline = http.get(MobileApi.CLAIM_TIMELINE.path("id" to id)) { bearerAuth(token) }.body<List<TimelineEvent>>()
        val message = assertNotNull(timeline.single { it.status == ClaimStatus.CANCELLED }.comment)
        assertTrue(message.isNotBlank())
        assertNotEquals(reason, message)
        assertEquals(message, query("select body from notifications where claim_id = $id and channel = 'IN_APP' order by id desc limit 1"))
        assertEquals("1", query("""
            select count(*) from audit_log where claim_id = $id and action = 'STATUS_CHANGE'
              and actor_type = 'SYSTEM' and new_value = '"CANCELLED"'::jsonb
        """.trimIndent()))
        val resubmit = http.post(MobileApi.CLAIM_SUBMIT.path("id" to id)) { bearerAuth(token) }
        assertEquals(HttpStatusCode.Conflict, resubmit.status)
    }

    @Test
    fun maintenanceOnlyExpiresOpenDatedRequestsOnNeedsInfoClaims() = claimFlowTest {
        val future = needsInfo()
        val undated = needsInfo()
        val fulfilled = needsInfo()
        val analyzing = needsInfo()
        sql("update info_requests set due_at = null where claim_id = $undated")
        overdue(fulfilled)
        sql("update info_requests set status = 'FULFILLED', closed_at = now() where claim_id = $fulfilled")
        overdue(analyzing)
        sql("update claims set status = 'SUBMITTED' where id = $analyzing")
        sql("update claims set status = 'IN_ANALYSIS' where id = $analyzing")

        try {
            worker.maintenance()

            assertEquals(ClaimStatus.NEEDS_INFO.name, status(future))
            assertEquals(ClaimStatus.NEEDS_INFO.name, status(undated))
            assertEquals(ClaimStatus.NEEDS_INFO.name, status(fulfilled))
            assertEquals("FULFILLED", query("select status from info_requests where claim_id = $fulfilled"))
            assertEquals(ClaimStatus.IN_ANALYSIS.name, status(analyzing))
            assertEquals("OPEN", query("select status from info_requests where claim_id = $analyzing"))
        } finally {
            sql("update claims set status = 'CANCELLED', closed_at = now() where id = $analyzing")
        }
    }

    @Test
    fun maintenanceSkipsTheSubmitLockAndPreservesTheNewRequest() = claimFlowTest {
        val id = needsInfo()
        val previous = assertNotNull(claim(id).openInfoRequest)
        overdue(id)

        coroutineScope {
            TestDatabase.connection().use { connection ->
                connection.autoCommit = false
                connection.createStatement().use { statement ->
                    statement.executeQuery("select id from claims where id = $id for update").use { assertTrue(it.next()) }
                }
                val maintenance = async { worker.maintenance() }
                try {
                    withTimeout(10_000) { maintenance.await() }
                    assertEquals(ClaimStatus.NEEDS_INFO.name, status(id))
                } finally {
                    connection.rollback()
                }
            }
        }

        val replacement = assertNotNull(submit(id).openInfoRequest)
        assertNotEquals(previous.id, replacement.id)
        worker.maintenance()
        assertEquals(ClaimStatus.NEEDS_INFO, claim(id).status)
        assertEquals(replacement, claim(id).openInfoRequest)
    }
}
