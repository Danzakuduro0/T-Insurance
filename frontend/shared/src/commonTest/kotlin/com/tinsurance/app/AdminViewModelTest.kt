package com.tinsurance.app

import com.tinsurance.app.admin.AdminViewModel
import com.tinsurance.app.data.AdminApi
import com.tinsurance.app.data.ApiException
import com.tinsurance.app.data.OperatorClaimCommand
import com.tinsurance.app.data.OperatorQueueFilters
import com.tinsurance.app.data.QueueAssignment
import com.tinsurance.app.operator.OperatorLoad
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import ru.tinsurance.api.ClaimStatus
import ru.tinsurance.api.OperatorAvailability
import ru.tinsurance.api.Page
import ru.tinsurance.api.operator.ClaimCard
import ru.tinsurance.api.operator.AssignClaimRequest
import ru.tinsurance.api.operator.DashboardDto
import ru.tinsurance.api.operator.DirectionDto
import ru.tinsurance.api.operator.OperatorDto
import ru.tinsurance.api.operator.ProcessingMetricsDto
import ru.tinsurance.api.operator.QueueItem
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class AdminViewModelTest {
    @Test
    fun loadsDashboardAndResetsServerPageWhenSearching() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val api = TestAdminApi()
            val model = AdminViewModel(api) {}
            advanceUntilIdle()
            assertEquals(12L, assertIs<OperatorLoad.Ready<DashboardDto>>(model.state.value.dashboard).value.metrics.submittedClaims)

            model.nextPage()
            advanceUntilIdle()
            assertEquals(8L, api.lastOffset)

            model.filter(model.state.value.filters.copy(search = "TS-3", status = ClaimStatus.QUEUED))
            advanceUntilIdle()
            assertEquals(0L, api.lastOffset)
            assertEquals("TS-3", api.lastFilters.search)
            assertEquals(ClaimStatus.QUEUED, api.lastFilters.status)
        } finally {
            Dispatchers.resetMain()
        }
    }

    @Test
    fun teamLoadsUnassignedQueueIndependentlyOfMainFiltersAndPage() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val api = TestAdminApi()
            val model = AdminViewModel(api) {}
            model.filter(OperatorQueueFilters(status = ClaimStatus.NEEDS_INFO))
            model.refreshCandidates()
            advanceUntilIdle()

            val generalQueue = assertIs<OperatorLoad.Ready<Page<QueueItem>>>(model.state.value.queue).value
            val candidates = assertIs<OperatorLoad.Ready<Page<QueueItem>>>(model.state.value.candidatePage).value
            assertEquals(ClaimStatus.NEEDS_INFO, generalQueue.items.first().status)
            assertEquals(9L, candidates.total)
            assertEquals(30L, candidates.items.first().id)
            assertTrue(candidates.items.all { it.status == ClaimStatus.QUEUED && it.assignedOperatorId == null })
            assertEquals(ClaimStatus.QUEUED, api.candidateFilters?.status)
            assertEquals(QueueAssignment.UNASSIGNED, api.candidateFilters?.assignment)

            model.loadCandidates(candidates.offset + candidates.limit)
            advanceUntilIdle()

            val secondPage = assertIs<OperatorLoad.Ready<Page<QueueItem>>>(model.state.value.candidatePage).value
            assertEquals(8L, secondPage.offset)
            assertEquals(38L, secondPage.items.single().id)
            assertEquals(generalQueue, assertIs<OperatorLoad.Ready<Page<QueueItem>>>(model.state.value.queue).value)
            assertEquals(ClaimStatus.NEEDS_INFO, model.state.value.filters.status)
        } finally {
            Dispatchers.resetMain()
        }
    }

    @Test
    fun refreshingDashboardRetriesADirectionLookupThatFailed() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val api = TestAdminApi().apply { failDirectionsOnce = true }
            val model = AdminViewModel(api) {}
            advanceUntilIdle()
            assertTrue(model.state.value.directionNames.isEmpty())

            model.refreshDashboard()
            advanceUntilIdle()
            assertEquals(mapOf("STANDARD" to "Обычная обработка"), model.state.value.directionNames)

            model.refreshDashboard()
            advanceUntilIdle()
            assertEquals(2, api.directionRequests)
        } finally {
            Dispatchers.resetMain()
        }
    }

    @Test
    fun assignmentRefreshesDashboardAndRetainsOnlyUnsentOrFailedSelections() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val api = TestAdminApi()
            val model = AdminViewModel(api) {}
            model.refreshOperators()
            model.refreshCandidates()
            advanceUntilIdle()
            model.select(operatorQueueItem(1))
            model.select(operatorQueueItem(2))
            model.select(operatorQueueItem(3))
            api.failOn = 2L

            model.assign(10, "  выравнивание нагрузки  ")
            model.assign(10, "повторное нажатие")
            advanceUntilIdle()

            val request = AssignClaimRequest(10, "выравнивание нагрузки")
            assertEquals(listOf(1L to request, 2L to request), api.assignments)
            assertEquals(listOf(2L, 3L), model.state.value.selected.map { it.id })
            assertEquals(1, model.state.value.assignedCount)
            assertNotNull(model.state.value.assignmentError)
            assertFalse(model.state.value.assigning)
            assertEquals(2, api.dashboardRequests)
            assertEquals(2, api.operatorRequests)
            assertEquals(2, api.queueRequests)
            assertEquals(2, api.candidateRequests)

            api.failOn = null
            model.assign(10, "продолжение назначения")
            advanceUntilIdle()
            assertEquals(listOf(1L, 2L, 2L, 3L), api.assignments.map { it.first })
            assertTrue(model.state.value.selected.isEmpty())
        } finally {
            Dispatchers.resetMain()
        }
    }

    @Test
    fun expiredAdminSessionReturnsToStaffLogin() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val api = TestAdminApi().apply { expired = true }
            var loginMessage: String? = null
            val model = AdminViewModel(api) { loginMessage = it }
            advanceUntilIdle()
            assertEquals("Сессия истекла", loginMessage)
            assertIs<OperatorLoad.Failed>(model.state.value.dashboard)
        } finally {
            Dispatchers.resetMain()
        }
    }
}

private class TestAdminApi : AdminApi {
    var lastOffset = 0L
    var lastFilters = OperatorQueueFilters()
    var dashboardRequests = 0
    var operatorRequests = 0
    var queueRequests = 0
    var candidateRequests = 0
    var candidateFilters: OperatorQueueFilters? = null
    var directionRequests = 0
    var failDirectionsOnce = false
    var failOn: Long? = null
    var expired = false
    val assignments = mutableListOf<Pair<Long, AssignClaimRequest>>()

    override suspend fun dashboard(): DashboardDto {
        if (expired) throw ApiException(401, "Сессия истекла")
        dashboardRequests++
        return DashboardDto(
            "", emptyList(), emptyList(), ProcessingMetricsDto(12, 0, null, 0, null, 0, 0.0),
            false, emptyList(), 40, 4,
        )
    }

    override suspend fun operators(): List<OperatorDto> {
        operatorRequests++
        return listOf(OperatorDto(10, "Мария", OperatorAvailability.ONLINE, listOf("STANDARD"), 0, 3))
    }

    override suspend fun queue(filters: OperatorQueueFilters, limit: Int, offset: Long): Page<QueueItem> {
        if (filters.assignment == QueueAssignment.UNASSIGNED) {
            candidateRequests++
            candidateFilters = filters
            val items = (30L..38L).drop(offset.toInt()).take(limit).map { id ->
                operatorQueueItem(id).copy(status = ClaimStatus.QUEUED, assignedOperatorId = null, assignedOperatorName = null)
            }
            return Page(items, 9L, limit, offset)
        }
        queueRequests++
        lastFilters = filters
        lastOffset = offset
        val items = (1L..8).map { id ->
            val item = operatorQueueItem(id + offset)
            if (filters.status == null) item else item.copy(status = filters.status)
        }
        return Page(items, 12L, limit, offset)
    }

    override suspend fun directions(): List<DirectionDto> {
        directionRequests++
        if (failDirectionsOnce && directionRequests == 1) throw ApiException(503, "Справочник недоступен")
        return listOf(DirectionDto("STANDARD", "Обычная обработка", null))
    }

    override suspend fun assign(claimId: Long, request: AssignClaimRequest): ClaimCard {
        assignments += claimId to request
        if (claimId == failOn) throw ApiException(409, "Состояние обращения изменилось")
        return operatorClaimCard(claimId)
    }

    override suspend fun execute(claimId: Long, command: OperatorClaimCommand): ClaimCard = error("Действие не ожидается")
    override suspend fun audit(claimId: Long, limit: Int, offset: Long) = error("Журнал не ожидается")
    override suspend fun claim(id: Long) = error("Не запрашивается")
    override suspend fun attachment(claimId: Long, fileId: Long) = error("Не запрашивается")
}
