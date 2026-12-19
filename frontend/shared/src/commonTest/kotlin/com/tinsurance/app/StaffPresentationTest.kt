package com.tinsurance.app

import com.tinsurance.app.admin.TeamOperator
import com.tinsurance.app.admin.places
import com.tinsurance.app.admin.workload
import com.tinsurance.app.staff.waitMinutes
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue
import kotlin.time.Instant
import ru.tinsurance.api.ClaimStatus

class StaffPresentationTest {
    @Test
    fun waitTimeUsesCurrentStatusAndNeverGoesNegative() {
        val now = Instant.parse("2026-10-17T10:15:00Z")
        val item = operatorQueueItem(42).copy(statusChangedAt = "2026-10-17T11:00:00+03:00")
        assertEquals(135L, item.waitMinutes(now))
        assertEquals(0L, item.copy(statusChangedAt = "2026-10-17T10:17:00Z").waitMinutes(now))
        assertNull(item.copy(statusChangedAt = "unknown").waitMinutes(now))
        assertNull(item.copy(status = ClaimStatus.COMPLETED).waitMinutes(now))
        assertNull(item.copy(status = ClaimStatus.CANCELLED).waitMinutes(now))
    }

    @Test
    fun teamCapacityExcludesBreaksAndDoesNotShowNegativeSparePlaces() {
        val operator = TeamOperator("Тест", "На линии", "ДТП", active = 3, queued = 5, capacity = 8)
        assertEquals(5, operator.workload().free)
        assertEquals(0, operator.copy(status = "Перерыв").workload().free)
        assertFalse(operator.copy(status = "Перерыв").workload().busy)
        val overloaded = operator.copy(active = 9).workload()
        assertTrue(overloaded.busy)
        assertEquals(0, overloaded.free)
    }

    @Test
    fun availablePlacesUseRussianNumeralForms() {
        assertEquals(listOf("0 мест", "1 место", "2 места", "11 мест", "14 мест", "21 место"),
            listOf(0, 1, 2, 11, 14, 21).map { it.places() })
    }
}
