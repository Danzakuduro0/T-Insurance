package com.tinsurance.app.client

import com.tinsurance.app.data.normalizePhone
import kotlin.time.ExperimentalTime
import kotlin.time.Instant
import kotlinx.serialization.json.JsonObject
import ru.tinsurance.api.ClaimStatus
import ru.tinsurance.api.ParticipantInput
import ru.tinsurance.api.mobile.ClaimDetails
import ru.tinsurance.api.mobile.CreateClaimRequest
import ru.tinsurance.api.mobile.UpdateClaimRequest

internal val ClaimDetails.isEditableDraft
    get() = status == ClaimStatus.DRAFT && !isFinal && submittedAt == null

internal fun UpdateClaimRequest.toDraftCreate(requestId: String) =
    CreateClaimRequest(
        policyId = policyId,
        eventType = eventType,
        eventAt = eventAt,
        eventLocation = eventLocation,
        description = description,
        contactPhone = contactPhone,
        participants = participants,
        details = details,
        clientRequestId = requestId,
    )

internal fun UpdateClaimRequest.changesAgainst(saved: ClaimDetails): UpdateClaimRequest {
    val savedParticipants = saved.participants.map {
        ParticipantInput(it.role, it.fullName, it.phone, it.vehicle, it.insurer, it.note)
    }
    val changedDetails = details?.filter { (key, value) -> saved.details[key] != value }
    val savedTime = saved.eventAt
    return UpdateClaimRequest(
        policyId = policyId?.takeUnless { it == saved.policyId },
        eventType = eventType?.takeUnless { it == saved.eventType },
        eventAt = eventAt?.takeUnless { savedTime != null && sameInstant(it, savedTime) },
        eventLocation = eventLocation?.takeUnless { it.trim() == saved.eventLocation },
        description = description?.takeUnless { it.trim() == saved.description },
        contactPhone = contactPhone?.takeUnless { serverPhone(it) == saved.contactPhone },
        participants = participants?.takeUnless { inputs ->
            inputs.map { it.copy(fullName = it.fullName.trim(), phone = it.phone?.let(::serverPhone)) } == savedParticipants
        },
        details = changedDetails?.takeIf { it.isNotEmpty() }?.let(::JsonObject),
    )
}

private fun serverPhone(value: String) = "+" + normalizePhone(value).removePrefix("+")

@OptIn(ExperimentalTime::class)
private fun sameInstant(first: String, second: String) =
    first == second || runCatching { Instant.parse(first) == Instant.parse(second) }.getOrDefault(false)
