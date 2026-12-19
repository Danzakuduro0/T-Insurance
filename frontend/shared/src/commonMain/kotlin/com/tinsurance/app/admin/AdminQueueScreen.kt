package com.tinsurance.app.admin

import androidx.compose.runtime.Composable
import com.tinsurance.app.data.OperatorQueueFilters
import com.tinsurance.app.operator.OperatorClaim
import com.tinsurance.app.operator.OperatorLoad
import com.tinsurance.app.staff.DemoQueue
import com.tinsurance.app.staff.LiveQueue
import com.tinsurance.app.staff.QueuePager
import com.tinsurance.app.staff.StaffBody
import ru.tinsurance.api.Page
import ru.tinsurance.api.operator.QueueItem

@Composable
fun AdminQueueScreen(
    claims: List<OperatorClaim>,
    query: String,
    onQuery: (String) -> Unit,
    initialStatus: String,
    onDistribute: (() -> Unit)? = null,
    onAssign: (String) -> Unit,
) {
    StaffBody {
        DemoQueue(
            claims = claims, search = query, clearSearch = { onQuery("") }, initialStatus = initialStatus,
            onAssign = onAssign, onDistribute = onDistribute,
        )
    }
}

@Composable
internal fun AdminQueueScreen(
    state: OperatorLoad<Page<QueueItem>>,
    filters: OperatorQueueFilters,
    directionNames: Map<String, String>,
    onFilter: (OperatorQueueFilters) -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onRefresh: () -> Unit,
    onOpen: (QueueItem) -> Unit,
    onDistribute: (() -> Unit)? = null,
    onAssign: (QueueItem) -> Unit,
) {
    StaffBody {
        LiveQueue(
            state = state, filters = filters, directionNames = directionNames, onFilter = onFilter,
            onPrevious = onPrevious, onNext = onNext, onRefresh = onRefresh,
            onOpen = onOpen, onAssign = onAssign, onDistribute = onDistribute,
        )
    }
}

@Composable
internal fun AdminQueuePagination(page: Page<*>, onPrevious: () -> Unit, onNext: () -> Unit) {
    QueuePager(page.total, page.offset, page.limit, page.items.size, onPrevious, onNext)
}
