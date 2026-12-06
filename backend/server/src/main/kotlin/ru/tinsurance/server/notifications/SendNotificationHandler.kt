package ru.tinsurance.server.notifications

import kotlinx.coroutines.CancellationException
import kotlinx.serialization.json.JsonPrimitive
import org.jetbrains.exposed.v1.core.and
import org.jetbrains.exposed.v1.core.isNull
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.*
import ru.tinsurance.server.claims.Actor
import ru.tinsurance.server.claims.AuditEntity
import ru.tinsurance.server.claims.AuditWriter
import ru.tinsurance.server.common.tx
import ru.tinsurance.server.db.Notifications as N
import ru.tinsurance.server.jobs.*
import java.time.Duration
import java.time.OffsetDateTime

class SendNotificationHandler(private val db: Database, private val sender: NotificationSender) : JobHandler {
    override val type = JobType.SEND_NOTIFICATION

    override suspend fun handle(job: Job): JobOutcome {
        val id = job.long("notificationId")
        val (channel, claimId) = db.tx {
            N.select(N.channel, N.claimId).where { (N.id eq id) and N.sentAt.isNull() }
                .singleOrNull()?.let { it[N.channel] to it[N.claimId] }
        } ?: return JobOutcome.Done
        if (channel !in setOf("PUSH", "SMS")) return JobOutcome.Failed("Unsupported delivery channel")
        try {
            sender.send(id, channel)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            return JobOutcome.Retry("Notification delivery failed", Duration.ofSeconds(30L * job.attempts.coerceAtLeast(1)))
        }
        db.tx {
            val now = OffsetDateTime.now()
            val delivered = N.update({ (N.id eq id) and N.sentAt.isNull() }) { it[sentAt] = now }
            if (delivered > 0 && claimId != null) {
                AuditWriter.record(claimId, AuditEntity.NOTIFICATION, id, "NOTIFICATION_SENT", Actor.SYSTEM,
                    newValue = JsonPrimitive(channel), at = now)
            }
        }
        return JobOutcome.Done
    }
}
