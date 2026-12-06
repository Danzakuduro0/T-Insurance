package ru.tinsurance.server.operator

import org.jetbrains.exposed.v1.jdbc.Database
import ru.tinsurance.api.Page
import ru.tinsurance.api.operator.ClaimAuditEvent
import ru.tinsurance.api.operator.ClaimCard
import ru.tinsurance.api.operator.DirectionDto
import ru.tinsurance.api.operator.PhotoQualityReviewRequest
import ru.tinsurance.api.operator.QueueItem
import ru.tinsurance.server.claims.Actor
import ru.tinsurance.server.claims.DirectionRepository
import ru.tinsurance.server.common.tx
import java.time.ZoneId

class OperatorClaimService(private val db: Database, private val defaultZone: ZoneId) {

    suspend fun queue(operatorId: Long, filter: QueueFilter): Page<QueueItem> =
        db.tx { QueueRepository.page(operatorId, filter, defaultZone) }

    suspend fun card(claimId: Long): ClaimCard = db.tx { ClaimCardQueries.card(claimId) }

    suspend fun audit(claimId: Long, limit: Int, offset: Long): Page<ClaimAuditEvent> =
        db.tx { ClaimAuditQueries.page(claimId, limit, offset) }

    suspend fun reviewPhoto(claimId: Long, fileId: Long, actor: Actor, request: PhotoQualityReviewRequest): ClaimCard = db.tx {
        PhotoQualityReviews.record(claimId, fileId, actor, request)
        ClaimCardQueries.card(claimId)
    }

    suspend fun directions(): List<DirectionDto> = db.tx { DirectionRepository.list() }
}
