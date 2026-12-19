package com.tinsurance.app.admin

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tinsurance.app.data.OperatorQueueFilters
import com.tinsurance.app.data.QueueAssignment
import com.tinsurance.app.operator.OperatorClaim
import com.tinsurance.app.operator.OperatorLoad
import com.tinsurance.app.operator.OperatorInput
import com.tinsurance.app.operator.OperatorRule
import com.tinsurance.app.operator.OperatorSelect
import com.tinsurance.app.operator.operatorTitle
import com.tinsurance.app.operator.statusTone
import com.tinsurance.app.operator.toOperatorClaim
import com.tinsurance.app.operator.OperatorBadge
import com.tinsurance.app.ui.*
import ru.tinsurance.api.ClaimStatus
import ru.tinsurance.api.Page
import ru.tinsurance.api.operator.QueueItem

@Composable
fun AdminQueueScreen(
    claims: List<OperatorClaim>,
    query: String,
    onQuery: (String) -> Unit,
    initialStatus: String,
    onAssign: (String) -> Unit,
) {
    var status by rememberSaveable(initialStatus) { mutableStateOf(initialStatus) }
    var page by rememberSaveable { mutableStateOf(0) }
    val filtered = claims.filter {
        (query.isBlank() || it.number.contains(query.trim(), true) || it.policy.contains(query.trim(), true)
            || it.client.contains(query.trim(), true)) && (status.isBlank() || it.status == status)
    }
    LaunchedEffect(query, status) { page = 0 }
    val lastPage = (filtered.size - 1).coerceAtLeast(0) / 8
    val currentPage = page.coerceAtMost(lastPage)

    AdminBody {
        PageTitle("Очередь обращений")
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OperatorInput(query, onQuery, "Номер, договор или клиент", Modifier.weight(2f))
            OperatorSelect(status, "Статус", claims.map { it.status }, { status = it }, Modifier.weight(1f))
        }
        AdminQueueTable {
            if (filtered.isEmpty()) Caption("Обращения не найдены. Измените поиск или статус.")
            filtered.drop(currentPage * 8).take(8).forEach { claim ->
                val label = if (claim.completed) null else "Переназначить"
                AdminQueueRow(claim, label, { onAssign(claim.number) })
            }
            AdminQueuePagination(filtered.size.toLong(), currentPage.toLong(), lastPage.toLong(),
                onPrevious = { page = currentPage - 1 }, onNext = { page = currentPage + 1 })
        }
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
    onAssign: (QueueItem) -> Unit,
) {
    AdminBody {
        PageTitle("Очередь обращений")
        AdminQueueFilters(filters, directionNames, onFilter, state != OperatorLoad.Loading, onRefresh)
        AdminQueueTable(includeDirection = true) {
            when (state) {
                is OperatorLoad.Ready -> {
                    val page = state.value
                    if (page.items.isEmpty()) Caption("Обращения не найдены. Измените поиск или статус.")
                    page.items.forEach { item ->
                        val label = when {
                            !item.canAssign -> null
                            item.assignedOperatorId == null -> "Назначить"
                            else -> "Переназначить"
                        }
                        AdminQueueRow(
                            claim = item.toOperatorClaim(),
                            actionLabel = label,
                            onAssign = { onAssign(item) },
                            onOpen = { onOpen(item) },
                            direction = item.directionName ?: item.directionCode ?: "—",
                            overdue = item.isOverdue,
                        )
                    }
                    AdminQueuePagination(page, onPrevious, onNext)
                }
                else -> AdminLoadMessage(state, "Загружаем очередь…", onRefresh)
            }
        }
    }
}

@Composable
private fun AdminQueueFilters(
    filters: OperatorQueueFilters,
    directionNames: Map<String, String>,
    onFilter: (OperatorQueueFilters) -> Unit,
    canRefresh: Boolean,
    onRefresh: () -> Unit,
) {
    val statuses = ClaimStatus.entries.filter { it != ClaimStatus.DRAFT }.associateBy { it.operatorTitle }
    val unassigned = "Без исполнителя"
    val directions = directionNames.entries.associate { (code, name) ->
        val display = if (directionNames.values.count { it == name } > 1) "$name · $code" else name
        display to code
    }
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
            OperatorInput(filters.search, { onFilter(filters.copy(search = it)) },
                "Номер, договор или клиент", Modifier.weight(2f))
            OperatorSelect(filters.status?.operatorTitle.orEmpty(), "Статус", statuses.keys.toList(),
                { label -> onFilter(filters.copy(status = statuses[label])) }, Modifier.weight(1f))
            OperatorSelect(if (filters.assignment == QueueAssignment.UNASSIGNED) unassigned else "",
                "Исполнитель", listOf(unassigned), { label ->
                    val assignment = if (label == unassigned) QueueAssignment.UNASSIGNED else QueueAssignment.ALL
                    onFilter(filters.copy(assignment = assignment))
                }, Modifier.weight(1f))
            Box(Modifier.width(130.dp)) {
                InsuranceButton("Обновить", onRefresh, secondary = true, compact = true, enabled = canRefresh)
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
            OperatorSelect(directions.entries.firstOrNull { it.value == filters.direction }?.key.orEmpty(),
                "Направление", directions.keys.toList(), { onFilter(filters.copy(direction = directions[it])) },
                Modifier.width(260.dp), enabled = directions.isNotEmpty())
            Box(Modifier.width(220.dp)) {
                InsuranceCheckbox("Только просроченные", filters.overdue) { onFilter(filters.copy(overdue = it)) }
            }
        }
    }
}

@Composable
private fun AdminQueueTable(
    includeDirection: Boolean = false,
    content: @Composable ColumnScope.() -> Unit,
) {
    val columns = buildList {
        addAll(listOf("Обращение" to 144f, "Клиент" to 190f, "Статус" to 190f))
        if (includeDirection) add("Направление" to 175f)
        addAll(listOf("Приоритет" to 130f, "Исполнитель" to 240f, "Действие" to 150f))
    }
    InsuranceCard(padding = 16.dp, spacing = 8.dp) {
        AdminTableRow(columns.map { it.first }, columns.map { it.second }, header = true)
        content()
    }
}

@Composable
private fun AdminQueueRow(
    claim: OperatorClaim,
    actionLabel: String?,
    onAssign: () -> Unit,
    onOpen: (() -> Unit)? = null,
    direction: String? = null,
    overdue: Boolean = false,
) {
    Row(Modifier.fillMaxWidth().heightIn(min = 64.dp), verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Box(Modifier.weight(144f)) {
            if (onOpen == null) Label(claim.number) else TextLink(claim.number, onOpen)
        }
        Caption(claim.client, Modifier.weight(190f), InsuranceColors.Ink)
        Column(Modifier.weight(190f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            OperatorBadge(claim.status, Modifier.fillMaxWidth(), statusTone(claim.status))
            if (overdue) Caption("Просрочено", color = InsuranceColors.Red)
        }
        if (direction != null) Caption(direction, Modifier.weight(175f), InsuranceColors.Ink)
        Caption(claim.priority, Modifier.weight(130f), InsuranceColors.Ink)
        Caption(claim.operator ?: "Не назначен", Modifier.weight(240f), InsuranceColors.Ink)
        Box(Modifier.weight(150f)) {
            if (actionLabel != null) TextLink(actionLabel, onAssign)
            else Caption(if (claim.completed) "Завершено" else "—")
        }
    }
    OperatorRule()
}

@Composable
internal fun AdminQueuePagination(page: Page<*>, onPrevious: () -> Unit, onNext: () -> Unit) {
    AdminQueuePagination(page.total, page.offset / page.limit,
        ((page.total - 1) / page.limit).coerceAtLeast(0), onPrevious, onNext)
}

@Composable
private fun AdminQueuePagination(
    total: Long,
    currentPage: Long,
    lastPage: Long,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        Caption("Всего $total · страница ${currentPage + 1} из ${lastPage + 1}", Modifier.weight(1f))
        Box(Modifier.width(120.dp)) {
            InsuranceButton("Назад", onPrevious, secondary = true, enabled = currentPage > 0, compact = true)
        }
        Box(Modifier.width(120.dp)) {
            InsuranceButton("Вперёд", onNext, secondary = true, enabled = currentPage < lastPage, compact = true)
        }
    }
}
