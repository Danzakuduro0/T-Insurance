package ru.tinsurance.server.dashboard

import io.ktor.server.config.ApplicationConfig
import ru.tinsurance.server.common.int
import ru.tinsurance.server.common.stringOrNull
import java.time.ZoneId

data class DashboardConfig(
    val queuedThreshold: Int,
    val overdueThreshold: Int,
    val timeZone: ZoneId = DEFAULT_TIME_ZONE,
) {
    init {
        require(queuedThreshold > 0 && overdueThreshold > 0) { "Dashboard thresholds must be positive" }
    }

    companion object {
        private val DEFAULT_TIME_ZONE = ZoneId.of("Europe/Moscow")

        fun from(config: ApplicationConfig) = DashboardConfig(
            queuedThreshold = config.int("dashboard.queuedThreshold", 20),
            overdueThreshold = config.int("dashboard.overdueThreshold", 5),
            timeZone = config.stringOrNull("app.timeZone")?.trim()?.let(ZoneId::of) ?: DEFAULT_TIME_ZONE,
        )
    }
}
