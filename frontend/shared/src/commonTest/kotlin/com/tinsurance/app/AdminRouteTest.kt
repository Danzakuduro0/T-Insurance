package com.tinsurance.app

import com.tinsurance.app.admin.AdminRoute
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class AdminRouteTest {
    @Test
    fun eachStaffDestinationKeepsItsOwnBrowserAddress() {
        val routes = mapOf(
            "staff" to AdminRoute.Overview,
            "staff/queue" to AdminRoute.Queue,
            "staff/team" to AdminRoute.Team,
            "staff/queue/402" to AdminRoute.Claim(402),
        )
        routes.forEach { (fragment, route) ->
            assertEquals(route, AdminRoute.fromFragment(fragment))
            assertEquals(fragment, route.fragment)
        }
    }

    @Test
    fun invalidClaimIdsUseTheQueueAndDemoRoutesStaySeparate() {
        assertEquals(AdminRoute.Queue, AdminRoute.fromFragment("staff/queue/-1"))
        assertEquals(AdminRoute.Queue, AdminRoute.fromFragment("staff/queue/abc"))
        assertNull(AdminRoute.fromFragment("AdminQueue"))
        assertNull(AdminRoute.fromFragment("OperatorCase"))
    }
}
