package ru.tinsurance.server.claims

import org.jetbrains.exposed.v1.core.and
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.core.inList
import org.jetbrains.exposed.v1.core.inSubQuery
import org.jetbrains.exposed.v1.core.lessEq
import org.jetbrains.exposed.v1.core.vendors.ForUpdateOption
import org.jetbrains.exposed.v1.jdbc.andWhere
import org.jetbrains.exposed.v1.jdbc.select
import ru.tinsurance.api.ClaimStatus
import ru.tinsurance.api.InfoRequestStatus
import ru.tinsurance.server.db.Claims
import ru.tinsurance.server.db.InfoRequests
import java.time.OffsetDateTime

internal object InfoRequestExpiry {
    private const val BatchSize = 50

    fun expireOverdue(at: OffsetDateTime) {
        val ids = Claims.select(Claims.id)
            .where { (Claims.status eq ClaimStatus.NEEDS_INFO) and (Claims.id inSubQuery overdue(at)) }
            .orderBy(Claims.id).limit(BatchSize)
            .forUpdate(ForUpdateOption.PostgreSQL.ForUpdate(ForUpdateOption.PostgreSQL.MODE.SKIP_LOCKED))
            .map { it[Claims.id] }
        if (ids.isEmpty()) return
        val stillOverdue = overdue(at).andWhere { InfoRequests.claimId inList ids }
        for (row in stillOverdue.toList()) {
            val claimId = row[InfoRequests.claimId]
            InfoRequestRepository.closeOpen(claimId, InfoRequestStatus.CANCELLED, at)
            ClaimStatusService.transition(
                claimId, ClaimStatus.NEEDS_INFO, ClaimStatus.CANCELLED, Actor.SYSTEM,
                reason = "Истёк срок предоставления дополнительных материалов",
                clientComment = "Срок для отправки материалов истёк. Обращение закрыто.", at = at,
            )
        }
    }

    private fun overdue(at: OffsetDateTime) = InfoRequests.select(InfoRequests.claimId)
        .where { (InfoRequests.status eq InfoRequestStatus.OPEN) and (InfoRequests.dueAt lessEq at) }
}
