package com.tinsurance.app.auth

import kotlin.test.Test
import kotlin.test.assertNotNull
import kotlin.test.assertNull

class WebLoginTest {
    @Test
    fun acceptsPhoneFormatsSupportedByClient() {
        for (value in listOf("9000000001", "8 900 000 00 01", "+7 (900) 000-00-01", "79000000001")) {
            assertNull(loginFieldError(staff = false, value), value)
        }
    }

    @Test
    fun rejectsIncompleteOrMalformedPhones() {
        val invalid = listOf(
            "", " +7 ", "+7900", "+7 (900) 000-00-0", "790000000011", "9000000001x",
            "++79000000001", "79+000000001", "user@example.test",
        )
        for (value in invalid) {
            assertNotNull(loginFieldError(staff = false, value), value)
        }
    }

    @Test
    fun checksStaffEmailIndependentlyOfPhone() {
        assertNull(loginFieldError(staff = true, " operator+test@company.test "))
        for (value in listOf(" ", "user@@example.test", "user@", "a b@example.test", "79000000001")) {
            assertNotNull(loginFieldError(staff = true, value), value)
        }
    }
}
