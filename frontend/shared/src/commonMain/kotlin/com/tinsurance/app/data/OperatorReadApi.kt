package com.tinsurance.app.data

import ru.tinsurance.api.ClaimStatus
import ru.tinsurance.api.Page
import ru.tinsurance.api.operator.ClaimAuditEvent
import ru.tinsurance.api.operator.ClaimCard
import ru.tinsurance.api.operator.DirectionDto
import ru.tinsurance.api.operator.QueueItem

internal interface OperatorReadApi {
    suspend fun queue(filters: OperatorQueueFilters, limit: Int, offset: Long): Page<QueueItem>
    suspend fun directions(): List<DirectionDto>
    suspend fun audit(claimId: Long, limit: Int, offset: Long): Page<ClaimAuditEvent>
    suspend fun claim(id: Long): ClaimCard
    suspend fun attachment(claimId: Long, fileId: Long): ByteArray
}

internal enum class QueueAssignment(val queryValue: String?) {
    ALL(null), MINE("me"), UNASSIGNED("none"),
}

internal enum class QueuePeriod(val days: Int?) {
    ALL(null), TODAY(1), LAST_WEEK(7),
}

internal data class OperatorQueueFilters(
    val search: String = "",
    val status: ClaimStatus? = null,
    val direction: String? = null,
    val minPriority: Int? = null,
    val eventType: String? = null,
    val period: QueuePeriod = QueuePeriod.ALL,
    val assignment: QueueAssignment = QueueAssignment.ALL,
    val overdue: Boolean = false,
    val manualReview: Boolean = false,
)
