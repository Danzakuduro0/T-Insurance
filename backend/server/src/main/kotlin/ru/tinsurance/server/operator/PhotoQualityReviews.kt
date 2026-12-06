package ru.tinsurance.server.operator

import kotlinx.serialization.json.*
import org.jetbrains.exposed.v1.core.ResultRow
import org.jetbrains.exposed.v1.core.SortOrder
import org.jetbrains.exposed.v1.core.and
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.core.inList
import org.jetbrains.exposed.v1.jdbc.selectAll
import ru.tinsurance.api.FileStatus
import ru.tinsurance.api.RejectionReason
import ru.tinsurance.api.operator.PhotoQualityReviewDto
import ru.tinsurance.api.operator.PhotoQualityReviewRequest
import ru.tinsurance.server.analysis.ImageAnalysisRepository
import ru.tinsurance.server.claims.Actor
import ru.tinsurance.server.claims.AuditEntity
import ru.tinsurance.server.claims.AuditWriter
import ru.tinsurance.server.claims.ClaimRepository
import ru.tinsurance.server.common.ConflictException
import ru.tinsurance.server.common.NotFoundException
import ru.tinsurance.server.common.ValidationException
import ru.tinsurance.server.common.iso
import ru.tinsurance.server.db.AuditLog
import ru.tinsurance.server.db.ClaimFiles
import ru.tinsurance.server.db.ImageAnalyses
import ru.tinsurance.server.files.FileRepository
import ru.tinsurance.server.users.UserRepository

internal object PhotoQualityReviews {
    private const val Action = "PHOTO_QUALITY_REVIEW"

    fun canReview(file: ResultRow): Boolean =
        file[ClaimFiles.mimeType].startsWith("image/") &&
            file[ClaimFiles.storageKey].startsWith(FileRepository.STORED_PREFIX) &&
            (file[ClaimFiles.status] == FileStatus.ACCEPTED ||
                (file[ClaimFiles.status] == FileStatus.REJECTED && file[ClaimFiles.rejectionReason] == RejectionReason.LOW_QUALITY))

    fun record(claimId: Long, fileId: Long, actor: Actor, request: PhotoQualityReviewRequest) {
        val claim = ClaimRepository.findForUpdate(claimId) ?: throw NotFoundException("Обращение не найдено")
        ClaimWorkAccess.requireCanEdit(claim, actor)
        val file = FileRepository.find(claimId, fileId) ?: throw NotFoundException("Фото не найдено")
        if (!canReview(file)) throw ConflictException("Качество можно оценить только у сохранённого действующего фото")
        val reason = request.reason.trim()
        if (reason.length !in 1..4000) throw ValidationException("Укажите причину оценки длиной до 4000 символов")
        val previous = latest(claimId, listOf(fileId))[fileId]
        if (previous?.acceptable == request.acceptable) throw ConflictException("Такая оценка уже сохранена")
        val old = previous?.acceptable ?: ImageAnalysisRepository.latestByFile(listOf(fileId))[fileId]?.get(ImageAnalyses.qualityOk)

        AuditWriter.record(claimId, AuditEntity.FILE, fileId, Action, actor,
            oldValue = old?.let(::quality), newValue = quality(request.acceptable), comment = reason)
    }

    fun latest(claimId: Long, fileIds: List<Long>): Map<Long, PhotoQualityReviewDto> {
        if (fileIds.isEmpty()) return emptyMap()
        val rows = AuditLog.selectAll()
            .where {
                (AuditLog.claimId eq claimId) and (AuditLog.entityType eq AuditEntity.FILE.name) and
                    (AuditLog.action eq Action) and (AuditLog.entityId inList fileIds)
            }
            .orderBy(AuditLog.id, SortOrder.DESC)
            .distinctBy { it[AuditLog.entityId] }
        val names = UserRepository.namesByIds(rows.mapNotNull { it[AuditLog.actorId] })
        return rows.mapNotNull { row ->
            val fileId = row[AuditLog.entityId] ?: return@mapNotNull null
            val accepted = row[AuditLog.newValue]?.jsonObject?.get("acceptable")?.jsonPrimitive?.booleanOrNull
                ?: return@mapNotNull null
            fileId to PhotoQualityReviewDto(
                accepted, row[AuditLog.comment].orEmpty(), row[AuditLog.actorId]?.let(names::get), row[AuditLog.createdAt].iso(),
            )
        }.toMap()
    }

    private fun quality(acceptable: Boolean) = buildJsonObject { put("acceptable", acceptable) }
}
