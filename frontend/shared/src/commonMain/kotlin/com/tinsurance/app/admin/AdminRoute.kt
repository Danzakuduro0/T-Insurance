package com.tinsurance.app.admin

internal sealed interface AdminRoute {
    val screen: AdminScreen
    val fragment: String

    data object Overview : AdminRoute {
        override val screen = AdminScreen.Overview
        override val fragment = "staff"
    }

    data object Queue : AdminRoute {
        override val screen = AdminScreen.Queue
        override val fragment = "staff/queue"
    }

    data object Team : AdminRoute {
        override val screen = AdminScreen.Team
        override val fragment = "staff/team"
    }

    data class Claim(val id: Long) : AdminRoute {
        override val screen = AdminScreen.Queue
        override val fragment = "staff/queue/$id"
    }

    companion object {
        fun fromFragment(fragment: String): AdminRoute? {
            val parts = fragment.split('/')
            if (!parts.first().equals("staff", ignoreCase = true)) return null
            return when (parts.getOrNull(1)?.lowercase()) {
                "queue" -> parts.getOrNull(2)?.toLongOrNull()?.takeIf { it > 0 }?.let(::Claim) ?: Queue
                "team" -> Team
                else -> Overview
            }
        }
    }
}
