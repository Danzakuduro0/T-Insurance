package com.tinsurance.app.staff

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tinsurance.app.admin.canAssign
import com.tinsurance.app.data.OperatorQueueFilters
import com.tinsurance.app.data.QueueAssignment
import com.tinsurance.app.data.QueuePeriod
import com.tinsurance.app.operator.*
import com.tinsurance.app.ui.ClientColors
import com.tinsurance.app.ui.InsuranceCheckbox
import kotlin.time.Clock
import kotlin.time.Instant
import ru.tinsurance.api.ClaimStatus
import ru.tinsurance.api.Page
import ru.tinsurance.api.operator.QueueItem
import tinsurance.shared.generated.resources.*

@Composable
internal fun LiveQueue(
    state: OperatorLoad<Page<QueueItem>>,
    filters: OperatorQueueFilters,
    directionNames: Map<String, String>,
    onFilter: (OperatorQueueFilters) -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onRefresh: () -> Unit,
    onOpen: (QueueItem) -> Unit,
    onTake: ((QueueItem) -> Unit)? = null,
    onAssign: ((QueueItem) -> Unit)? = null,
    onDistribute: (() -> Unit)? = null,
    operatorId: Long? = null,
) {
    val admin = onAssign != null
    val page = (state as? OperatorLoad.Ready)?.value
    val items = page?.items
    val updated = remember(state) { Clock.System.now() }
    var sort by rememberSaveable { mutableIntStateOf(0) }
    fun reset() {
        sort = 0
        onFilter(OperatorQueueFilters())
    }
    val next = items?.firstOrNull { it.canTake }
    QueueHeading(
        mine = filters.assignment == QueueAssignment.MINE,
        updated = updated.takeIf { page != null },
        onRefresh = onRefresh,
        onDistribute = onDistribute,
        onTakeNext = if (next != null && onTake != null) ({ onTake(next) }) else null,
    )
    QueueMetrics(
        listOf(
            QueueMetric("По выбранным фильтрам", page?.total, Res.drawable.ic_queue),
            QueueMetric("Просрочено на странице", items?.count { it.isOverdue }, Res.drawable.ic_alert) {
                onFilter(filters.copy(overdue = true))
            },
            when {
                admin -> QueueMetric("Без исполнителя на странице", items?.count { it.assignedOperatorId == null }, Res.drawable.ic_team) {
                    onFilter(filters.copy(assignment = QueueAssignment.UNASSIGNED))
                }
                operatorId != null -> QueueMetric("Мои на странице", items?.count { it.assignedOperatorId == operatorId }, Res.drawable.ic_file) {
                    onFilter(filters.copy(assignment = QueueAssignment.MINE))
                }
                else -> QueueMetric("Материалов на странице", items?.sumOf { it.filesCount }, Res.drawable.ic_file)
            },
        ),
        demo = false,
    )
    StaffCard(padding = 0.dp, spacing = 0.dp) {
        LiveQueueFilters(filters, directionNames, admin, onFilter, ::reset)
        val rows = items.orEmpty().map { item ->
            val claim = item.toOperatorClaim()
            val minutes = item.waitMinutes(updated)
            minutes to QueueRow(
                claim = claim,
                date = (item.submittedAt ?: item.createdAt).operatorDate(),
                event = if (admin) claim.client else claim.car,
                policy = claim.policy,
                direction = claim.direction.takeIf { admin },
                waiting = when {
                    minutes == null -> "—"
                    minutes < 60 -> "${minutes} мин"
                    else -> "${minutes / 60} ч ${minutes % 60} мин"
                },
                overdue = item.isOverdue,
                onOpen = { onOpen(item) },
                onTake = if (item.canTake && onTake != null) ({ onTake(item) }) else null,
                onAssign = if (item.canAssign && onAssign != null) ({ onAssign(item) }) else null,
            )
        }
        val ordered = if (sort == 0) rows else rows.sortedBy { it.first?.times(sort) ?: Long.MAX_VALUE }
        QueueTable(
            rows = ordered.map { it.second }, admin = admin, sort = sort,
            onSort = { sort = if (sort < 0) 1 else -1 },
            pageOnly = true,
            emptyMessage = when (state) {
                is OperatorLoad.Failed -> state.message
                is OperatorLoad.Ready -> "Обращения не найдены"
                else -> "Загружаем очередь…"
            },
            emptyAction = when (state) {
                is OperatorLoad.Failed -> "Повторить"
                is OperatorLoad.Ready -> "Сбросить фильтры"
                else -> null
            },
            onEmptyAction = { if (state is OperatorLoad.Failed) onRefresh() else reset() },
        )
        if (page != null) {
            HorizontalDivider(color = ClientColors.Line)
            QueuePager(page.total, page.offset, page.limit, page.items.size, onPrevious, onNext)
        }
    }
}

internal fun QueueItem.waitMinutes(now: Instant): Long? {
    if (status == ClaimStatus.COMPLETED || status == ClaimStatus.CANCELLED) return null
    val since = runCatching { Instant.parse(statusChangedAt) }.getOrNull() ?: return null
    return (now - since).inWholeMinutes.coerceAtLeast(0)
}

private val statuses = ClaimStatus.entries.filter { it != ClaimStatus.DRAFT }.associateBy { it.operatorTitle }
private val priorities = mapOf("Повышенный и выше" to 2, "Высокий" to 3)
private val periods = mapOf("Сегодня" to QueuePeriod.TODAY, "Последние 7 дней" to QueuePeriod.LAST_WEEK)
private val events = mapOf("ДТП" to "CAR_ACCIDENT", "Повреждение автомобиля" to "CAR_DAMAGE", "Стекло" to "CAR_GLASS")
private const val Manual = "Требуется ручная проверка"

@Composable
private fun LiveQueueFilters(
    filters: OperatorQueueFilters,
    directionNames: Map<String, String>,
    admin: Boolean,
    onFilter: (OperatorQueueFilters) -> Unit,
    onReset: () -> Unit,
) {
    val directions = remember(directionNames) {
        val counts = directionNames.values.groupingBy { it }.eachCount()
        directionNames.entries.associate { (code, name) ->
            val label = if (counts[name] == 1 && name != Manual) name else "${name} · ${code}"
            label to code
        }
    }
    val tab = when {
        filters.assignment == QueueAssignment.UNASSIGNED -> 2
        filters.assignment == QueueAssignment.MINE || (admin && filters.overdue) -> 1
        else -> 0
    }
    QueueFilters(
        tabs = listOf(QueueTab("Все"), QueueTab(if (admin) "Просрочены" else "Мои"), QueueTab("Без исполнителя")),
        selected = tab,
        onTab = {
            val assignment = when {
                it == 2 -> QueueAssignment.UNASSIGNED
                !admin && it == 1 -> QueueAssignment.MINE
                else -> QueueAssignment.ALL
            }
            onFilter(filters.copy(assignment = assignment, overdue = if (admin) it == 1 else filters.overdue))
        },
        status = QueueSelect(filters.status?.operatorTitle.orEmpty(), statuses.keys.toList()) {
            onFilter(filters.copy(status = statuses[it]))
        },
        priority = QueueSelect(priorities.labelOf(filters.minPriority), priorities.keys.toList()) {
            onFilter(filters.copy(minPriority = priorities[it]))
        },
        extraActive = filters.period != QueuePeriod.ALL || filters.eventType != null || filters.manualReview ||
            filters.direction != null || (filters.overdue && (!admin || tab == 2)),
        onReset = onReset,
    ) {
        OperatorSelect(periods.labelOf(filters.period), "Период", periods.keys.toList(),
            { onFilter(filters.copy(period = periods[it] ?: QueuePeriod.ALL)) }, Modifier.weight(1f), height = 38.dp)
        OperatorSelect(events.labelOf(filters.eventType), "Тип случая", events.keys.toList(),
            { onFilter(filters.copy(eventType = events[it])) }, Modifier.weight(1.25f), height = 38.dp)
        val direction = if (filters.manualReview) Manual else directions.labelOf(filters.direction)
        OperatorSelect(direction, "Направление", directions.keys.toList() + Manual,
            { onFilter(filters.copy(direction = directions[it], manualReview = it == Manual)) },
            Modifier.weight(1.5f), height = 38.dp)
        Box(Modifier.width(208.dp)) {
            InsuranceCheckbox("Только просроченные", filters.overdue) { onFilter(filters.copy(overdue = it)) }
        }
    }
}

private fun <T> Map<String, T>.labelOf(value: T?) = entries.firstOrNull { it.value == value }?.key.orEmpty()
