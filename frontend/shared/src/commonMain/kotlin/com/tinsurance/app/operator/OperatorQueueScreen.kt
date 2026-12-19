package com.tinsurance.app.operator

import androidx.compose.runtime.Composable
import com.tinsurance.app.data.OperatorQueueFilters
import com.tinsurance.app.staff.DemoQueue
import com.tinsurance.app.staff.LiveQueue
import com.tinsurance.app.staff.StaffBody
import com.tinsurance.app.ui.Caption
import ru.tinsurance.api.operator.QueueItem

@Composable
internal fun OperatorQueueScreen(
    claims: List<OperatorClaim>,
    search: String,
    mine: Boolean,
    onOpen: (String) -> Unit,
    onTake: (String) -> Unit,
    onClearSearch: () -> Unit,
    onMineChange: (Boolean) -> Unit,
) {
    StaffBody {
        DemoQueue(
            claims = claims, search = search, clearSearch = onClearSearch, mine = mine,
            onMineChange = onMineChange, onOpen = onOpen, onTake = onTake,
        )
    }
}

@Composable
internal fun OperatorQueueScreen(
    state: OperatorViewState,
    operatorId: Long,
    onFilter: (OperatorQueueFilters) -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onRefresh: () -> Unit,
    onOpen: (QueueItem) -> Unit,
    onTake: (QueueItem) -> Unit,
) {
    StaffBody {
        val directions = (state.directions as? OperatorLoad.Ready)?.value.orEmpty()
        LiveQueue(
            state = state.page,
            filters = state.filters,
            directionNames = directions.associate { it.code to it.name },
            onFilter = onFilter, onPrevious = onPrevious, onNext = onNext, onRefresh = onRefresh,
            onOpen = onOpen, onTake = onTake.takeUnless { state.action == OperatorLoad.Loading },
            operatorId = operatorId,
        )
        if (state.directions is OperatorLoad.Failed) Caption(state.directions.message)
    }
}
