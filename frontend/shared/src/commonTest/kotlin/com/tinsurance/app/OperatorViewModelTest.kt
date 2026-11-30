package com.tinsurance.app

import com.tinsurance.app.data.OperatorQueueFilters
import com.tinsurance.app.data.OperatorReadApi
import com.tinsurance.app.data.QueueAssignment
import com.tinsurance.app.operator.OperatorLoad
import com.tinsurance.app.operator.OperatorViewModel
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import ru.tinsurance.api.Page
import ru.tinsurance.api.operator.DirectionDto
import ru.tinsurance.api.operator.QueueItem
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNull

@OptIn(ExperimentalCoroutinesApi::class)
class OperatorViewModelTest {
    @Test
    fun changingTheFilterStartsAtTheFirstServerPage() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val model = OperatorViewModel(QueueApi()) {}
            advanceUntilIdle()
            model.nextPage()
            advanceUntilIdle()
            assertEquals(5L, assertIs<OperatorLoad.Ready<Page<QueueItem>>>(model.state.value.page).value.offset)

            model.filter(model.state.value.filters.copy(assignment = QueueAssignment.MINE))
            advanceUntilIdle()

            val page = assertIs<OperatorLoad.Ready<Page<QueueItem>>>(model.state.value.page).value
            assertEquals(0L, page.offset)
            assertEquals(1L, page.total)
            assertEquals(9L, page.items.single().assignedOperatorId)
        } finally {
            Dispatchers.resetMain()
        }
    }

    @Test
    fun leavingTheCardDiscardsItsLateResponse() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val api = QueueApi()
            val model = OperatorViewModel(api) {}
            advanceUntilIdle()
            model.openClaim(operatorQueueItem(42))
            runCurrent()

            assertIs<OperatorLoad.Loading>(model.state.value.card?.result)
            model.closeCard()
            api.cardLoaded.complete(Unit)
            advanceUntilIdle()

            assertNull(model.state.value.card)
            assertEquals(0L, assertIs<OperatorLoad.Ready<Page<QueueItem>>>(model.state.value.page).value.offset)
        } finally {
            Dispatchers.resetMain()
        }
    }

    @Test
    fun photoPreviewsAreReusedOnlyWithinAnOpenCard() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val api = QueueApi()
            val model = OperatorViewModel(api) {}
            val item = operatorQueueItem(42)
            api.cardLoaded.complete(Unit)
            model.openClaim(item)
            advanceUntilIdle()

            model.photoPreview(item.id, 7)
            model.photoPreview(item.id, 8)
            model.photoPreview(item.id, 7)
            assertEquals(listOf(7L, 8L), api.attachmentRequests)

            model.closeCard()
            model.openClaim(item)
            advanceUntilIdle()
            model.photoPreview(item.id, 7)
            assertEquals(listOf(7L, 8L, 7L), api.attachmentRequests)
        } finally {
            Dispatchers.resetMain()
        }
    }

    private class QueueApi : OperatorReadApi {
        val cardLoaded = CompletableDeferred<Unit>()
        val attachmentRequests = mutableListOf<Long>()

        override suspend fun queue(filters: OperatorQueueFilters, limit: Int, offset: Long): Page<QueueItem> =
            if (filters.assignment == QueueAssignment.MINE) {
                Page(listOf(operatorQueueItem(42)), 1, limit, offset)
            } else {
                Page(listOf(operatorQueueItem(offset + 1)), 12, limit, offset)
            }

        override suspend fun directions() = emptyList<DirectionDto>()

        override suspend fun claim(id: Long) = cardLoaded.await().let { operatorClaimCard(id) }

        override suspend fun attachment(claimId: Long, fileId: Long): ByteArray {
            attachmentRequests += fileId
            return byteArrayOf(fileId.toByte())
        }
    }
}
