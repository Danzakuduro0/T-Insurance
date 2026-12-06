package com.tinsurance.app.data

import ru.tinsurance.api.operator.AssignClaimRequest
import ru.tinsurance.api.operator.ClaimCard
import ru.tinsurance.api.operator.DashboardDto
import ru.tinsurance.api.operator.OperatorDto

internal interface AdminApi : OperatorReadApi {
    suspend fun dashboard(): DashboardDto
    suspend fun operators(): List<OperatorDto>
    suspend fun execute(claimId: Long, command: OperatorClaimCommand): ClaimCard
    suspend fun assign(claimId: Long, request: AssignClaimRequest): ClaimCard
}
