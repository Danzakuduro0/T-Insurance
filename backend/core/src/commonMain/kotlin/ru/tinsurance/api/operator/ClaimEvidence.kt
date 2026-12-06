package ru.tinsurance.api.operator

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import ru.tinsurance.api.ActorType

@Serializable
data class ClaimAuditEvent(
    val id: Long,
    val entityType: String,
    val entityId: Long?,
    val action: String,
    val actorType: ActorType,
    val actorId: Long?,
    val actorName: String?,
    val oldValue: JsonElement?,
    val newValue: JsonElement?,
    val comment: String?,
    val at: String,
)

@Serializable
data class PhotoQualityReviewRequest(val acceptable: Boolean, val reason: String)

@Serializable
data class PhotoQualityReviewDto(
    val acceptable: Boolean,
    val reason: String,
    val actorName: String?,
    val at: String,
)
