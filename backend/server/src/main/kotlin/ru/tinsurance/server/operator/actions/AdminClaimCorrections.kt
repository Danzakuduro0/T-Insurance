package ru.tinsurance.server.operator.actions

import org.jetbrains.exposed.v1.core.ResultRow
import ru.tinsurance.api.ActorType
import ru.tinsurance.api.ClaimStatus
import ru.tinsurance.api.InfoRequestStatus
import ru.tinsurance.api.operator.ReopenClaimRequest
import ru.tinsurance.server.assignment.ClaimAssigner
import ru.tinsurance.server.assignment.OperatorRepository
import ru.tinsurance.server.claims.Actor
import ru.tinsurance.server.claims.ClaimRepository
import ru.tinsurance.server.claims.ClaimStatusService
import ru.tinsurance.server.claims.InfoRequestRepository
import ru.tinsurance.server.common.ConflictException
import ru.tinsurance.server.common.ForbiddenException
import ru.tinsurance.server.common.NotFoundException
import ru.tinsurance.server.common.ValidationException
import ru.tinsurance.server.db.Claims
import java.time.OffsetDateTime

internal class AdminClaimCorrections(private val operators: OperatorRepository) {
    fun reopen(actor: Actor, claimId: Long, request: ReopenClaimRequest) {
        val claim = lock(actor, claimId)
        if (claim[Claims.status] != ClaimStatus.COMPLETED) {
            throw ConflictException("Повторно открыть можно только завершённое обращение")
        }
        val reason = MaterialsRequestValidator.text(request.reason, "reason")
        val previous = claim[Claims.assignedOperatorId]
        val operatorId = request.operatorId ?: previous
        if (operatorId == null || operators.lockActive(operatorId) == null) {
            if (request.operatorId != null) throw ValidationException("Выберите активного оператора")
            throw ConflictException("Назначьте активного оператора для повторного рассмотрения")
        }

        val now = OffsetDateTime.now()
        if (operatorId != previous) ClaimAssigner.reassign(claimId, previous, operatorId, actor, reason, now)
        ClaimStatusService.transition(
            claimId, ClaimStatus.COMPLETED, ClaimStatus.IN_REVIEW, actor, reason,
            clientTitle = "Обращение открыто повторно", at = now,
        )
    }

    fun returnToQueue(actor: Actor, claimId: Long, rawReason: String) {
        val claim = lock(actor, claimId)
        val status = claim[Claims.status]
        if (status != ClaimStatus.NEEDS_INFO && status != ClaimStatus.CANCELLED) {
            throw ConflictException("Исправление доступно для закрытого обращения или обращения, ожидающего материалы")
        }
        val reason = MaterialsRequestValidator.text(rawReason, "reason")
        val now = OffsetDateTime.now()
        InfoRequestRepository.closeOpen(claimId, InfoRequestStatus.CANCELLED, now)
        ClaimAssigner.release(claimId, status, claim[Claims.assignedOperatorId], actor, reason, now)
    }

    private fun lock(actor: Actor, claimId: Long): ResultRow {
        if (actor.type != ActorType.ADMIN) throw ForbiddenException("Действие доступно администратору")
        return ClaimRepository.findForUpdate(claimId)?.takeIf { it[Claims.status] != ClaimStatus.DRAFT }
            ?: throw NotFoundException("Обращение не найдено")
    }
}
