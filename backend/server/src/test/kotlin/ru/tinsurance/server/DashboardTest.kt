package ru.tinsurance.server

import io.ktor.client.request.*
import io.ktor.client.statement.bodyAsText
import io.ktor.http.*
import io.ktor.server.config.MapApplicationConfig
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.decodeFromJsonElement
import kotlinx.serialization.json.jsonObject
import ru.tinsurance.api.*
import ru.tinsurance.api.operator.*
import ru.tinsurance.server.claims.*
import ru.tinsurance.server.common.tx
import ru.tinsurance.server.dashboard.*
import ru.tinsurance.server.demo.DemoData
import java.time.OffsetDateTime
import java.time.ZoneId
import kotlin.test.*

class DashboardTest {
    private class Rollback : RuntimeException()

    @Test
    fun onlyAdminCanReadDashboardAndConfiguredThresholdsAreReturned() = apiTest(
        TestDatabase.config("dashboard.queuedThreshold" to "2", "dashboard.overdueThreshold" to "1"),
    ) { http ->
        val admin = http.loginOperator(DemoData.ADMIN)
        val response = http.get(OperatorApi.DASHBOARD) { bearerAuth(admin.accessToken) }
        assertEquals(HttpStatusCode.OK, response.status)
        val payload = Json.parseToJsonElement(response.bodyAsText()).jsonObject
        val dashboard = Json.decodeFromJsonElement<DashboardDto>(payload)
        val metricsPayload = payload.getValue("metrics").jsonObject
        val newFields = setOf(
            "createdToday", "inReviewClaims", "overdueClaims",
            "firstReviewSamples", "averageFirstReviewSeconds", "needsInfoTransitions",
        )
        assertTrue(metricsPayload.keys.containsAll(newFields), "Dashboard metrics fields: ${metricsPayload.keys}")
        val legacyMetrics = Json.decodeFromJsonElement<ProcessingMetricsDto>(JsonObject(metricsPayload - newFields))
        assertEquals(dashboard.metrics.copy(
            createdToday = 0, inReviewClaims = 0, overdueClaims = 0, firstReviewSamples = 0,
            averageFirstReviewSeconds = null, needsInfoTransitions = 0,
        ), legacyMetrics)
        assertEquals(2, dashboard.queuedThreshold)
        assertEquals(1, dashboard.overdueThreshold)
        assertTrue(dashboard.queues.isNotEmpty())
        assertTrue(dashboard.operators.isNotEmpty())
        assertEquals(dashboard.queues.any { it.overloadWarning }, dashboard.overloadWarning)
        val operator = http.loginOperator()
        assertEquals(HttpStatusCode.Forbidden, http.get(OperatorApi.DASHBOARD) { bearerAuth(operator.accessToken) }.status)
        val client = http.loginClient()
        assertEquals(HttpStatusCode.Unauthorized, http.get(OperatorApi.DASHBOARD) { bearerAuth(client.accessToken) }.status)
        assertEquals(HttpStatusCode.Unauthorized, http.get(OperatorApi.DASHBOARD).status)
    }

    @Test
    fun metricsKeepFirstAssignmentAndReviewAcrossResubmissionAndReopen() = claimFlowTest {
        val completed = glassDraft().id
        val cancelled = glassDraft().id
        val operatorId = query("select min(id) from users where role='OPERATOR'")!!.toLong()
        val adminId = query("select min(id) from users where role='ADMIN'")!!.toLong()
        val now = OffsetDateTime.now()
        val at = now.minusDays(1)
        val timeZone = DashboardConfig.from(MapApplicationConfig()).timeZone
        assertFailsWith<Rollback> {
            TestDatabase.database.tx {
                exec("update claims set submitted_at=null")
                fun metrics() = DashboardQueries.metrics(this, timeZone, now)
                val empty = metrics()
                assertEquals(0L, empty.submittedClaims)
                assertNull(empty.averageFirstAssignmentSeconds)
                assertEquals(0L, empty.firstReviewSamples)
                assertNull(empty.averageFirstReviewSeconds)
                assertNull(empty.averageCompletionSeconds)
                assertNull(empty.needsInfoShare)
                val client = Actor.client(userId)
                val operator = Actor(ActorType.OPERATOR, operatorId)
                exec("update claims set assigned_operator_id=$operatorId, direction_code='STANDARD', priority=1 where id=$completed")
                fun move(id: Long, from: ClaimStatus, to: ClaimStatus, seconds: Long, actor: Actor = Actor.SYSTEM) =
                    ClaimStatusService.transition(id, from, to, actor, reason = "test", at = at.plusSeconds(seconds))
                move(completed, ClaimStatus.DRAFT, ClaimStatus.SUBMITTED, 0, client)
                move(completed, ClaimStatus.SUBMITTED, ClaimStatus.NEEDS_INFO, 10)
                move(completed, ClaimStatus.NEEDS_INFO, ClaimStatus.SUBMITTED, 20, client)
                move(completed, ClaimStatus.SUBMITTED, ClaimStatus.IN_ANALYSIS, 21)
                move(completed, ClaimStatus.IN_ANALYSIS, ClaimStatus.QUEUED, 22)
                move(completed, ClaimStatus.QUEUED, ClaimStatus.ASSIGNED, 60)
                move(completed, ClaimStatus.ASSIGNED, ClaimStatus.QUEUED, 90, operator)
                move(completed, ClaimStatus.QUEUED, ClaimStatus.ASSIGNED, 120)
                move(completed, ClaimStatus.ASSIGNED, ClaimStatus.IN_REVIEW, 180, operator)
                move(completed, ClaimStatus.IN_REVIEW, ClaimStatus.COMPLETED, 300, operator)
                move(cancelled, ClaimStatus.DRAFT, ClaimStatus.SUBMITTED, 0, client)
                move(cancelled, ClaimStatus.SUBMITTED, ClaimStatus.NEEDS_INFO, 30)
                move(cancelled, ClaimStatus.NEEDS_INFO, ClaimStatus.SUBMITTED, 60, client)
                move(cancelled, ClaimStatus.SUBMITTED, ClaimStatus.NEEDS_INFO, 90)
                move(cancelled, ClaimStatus.NEEDS_INFO, ClaimStatus.CANCELLED, 600, client)
                val beforeReopen = metrics()
                assertEquals(2L, beforeReopen.submittedClaims)
                assertEquals(1L, beforeReopen.assignedSamples)
                assertEquals(60.0, beforeReopen.averageFirstAssignmentSeconds)
                assertEquals(1L, beforeReopen.firstReviewSamples)
                assertEquals(180.0, beforeReopen.averageFirstReviewSeconds)
                assertEquals(1L, beforeReopen.completedSamples)
                assertEquals(300.0, beforeReopen.averageCompletionSeconds)
                assertEquals(2L, beforeReopen.needsInfoClaims)
                assertEquals(1.0, beforeReopen.needsInfoShare)
                assertEquals(empty.needsInfoTransitions + 3, beforeReopen.needsInfoTransitions)

                move(completed, ClaimStatus.COMPLETED, ClaimStatus.IN_REVIEW, 420, Actor(ActorType.ADMIN, adminId))
                val reopened = metrics()
                assertEquals(beforeReopen.firstReviewSamples, reopened.firstReviewSamples)
                assertEquals(beforeReopen.averageFirstReviewSeconds, reopened.averageFirstReviewSeconds)
                assertEquals(beforeReopen.inReviewClaims + 1, reopened.inReviewClaims)
                assertEquals(0L, reopened.completedSamples)
                assertNull(reopened.averageCompletionSeconds)
                throw Rollback()
            }
        }
        assertEquals("DRAFT", status(completed))
    }

    @Test
    fun queueAndDashboardTotalsUseCurrentStatusSla() = claimFlowTest {
        val id = glassDraft().id
        val operatorId = query("select min(id) from users where role='OPERATOR'")!!.toLong()
        val operator = Actor(ActorType.OPERATOR, operatorId)
        val now = OffsetDateTime.now()
        val timeZone = DashboardConfig.from(MapApplicationConfig()).timeZone
        assertFailsWith<Rollback> {
            TestDatabase.database.tx {
                exec("insert into directions(code,name) values ('DASH_TEST','Dashboard test')")
                fun metrics() = DashboardQueries.metrics(this, timeZone, now)
                val baseline = metrics()
                val old = now.minusDays(10)
                ClaimStatusService.transition(id, ClaimStatus.DRAFT, ClaimStatus.SUBMITTED, Actor.client(userId), at = old)
                ClaimStatusService.transition(id, ClaimStatus.SUBMITTED, ClaimStatus.IN_ANALYSIS, Actor.SYSTEM, at = old)
                exec("update claims set direction_code='DASH_TEST', priority=3 where id=$id")
                ClaimStatusService.transition(id, ClaimStatus.IN_ANALYSIS, ClaimStatus.QUEUED, Actor.SYSTEM, at = old)
                val queued = DashboardQueries.queues().single { it.directionCode == "DASH_TEST" }
                assertEquals(1L, queued.queued)
                assertEquals(1L, queued.queuedUrgent)
                assertEquals(1L, queued.overdue)
                assertNotNull(queued.oldestQueuedAt)
                assertEquals(baseline.overdueClaims + 1, metrics().overdueClaims)
                exec("update claims set assigned_operator_id=$operatorId where id=$id")
                ClaimStatusService.transition(id, ClaimStatus.QUEUED, ClaimStatus.ASSIGNED, Actor.SYSTEM, at = old)
                val cleared = DashboardQueries.queues().single { it.directionCode == "DASH_TEST" }
                assertEquals(0L, cleared.queued)
                assertEquals(0L, cleared.overdue)
                assertNull(cleared.oldestQueuedAt)
                val assigned = metrics()
                assertEquals(baseline.inReviewClaims, assigned.inReviewClaims)
                assertEquals(baseline.overdueClaims + 1, assigned.overdueClaims)

                ClaimStatusService.transition(id, ClaimStatus.ASSIGNED, ClaimStatus.IN_REVIEW, operator, at = old)
                val review = metrics()
                assertEquals(baseline.inReviewClaims + 1, review.inReviewClaims)
                assertEquals(baseline.overdueClaims + 1, review.overdueClaims)

                ClaimStatusService.transition(id, ClaimStatus.IN_REVIEW, ClaimStatus.COMPLETED, operator, at = old)
                val finished = metrics()
                assertEquals(baseline.inReviewClaims, finished.inReviewClaims)
                assertEquals(baseline.overdueClaims, finished.overdueClaims)
                throw Rollback()
            }
        }
    }

    @Test
    fun countsDraftsCreatedBetweenLocalMidnightsOnConfiguredDay() = claimFlowTest {
        val config = DashboardConfig.from(MapApplicationConfig("app.timeZone" to "America/New_York"))
        assertEquals(ZoneId.of("Europe/Moscow"), DashboardConfig.from(MapApplicationConfig()).timeZone)
        val now = OffsetDateTime.parse("2026-03-08T20:00:00Z")
        val start = OffsetDateTime.parse("2026-03-08T05:00:00Z")
        val end = OffsetDateTime.parse("2026-03-09T04:00:00Z")
        assertFailsWith<Rollback> {
            TestDatabase.database.tx {
                fun createdToday() = DashboardQueries.metrics(this, config.timeZone, now).createdToday
                val baseline = createdToday()
                exec("insert into claims(client_id, created_at) values ($userId, '${start.minusSeconds(1)}'), ($userId, '$end')")
                assertEquals(baseline, createdToday())
                exec("insert into claims(client_id, created_at) values ($userId, '$start'), ($userId, '${end.minusSeconds(1)}')")
                assertEquals(baseline + 2, createdToday())
                throw Rollback()
            }
        }
    }

    @Test
    fun recommendationsRespectAvailabilitySpecializationAndCapacity() {
        val config = DashboardConfig(2, 1)
        val queues = DashboardRules.queues(listOf(QueueLoadDto("MANUAL_REVIEW", 2, 1, 0, null)), config)
        assertTrue(queues.single().overloadWarning)
        val operator = OperatorDto(1, "Test", OperatorAvailability.ONLINE, listOf("MANUAL_REVIEW"), 0, 5)
        fun code(staff: OperatorDto) = DashboardRules.recommendations(queues, listOf(staff)).single().code
        assertEquals("ASSIGN_AVAILABLE", code(operator))
        assertEquals("ADD_CAPACITY", code(operator.copy(availability = OperatorAvailability.OFFLINE)))
        assertEquals("ADD_CAPACITY", code(operator.copy(directions = listOf("STANDARD"))))
        assertEquals("ADD_CAPACITY", code(operator.copy(activeClaims = 5)))
        val overdue = DashboardRules.queues(listOf(QueueLoadDto("STANDARD", 1, 0, 1, null)), config)
        assertTrue(overdue.single().overloadWarning)
        assertTrue(DashboardRules.recommendations(overdue, emptyList()).any { it.code == "REVIEW_OVERDUE" })
        assertFalse(DashboardRules.queues(listOf(QueueLoadDto("STANDARD", 1, 0, 0, null)), config).single().overloadWarning)
    }

    @Test
    fun nonPositiveThresholdsAreRejected() {
        assertFailsWith<IllegalArgumentException> { DashboardConfig(0, 1) }
        assertFailsWith<IllegalArgumentException> { DashboardConfig(1, -1) }
    }
}
