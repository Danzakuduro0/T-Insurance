package ru.tinsurance.server.files

import org.jetbrains.exposed.v1.core.ResultRow
import ru.tinsurance.api.ClaimStatus
import ru.tinsurance.api.FileStatus
import ru.tinsurance.server.claims.ClaimRepository
import ru.tinsurance.server.claims.InfoRequestRepository
import ru.tinsurance.server.common.ConflictException
import ru.tinsurance.server.common.NotFoundException
import ru.tinsurance.server.common.ValidationException
import ru.tinsurance.server.db.ClaimFiles
import ru.tinsurance.server.db.Claims

/** Когда клиент может добавлять и заменять материалы. Вызывается внутри транзакции. */
object UploadRules {

    /** После отправки клиент только добавляет материалы по запросу. */
    fun uploadableClaim(clientId: Long, claimId: Long, forUpdate: Boolean): ResultRow {
        val claim = ClaimRepository.findOwned(clientId, claimId, forUpdate)
        val status = claim[Claims.status]
        if (status != ClaimStatus.DRAFT && status != ClaimStatus.NEEDS_INFO) {
            throw ConflictException("Материалы можно добавлять в черновик или по запросу дополнительных материалов")
        }
        return claim
    }

    /** Удалить можно только из черновика; после отправки файл заменяют по запросу. */
    fun deletableFile(clientId: Long, claimId: Long, fileId: Long): ResultRow {
        val claim = ClaimRepository.findOwned(clientId, claimId, forUpdate = true)
        if (claim[Claims.status] != ClaimStatus.DRAFT) {
            throw ConflictException("Удалить файл можно только в черновике — после отправки его заменяют")
        }
        return FileRepository.find(claimId, fileId)?.takeIf { it[ClaimFiles.status] != FileStatus.DELETED }
            ?: throw NotFoundException("Файл не найден")
    }

    fun replacementTarget(claimId: Long, fileId: Long, documentType: String, status: ClaimStatus): Long {
        val file = FileRepository.find(claimId, fileId) ?: throw ValidationException("Заменяемый файл не найден")
        if (file[ClaimFiles.documentType] != documentType) throw ValidationException("Замена должна быть того же типа документа")
        return when (file[ClaimFiles.status]) {
            FileStatus.REJECTED -> fileId
            FileStatus.ACCEPTED -> {
                if (status != ClaimStatus.DRAFT && !InfoRequestRepository.isFileRequested(claimId, fileId)) {
                    throw ConflictException("Принятый файл после отправки можно заменить только по запросу")
                }
                fileId
            }
            FileStatus.REPLACED -> rejectedReplacement(claimId, file, status)
                ?: throw ConflictException("Этот файл уже заменён")
            else -> throw ConflictException("Этот файл уже заменён")
        }
    }

    private fun rejectedReplacement(claimId: Long, original: ResultRow, status: ClaimStatus): Long? {
        if (status != ClaimStatus.NEEDS_INFO || !InfoRequestRepository.isFileRequested(claimId, original[ClaimFiles.id])) return null
        val seen = mutableSetOf(original[ClaimFiles.id])
        var next = original[ClaimFiles.replacedByFileId]
        while (next != null && seen.add(next)) {
            val file = FileRepository.find(claimId, next) ?: return null
            if (file[ClaimFiles.documentType] != original[ClaimFiles.documentType]) return null
            if (file[ClaimFiles.status] == FileStatus.REJECTED) return next
            next = file[ClaimFiles.replacedByFileId]
        }
        return null
    }

    /** Имя файла от клиента — только для показа: без пути, управляющих символов, до 200 знаков. */
    fun safeName(name: String?): String =
        name?.substringAfterLast('/')?.substringAfterLast('\\')
            ?.filter { !it.isISOControl() }?.trim()?.take(200)?.takeIf { it.isNotEmpty() } ?: "file"
}
