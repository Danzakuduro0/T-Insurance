package ru.tinsurance.server.operator

import org.jetbrains.exposed.v1.core.SortOrder
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.selectAll
import ru.tinsurance.api.Page
import ru.tinsurance.api.operator.ClaimAuditEvent
import ru.tinsurance.server.claims.ClaimRepository
import ru.tinsurance.server.common.NotFoundException
import ru.tinsurance.server.common.iso
import ru.tinsurance.server.db.AuditLog
import ru.tinsurance.server.users.UserRepository

internal object ClaimAuditQueries {
    fun page(claimId: Long, limit: Int, offset: Long): Page<ClaimAuditEvent> {
        if (!ClaimRepository.isVisibleToOperator(claimId)) throw NotFoundException("Обращение не найдено")
        val total = AuditLog.selectAll().where { AuditLog.claimId eq claimId }.count()
        val rows = AuditLog.selectAll().where { AuditLog.claimId eq claimId }
            .orderBy(AuditLog.createdAt to SortOrder.DESC, AuditLog.id to SortOrder.DESC)
            .limit(limit).offset(offset).toList()
        val names = UserRepository.namesByIds(rows.mapNotNull { it[AuditLog.actorId] })
        return Page(rows.map { row ->
            ClaimAuditEvent(
                row[AuditLog.id], row[AuditLog.entityType], row[AuditLog.entityId], row[AuditLog.action],
                row[AuditLog.actorType], row[AuditLog.actorId], row[AuditLog.actorId]?.let(names::get),
                row[AuditLog.oldValue], row[AuditLog.newValue], row[AuditLog.comment], row[AuditLog.createdAt].iso(),
            )
        }, total, limit, offset)
    }
}
