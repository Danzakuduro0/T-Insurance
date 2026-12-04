package com.tinsurance.app.operator

import com.tinsurance.app.client.carName
import com.tinsurance.app.client.formatDateTime
import kotlinx.datetime.TimeZone
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.contentOrNull
import ru.tinsurance.api.ActorType
import ru.tinsurance.api.AnalysisStatus
import ru.tinsurance.api.ClaimFileDto
import ru.tinsurance.api.ClaimStatus
import ru.tinsurance.api.DecisionAction
import ru.tinsurance.api.DecisionKind
import ru.tinsurance.api.DecisionSource
import ru.tinsurance.api.FileStatus
import ru.tinsurance.api.MatchType
import ru.tinsurance.api.ParticipantDto
import ru.tinsurance.api.RejectionReason
import ru.tinsurance.api.operator.ClaimCard
import ru.tinsurance.api.operator.DecisionDto
import ru.tinsurance.api.operator.DirectionDto
import ru.tinsurance.api.operator.QueueItem
import ru.tinsurance.api.operator.SimilarFileDto

internal val ClaimStatus.operatorTitle: String
    get() = when (this) {
        ClaimStatus.DRAFT -> "Черновик"
        ClaimStatus.SUBMITTED -> "Подано"
        ClaimStatus.NEEDS_INFO -> "Нужно уточнение"
        ClaimStatus.IN_ANALYSIS -> "Проверка материалов"
        ClaimStatus.QUEUED -> "В очереди"
        ClaimStatus.ASSIGNED -> "Назначен специалист"
        ClaimStatus.IN_REVIEW -> "На рассмотрении"
        ClaimStatus.COMPLETED -> "Обработка завершена"
        ClaimStatus.CANCELLED -> "Закрыто"
    }

internal fun priorityTitle(priority: Int?) = when (priority) {
    1 -> "Обычный"
    2 -> "Повышенный"
    3 -> "Высокий"
    else -> "—"
}

internal fun String?.operatorDate(): String = this?.let { value ->
    runCatching { formatDateTime(value) }.getOrElse { formatDateTime(value, TimeZone.UTC) }
} ?: "—"

internal fun QueueItem.toOperatorClaim() = OperatorClaim(
    number = claimNumber,
    car = eventTypeName ?: "—",
    policy = policyNumber ?: "—",
    status = status.operatorTitle,
    priority = priorityTitle(priority),
    waiting = if (isOverdue) "Просрочено" else dueAt.operatorDate(),
    operator = assignedOperatorName,
    client = clientName,
    direction = directionName ?: directionCode ?: "—",
)

internal fun ClaimCard.toOperatorClaim(directions: List<DirectionDto>) = OperatorClaim(
    number = claimNumber,
    car = policy?.carName ?: "—",
    policy = policy?.policyNumber ?: "—",
    status = statusTitle,
    priority = priorityTitle(priority),
    waiting = if (isOverdue) "Просрочено" else dueAt.operatorDate(),
    operator = assignedOperator?.fullName,
    client = client.fullName,
    direction = directions.firstOrNull { it.code == directionCode }?.name ?: directionCode ?: "—",
)

internal val ClaimFileDto.isPhoto: Boolean get() = mimeType.startsWith("image/")

internal val SimilarFileDto.matchTitle: String
    get() = when (match) {
        MatchType.EXACT -> "Дубликат"
        MatchType.SIMILAR -> "Похожий файл"
    }

internal val ClaimCard.circumstances: String?
    get() = (details["circumstances"] as? JsonPrimitive)?.contentOrNull?.takeIf { it.isNotBlank() }

internal val ParticipantDto.operatorRoleTitle: String
    get() = when (role) {
        "APPLICANT_DRIVER" -> "Водитель-заявитель"
        "OTHER_DRIVER" -> "Другой водитель"
        "VICTIM" -> "Пострадавший"
        "WITNESS" -> "Свидетель"
        else -> "Участник"
    }

internal val ClaimFileDto.canRead: Boolean
    get() = when (status) {
        FileStatus.ACCEPTED -> true
        FileStatus.REPLACED -> rejectionReason == null || rejectionReason == RejectionReason.LOW_QUALITY
        FileStatus.REJECTED -> rejectionReason == RejectionReason.LOW_QUALITY
        else -> false
    }

internal val ClaimFileDto.statusLabel: String
    get() = when (status) {
        FileStatus.UPLOADED -> "Загружен"
        FileStatus.ACCEPTED -> "Принят"
        FileStatus.REJECTED -> "Отклонён"
        FileStatus.DUPLICATE -> "Дубликат"
        FileStatus.REPLACED -> "Заменён"
        FileStatus.DELETED -> "Удалён"
    }

internal val ClaimFileDto.fileLabel: String
    get() = (originalName.takeIf { it.isNotBlank() } ?: documentTypeName)
        .substringAfterLast('/').substringAfterLast('\\')

internal val ClaimFileDto.fileSize: String
    get() = if (sizeBytes < 1024) "$sizeBytes Б" else "${sizeBytes / 1024} КБ"

internal val AnalysisStatus.operatorTitle: String
    get() = when (this) {
        AnalysisStatus.NOT_REQUIRED -> "Анализ не требуется"
        AnalysisStatus.PENDING -> "Анализ ожидается"
        AnalysisStatus.DONE -> "Анализ завершён"
        AnalysisStatus.FAILED -> "Анализ недоступен"
    }

internal fun damageTitle(type: String?) = when (type) {
    null -> "Не определено"
    "SCRATCH" -> "Царапина"
    "DENT" -> "Вмятина"
    "BROKEN_GLASS" -> "Повреждение стекла"
    "BUMPER_DAMAGE" -> "Повреждение бампера"
    "HEADLIGHT_DAMAGE" -> "Повреждение фары"
    else -> type
}

internal fun ClaimCard.operatorHistory(directions: List<DirectionDto>): List<OperatorEvent> {
    val transitions = history.map { entry ->
        entry.at to OperatorEvent(
            time = entry.at.operatorDate(),
            action = "Статус",
            before = entry.fromStatus?.operatorTitle ?: "—",
            after = entry.toStatus.operatorTitle,
            author = entry.actorName ?: when (entry.actorType) {
                ActorType.SYSTEM -> "Система"
                ActorType.CLIENT -> "Клиент"
                ActorType.OPERATOR -> "Оператор"
                ActorType.ADMIN -> "Администратор"
            },
            comment = listOfNotNull(
                entry.reason,
                entry.clientComment?.takeUnless { it == entry.reason }?.let { "Для клиента — $it" },
            ).joinToString("\n"),
            visibleToClient = entry.visibleToClient,
        )
    }
    val byId = decisions.associateBy { it.id }
    val changes = decisions.map { decision ->
        decision.createdAt to OperatorEvent(
            time = decision.createdAt.operatorDate(),
            action = when (decision.action) {
                DecisionAction.SET -> decision.kind.operatorTitle
                DecisionAction.CONFIRM -> "Подтверждение · ${decision.kind.operatorTitle}"
                DecisionAction.OVERRIDE -> "Исправление · ${decision.kind.operatorTitle}"
            },
            before = byId[decision.supersedesId]?.contentLabel(directions) ?: "—",
            after = decision.contentLabel(directions),
            author = decision.createdBy ?: if (decision.source == DecisionSource.SYSTEM) "Система" else "Оператор",
            comment = decision.reason.orEmpty(),
        )
    }
    return (transitions + changes).sortedByDescending { it.first }.map { it.second }
}

private val DecisionKind.operatorTitle: String
    get() = when (this) {
        DecisionKind.COMPLETENESS -> "Комплектность"
        DecisionKind.DUPLICATE -> "Дубликат"
        DecisionKind.DAMAGE -> "Повреждение"
        DecisionKind.ROUTING -> "Направление"
        DecisionKind.PRIORITY -> "Приоритет"
        DecisionKind.REVIEW_RESULT -> "Итог рассмотрения"
    }

private fun DecisionDto.contentLabel(directions: List<DirectionDto>): String {
    val data = value as? JsonObject
    fun field(key: String) = (data?.get(key) as? JsonPrimitive)?.contentOrNull
    return when (kind) {
        DecisionKind.PRIORITY -> priorityTitle(field("priority")?.toIntOrNull())
        DecisionKind.ROUTING -> field("direction")?.let { code -> directions.firstOrNull { it.code == code }?.name ?: code } ?: "—"
        DecisionKind.DAMAGE -> damageTitle(field("damageType"))
        DecisionKind.COMPLETENESS -> when (field("complete")) { "true" -> "Комплектно"; "false" -> "Нужны материалы"; else -> "—" }
        DecisionKind.DUPLICATE -> field("claimNumber") ?: "Обнаружен дубликат"
        DecisionKind.REVIEW_RESULT -> field("summary") ?: field("result") ?: reason ?: "—"
    }
}
