package com.tinsurance.app

import com.tinsurance.app.data.OperatorQueueFilters
import com.tinsurance.app.data.ApiException
import com.tinsurance.app.data.OperatorClaimCommand
import com.tinsurance.app.data.OperatorWorkApi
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
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import ru.tinsurance.api.ClaimStatus
import ru.tinsurance.api.DecisionAction
import ru.tinsurance.api.DecisionKind
import ru.tinsurance.api.DecisionSource
import ru.tinsurance.api.OperatorAvailability
import ru.tinsurance.api.Page
import ru.tinsurance.api.Role
import ru.tinsurance.api.UserDto
import ru.tinsurance.api.operator.ClaimCard
import ru.tinsurance.api.operator.DecisionDto
import ru.tinsurance.api.operator.DirectionDto
import ru.tinsurance.api.operator.QueueItem
import ru.tinsurance.api.operator.ReviewResultRequest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertNull
import kotlin.test.assertTrue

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

    @Test
    fun takingAnItemUsesTheReturnedCardAndRefreshesTheQueue() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val api = QueueApi()
            val model = OperatorViewModel(api) {}
            advanceUntilIdle()
            api.command = { id, _ -> operatorClaimCard(id).copy(status = ClaimStatus.ASSIGNED) }

            model.perform(42, OperatorClaimCommand.Take)
            model.perform(42, OperatorClaimCommand.Take)
            advanceUntilIdle()

            assertEquals(listOf<OperatorClaimCommand>(OperatorClaimCommand.Take), api.commands)
            assertEquals(ClaimStatus.ASSIGNED, model.currentCard().status)
            assertEquals(2, api.queueRequests)
        } finally {
            Dispatchers.resetMain()
        }
    }

    @Test
    fun changingAvailabilityUsesServerStatusAndRefreshesTheQueue() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val response = CompletableDeferred<UserDto>()
            val api = QueueApi().apply { availabilityUpdate = { response.await() } }
            val model = OperatorViewModel(api, initialAvailability = OperatorAvailability.OFFLINE) {}
            advanceUntilIdle()

            model.setAvailability(OperatorAvailability.OFFLINE)
            model.setAvailability(OperatorAvailability.ONLINE)
            model.setAvailability(OperatorAvailability.ONLINE)
            runCurrent()

            assertEquals(OperatorAvailability.OFFLINE, model.state.value.availability)
            assertTrue(model.state.value.savingAvailability)
            assertEquals(1, api.queueRequests)

            model.setAvailability(OperatorAvailability.BREAK)
            response.complete(UserDto(9, Role.OPERATOR, "Мария Иванова", null, null, OperatorAvailability.BREAK))
            advanceUntilIdle()

            assertEquals(listOf(OperatorAvailability.ONLINE), api.availabilityRequests)
            assertEquals(OperatorAvailability.BREAK, model.state.value.availability)
            assertFalse(model.state.value.savingAvailability)
            assertEquals(2, api.queueRequests)
        } finally {
            Dispatchers.resetMain()
        }
    }

    @Test
    fun goingOnlineRefreshesTheOpenQueuedClaimAfterAutoAssignment() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val card = operatorClaimCard(42)
            val api = QueueApi().apply {
                cardLoaded.complete(Unit)
                savedCard = card.copy(status = ClaimStatus.QUEUED)
                availabilityUpdate = {
                    savedCard = card.copy(status = ClaimStatus.ASSIGNED)
                    UserDto(9, Role.OPERATOR, "Мария Иванова", null, null, OperatorAvailability.ONLINE)
                }
            }
            val model = OperatorViewModel(api, initialAvailability = OperatorAvailability.OFFLINE) {}
            model.openClaim(operatorQueueItem(42))
            advanceUntilIdle()
            assertEquals(ClaimStatus.QUEUED, model.currentCard().status)

            model.setAvailability(OperatorAvailability.ONLINE)
            advanceUntilIdle()

            assertEquals(ClaimStatus.ASSIGNED, model.currentCard().status)
        } finally {
            Dispatchers.resetMain()
        }
    }

    @Test
    fun failedAvailabilityChangeKeepsCurrentStatusAndShowsError() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val message = "Не удалось изменить смену"
            val api = QueueApi().apply { availabilityUpdate = { throw ApiException(409, message) } }
            val model = OperatorViewModel(api, initialAvailability = OperatorAvailability.ONLINE) {}
            advanceUntilIdle()

            model.setAvailability(OperatorAvailability.BREAK)
            advanceUntilIdle()

            assertEquals(OperatorAvailability.ONLINE, model.state.value.availability)
            assertEquals(message, model.state.value.availabilityError)
            assertFalse(model.state.value.savingAvailability)
            assertEquals(1, api.queueRequests)
        } finally {
            Dispatchers.resetMain()
        }
    }

    @Test
    fun retryingCompletionDoesNotResaveAnAlreadyStoredResult() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val result = ReviewResultRequest("Материалы проверены", "Обработка завершена")
            val api = QueueApi()
            api.cardLoaded.complete(Unit)
            val model = OperatorViewModel(api) {}
            model.openClaim(operatorQueueItem(42))
            advanceUntilIdle()
            var completeCalls = 0
            api.command = { id, command ->
                when (command) {
                    is OperatorClaimCommand.SaveReviewResult -> {
                        api.savedCard = operatorClaimCard(id).let { card ->
                            card.copy(decisions = listOf(DecisionDto(
                                77, DecisionKind.REVIEW_RESULT, DecisionSource.OPERATOR, DecisionAction.SET,
                                buildJsonObject { put("summary", result.summary); put("clientComment", result.clientComment) },
                                null, null, null, null, true, "Мария", card.statusChangedAt,
                            )))
                        }
                        checkNotNull(api.savedCard)
                    }
                    is OperatorClaimCommand.Complete -> {
                        if (++completeCalls == 1) throw ApiException(409, "Запрос материалов ещё открыт")
                        checkNotNull(api.savedCard).copy(status = ClaimStatus.COMPLETED)
                    }
                    else -> error("Unexpected command $command")
                }
            }

            model.complete(42, result)
            advanceUntilIdle()
            assertIs<OperatorLoad.Failed>(model.state.value.action)
            assertEquals(DecisionKind.REVIEW_RESULT, model.currentCard().decisions.single().kind)

            model.complete(42, result)
            advanceUntilIdle()
            assertEquals(ClaimStatus.COMPLETED, model.currentCard().status)
            assertEquals(
                listOf(OperatorClaimCommand.SaveReviewResult(result), OperatorClaimCommand.Complete(77), OperatorClaimCommand.Complete(77)),
                api.commands,
            )
        } finally {
            Dispatchers.resetMain()
        }
    }

    @Test
    fun takingAnItemUpdatesTheSameCardOpenedDuringTheRequest() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val api = QueueApi()
            val finishTake = CompletableDeferred<Unit>()
            api.cardLoaded.complete(Unit)
            api.command = { id, _ ->
                finishTake.await()
                operatorClaimCard(id).copy(status = ClaimStatus.ASSIGNED)
            }
            val model = OperatorViewModel(api) {}
            model.perform(42, OperatorClaimCommand.Take)
            runCurrent()
            model.openClaim(operatorQueueItem(42))
            runCurrent()
            finishTake.complete(Unit)
            advanceUntilIdle()

            assertEquals(ClaimStatus.ASSIGNED, model.currentCard().status)
        } finally {
            Dispatchers.resetMain()
        }
    }

    @Test
    fun lateActionResponseCannotReplaceAnotherOpenCard() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val api = QueueApi()
            val release = CompletableDeferred<Unit>()
            api.cardLoaded.complete(Unit)
            api.command = { id, _ ->
                release.await()
                operatorClaimCard(id).copy(status = ClaimStatus.ASSIGNED)
            }
            val model = OperatorViewModel(api) {}
            model.perform(42, OperatorClaimCommand.Take)
            runCurrent()

            model.openClaim(operatorQueueItem(45))
            runCurrent()
            release.complete(Unit)
            advanceUntilIdle()

            assertEquals(45L, model.currentCard().id)
        } finally {
            Dispatchers.resetMain()
        }
    }

    private fun OperatorViewModel.currentCard() = assertIs<OperatorLoad.Ready<ClaimCard>>(state.value.card?.result).value

    private class QueueApi : OperatorWorkApi {
        val cardLoaded = CompletableDeferred<Unit>()
        val attachmentRequests = mutableListOf<Long>()
        val commands = mutableListOf<OperatorClaimCommand>()
        val availabilityRequests = mutableListOf<OperatorAvailability>()
        var queueRequests = 0
        var savedCard: ClaimCard? = null
        var command: suspend (Long, OperatorClaimCommand) -> ClaimCard = { _, _ -> error("Unexpected command") }

        var availabilityUpdate: suspend (OperatorAvailability) -> UserDto = { error("Unexpected availability update") }

        override suspend fun setAvailability(availability: OperatorAvailability): UserDto {
            availabilityRequests += availability
            return availabilityUpdate(availability)
        }

        override suspend fun queue(filters: OperatorQueueFilters, limit: Int, offset: Long): Page<QueueItem> {
            queueRequests++
            return if (filters.assignment == QueueAssignment.MINE) {
                Page(listOf(operatorQueueItem(42)), 1, limit, offset)
            } else {
                Page(listOf(operatorQueueItem(offset + 1)), 12, limit, offset)
            }
        }

        override suspend fun directions() = emptyList<DirectionDto>()

        override suspend fun audit(claimId: Long, limit: Int, offset: Long) = error("Журнал не ожидается")

        override suspend fun claim(id: Long) = cardLoaded.await().let { savedCard ?: operatorClaimCard(id) }

        override suspend fun execute(claimId: Long, command: OperatorClaimCommand): ClaimCard {
            commands += command
            return this.command(claimId, command)
        }

        override suspend fun attachment(claimId: Long, fileId: Long): ByteArray {
            attachmentRequests += fileId
            return byteArrayOf(fileId.toByte())
        }
    }
}
