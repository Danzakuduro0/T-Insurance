package ru.tinsurance.server.dashboard

import org.jetbrains.exposed.v1.core.statements.StatementType
import org.jetbrains.exposed.v1.jdbc.JdbcTransaction
import org.jetbrains.exposed.v1.jdbc.selectAll
import ru.tinsurance.api.operator.ProcessingMetricsDto
import ru.tinsurance.api.operator.QueueLoadDto
import ru.tinsurance.server.db.Claims
import java.time.OffsetDateTime
import java.time.ZoneId
import ru.tinsurance.server.db.QueueLoadView as Q

object DashboardQueries {
    fun queues(): List<QueueLoadDto> = Q.selectAll().orderBy(Q.directionCode).map {
        QueueLoadDto(it[Q.directionCode], it[Q.queued], it[Q.queuedUrgent], it[Q.overdue], it[Q.oldestQueuedAt]?.toString())
    }

    fun metrics(tx: JdbcTransaction, timeZone: ZoneId, now: OffsetDateTime): ProcessingMetricsDto {
        val today = now.atZoneSameInstant(timeZone).toLocalDate()
        val start = today.atStartOfDay(timeZone).toOffsetDateTime()
        val end = today.plusDays(1).atStartOfDay(timeZone).toOffsetDateTime()
        return tx.exec(
            """
            with history as (
                select h.claim_id,
                       min(h.created_at) filter
                           (where h.to_status = 'ASSIGNED' and h.created_at >= c.submitted_at) as first_assigned,
                       min(h.created_at) filter
                           (where h.to_status = 'IN_REVIEW' and h.created_at >= c.submitted_at) as first_review,
                       count(*) filter (where h.to_status = 'NEEDS_INFO') as needs_info_transitions
                from claim_status_history h join claims c on c.id = h.claim_id
                where h.to_status in ('ASSIGNED', 'IN_REVIEW', 'NEEDS_INFO')
                group by h.claim_id
            )
            select count(c.submitted_at) as submitted,
                   count(h.first_assigned) as assigned_samples,
                   avg(extract(epoch from h.first_assigned - c.submitted_at))::double precision as assignment_seconds,
                   count(*) filter (where c.status = 'COMPLETED' and c.closed_at >= c.submitted_at) as completed_samples,
                   avg(extract(epoch from c.closed_at - c.submitted_at)) filter
                       (where c.status = 'COMPLETED' and c.closed_at >= c.submitted_at)::double precision as completion_seconds,
                   count(*) filter (where c.submitted_at is not null and h.needs_info_transitions > 0) as needs_info,
                   count(*) filter (where c.created_at >= ? and c.created_at < ?) as created_today,
                   count(*) filter (where c.status = 'IN_REVIEW') as in_review,
                   count(*) filter (
                       where c.status <> 'DRAFT' and not s.is_final
                         and c.status_changed_at + make_interval(hours => s.sla_hours) < now()
                   ) as overdue,
                   count(h.first_review) as first_review_samples,
                   avg(extract(epoch from h.first_review - c.submitted_at))::double precision as review_seconds,
                   coalesce(sum(h.needs_info_transitions), 0)::bigint as needs_info_transitions
            from claims c
            join claim_statuses s on s.code = c.status
            left join history h on h.claim_id = c.id
            """.trimIndent(),
            args = listOf(Claims.createdAt.columnType to start, Claims.createdAt.columnType to end),
            explicitStatementType = StatementType.SELECT,
        ) { rs ->
            check(rs.next())
            val submitted = rs.getLong("submitted")
            val needsInfo = rs.getLong("needs_info")
            ProcessingMetricsDto(
                submittedClaims = submitted,
                assignedSamples = rs.getLong("assigned_samples"),
                averageFirstAssignmentSeconds = rs.getObject("assignment_seconds")?.let { (it as Number).toDouble() },
                completedSamples = rs.getLong("completed_samples"),
                averageCompletionSeconds = rs.getObject("completion_seconds")?.let { (it as Number).toDouble() },
                needsInfoClaims = needsInfo,
                needsInfoShare = if (submitted == 0L) null else needsInfo.toDouble() / submitted,
                createdToday = rs.getLong("created_today"),
                inReviewClaims = rs.getLong("in_review"),
                overdueClaims = rs.getLong("overdue"),
                firstReviewSamples = rs.getLong("first_review_samples"),
                averageFirstReviewSeconds = rs.getObject("review_seconds")?.let { (it as Number).toDouble() },
                needsInfoTransitions = rs.getLong("needs_info_transitions"),
            )
        }!!
    }
}
