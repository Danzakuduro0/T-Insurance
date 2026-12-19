package com.tinsurance.app.data

import ru.tinsurance.api.OperatorAvailability
import ru.tinsurance.api.UserDto
import ru.tinsurance.api.operator.CancelClaimRequest
import ru.tinsurance.api.operator.ClaimCard
import ru.tinsurance.api.operator.ConfirmDecisionRequest
import ru.tinsurance.api.operator.OverrideDecisionRequest
import ru.tinsurance.api.operator.PhotoQualityReviewRequest
import ru.tinsurance.api.operator.ReleaseClaimRequest
import ru.tinsurance.api.operator.ReopenClaimRequest
import ru.tinsurance.api.operator.RequestMaterialsRequest
import ru.tinsurance.api.operator.ReviewResultRequest

internal interface OperatorWorkApi : OperatorReadApi {
    suspend fun setAvailability(availability: OperatorAvailability): UserDto
    suspend fun execute(claimId: Long, command: OperatorClaimCommand): ClaimCard
}

internal sealed interface OperatorClaimCommand {
    data object Take : OperatorClaimCommand
    data object StartReview : OperatorClaimCommand
    data class Complete(val reviewResultId: Long) : OperatorClaimCommand

    data class Release(val request: ReleaseClaimRequest) : OperatorClaimCommand
    data class RequestMaterials(val request: RequestMaterialsRequest) : OperatorClaimCommand
    data class SaveReviewResult(val request: ReviewResultRequest) : OperatorClaimCommand
    data class Cancel(val request: CancelClaimRequest) : OperatorClaimCommand
    data class Reopen(val request: ReopenClaimRequest) : OperatorClaimCommand
    data class ReturnToQueue(val request: ReleaseClaimRequest) : OperatorClaimCommand
    data class ReviewPhoto(val fileId: Long, val request: PhotoQualityReviewRequest) : OperatorClaimCommand
    data class Confirm(val request: ConfirmDecisionRequest) : OperatorClaimCommand
    data class Override(val request: OverrideDecisionRequest) : OperatorClaimCommand
}
