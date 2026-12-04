package com.tinsurance.app.operator

import com.tinsurance.app.data.OperatorClaimCommand
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.contentOrNull
import ru.tinsurance.api.ClaimFileDto
import ru.tinsurance.api.ClaimStatus
import ru.tinsurance.api.DamageType
import ru.tinsurance.api.DecisionKind
import ru.tinsurance.api.DecisionSource
import ru.tinsurance.api.FileStatus
import ru.tinsurance.api.operator.ClaimCard
import ru.tinsurance.api.operator.ConfirmDecisionRequest
import ru.tinsurance.api.operator.DirectionDto
import ru.tinsurance.api.operator.MaterialRequestChoice
import ru.tinsurance.api.operator.MaterialRequestOptions
import ru.tinsurance.api.operator.DecisionDto
import ru.tinsurance.api.operator.OverrideDecisionRequest
import ru.tinsurance.api.operator.QueueItem
import ru.tinsurance.api.operator.RequestMaterialsRequest
import ru.tinsurance.api.operator.RequestedMaterial
import ru.tinsurance.api.operator.ReviewResultRequest
import kotlin.time.Instant

internal val QueueItem.canTake: Boolean
    get() = status == ClaimStatus.QUEUED && assignedOperatorId == null

internal data class OperatorWorkAccess(val mine: Boolean, val status: ClaimStatus) {
    val canTake get() = status == ClaimStatus.QUEUED
    val canStart get() = mine && status == ClaimStatus.ASSIGNED
    val inReview get() = mine && status == ClaimStatus.IN_REVIEW
    val canEdit get() = canStart || inReview
    val canCancel get() = canEdit || (mine && status == ClaimStatus.NEEDS_INFO)
}

internal fun ClaimCard.workAccess(operatorId: Long) = OperatorWorkAccess(assignedOperator?.id == operatorId, status)

internal class OperatorDecisionOptions(card: ClaimCard, directions: List<DirectionDto>) {
    val damageTypes = DamageType.entries.associateBy { damageTitle(it.name) }
    val directionCodes = directions.associate { it.name to it.code }
    val priorities = (1..3).associateBy(::priorityTitle)
    val currentDamage = card.decisions.firstOrNull { it.kind == DecisionKind.DAMAGE && it.isCurrent }
    val current = PhotoCorrection(
        result = currentDamage?.value.text("damageType")?.let(::damageTitle).orEmpty(),
        direction = directionCodes.entries.firstOrNull { it.value == card.directionCode }?.key ?: card.directionCode.orEmpty(),
        priority = card.priority?.let(::priorityTitle).orEmpty(),
        reason = "",
    )
    val confirmations = card.decisions.filter {
        it.isCurrent && it.source == DecisionSource.SYSTEM && it.kind.isReviewable
    }.map { OperatorClaimCommand.Confirm(ConfirmDecisionRequest(it.kind)) }

    fun overrides(value: PhotoCorrection): List<OperatorClaimCommand.Override> {
        val reason = value.reason.trim()
        if (reason.isEmpty()) return emptyList()
        return buildList {
            damageTypes[value.result]?.takeIf { value.result != current.result }?.let {
                add(OperatorClaimCommand.Override(OverrideDecisionRequest(DecisionKind.DAMAGE, reason, damageType = it)))
            }
            directionCodes[value.direction]?.takeIf { value.direction != current.direction }?.let {
                add(OperatorClaimCommand.Override(OverrideDecisionRequest(DecisionKind.ROUTING, reason, direction = it)))
            }
            priorities[value.priority]?.takeIf { value.priority != current.priority }?.let {
                add(OperatorClaimCommand.Override(OverrideDecisionRequest(DecisionKind.PRIORITY, reason, priority = it)))
            }
        }
    }
}

internal val ClaimFileDto.canRequestReplacement: Boolean
    get() = isPhoto && (status == FileStatus.ACCEPTED || status == FileStatus.REJECTED)

internal data class OperatorMaterialChoice(val key: String, val title: String, val item: RequestedMaterial)

internal fun ClaimCard.materialChoices(file: ClaimFileDto? = null): List<OperatorMaterialChoice> {
    if (file != null) {
        return listOf(OperatorMaterialChoice(
            "file:${file.id}", "Заменить ${file.fileLabel}",
            RequestedMaterial(documentType = file.documentType, fileId = file.id, comment = "Загрузите новый снимок взамен этого."),
        ))
    }

    val options = materialRequestOptions ?: legacyMaterialOptions()
    val documents = options.documentTypes.sortedBy { it.code != "DAMAGE_PHOTO" }.map { choice ->
        val comment = when (choice.code) {
            "DAMAGE_PHOTO" -> "Приложите новое фото повреждения."
            "ACCIDENT_NOTICE" -> "Приложите все страницы извещения."
            else -> "Приложите документ «${choice.title}»."
        }
        OperatorMaterialChoice("document:${choice.code}", choice.title, RequestedMaterial(documentType = choice.code, comment = comment))
    }
    val fields = options.fields.map { choice ->
        OperatorMaterialChoice("field:${choice.code}", choice.title,
            RequestedMaterial(fieldName = choice.code, comment = "Уточните поле «${choice.title}»."))
    }
    return documents + fields
}

private fun ClaimCard.legacyMaterialOptions() = MaterialRequestOptions(
    documentTypes = listOfNotNull(
        MaterialRequestChoice("DAMAGE_PHOTO", "Новое фото повреждения"),
        MaterialRequestChoice("ACCIDENT_NOTICE", "Извещение о ДТП").takeIf { eventType == "CAR_ACCIDENT" },
    ),
    fields = emptyList(),
)

internal fun ClaimCard.currentReviewDecision(): DecisionDto? = decisions.firstOrNull {
    it.kind == DecisionKind.REVIEW_RESULT && it.isCurrent &&
        runCatching { Instant.parse(it.createdAt) >= Instant.parse(statusChangedAt) }.getOrDefault(false)
}

internal fun ClaimCard.reviewResult(): ReviewResultRequest? = currentReviewDecision()?.reviewResult()

internal fun DecisionDto.reviewResult(): ReviewResultRequest? {
    val summary = value.text("summary") ?: return null
    val comment = value.text("clientComment") ?: return null
    return ReviewResultRequest(summary, comment)
}

private fun kotlinx.serialization.json.JsonElement?.text(key: String) =
    ((this as? JsonObject)?.get(key) as? JsonPrimitive)?.contentOrNull
