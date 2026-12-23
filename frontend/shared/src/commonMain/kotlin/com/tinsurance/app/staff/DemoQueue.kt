package com.tinsurance.app.staff

import androidx.compose.foundation.layout.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tinsurance.app.operator.*
import com.tinsurance.app.ui.ClientColors
import kotlin.time.Clock
import tinsurance.shared.generated.resources.*

private const val Attention = "Повышенный и выше"
private const val DemoPageSize = 5

private val demoWaiting = Regex("(?:(\\d+) ч)?\\s*(?:(\\d+) мин)?")

private fun OperatorClaim.waitMinutes(): Int {
    val parts = demoWaiting.matchEntire(waiting)?.groupValues ?: return 0
    return (parts[1].toIntOrNull() ?: 0) * 60 + (parts[2].toIntOrNull() ?: 0)
}

private val OperatorClaim.needsAttention get() = !completed && priority != "Обычный"
private val OperatorClaim.late get() = !completed && waitMinutes() >= 600

@Composable
internal fun DemoQueue(
    claims: List<OperatorClaim>,
    search: String,
    clearSearch: (() -> Unit)?,
    mine: Boolean = false,
    onMineChange: ((Boolean) -> Unit)? = null,
    initialStatus: String = "",
    onOpen: ((String) -> Unit)? = null,
    onTake: ((String) -> Unit)? = null,
    onAssign: ((String) -> Unit)? = null,
    onDistribute: (() -> Unit)? = null,
) {
    val admin = onAssign != null
    var status by rememberSaveable(initialStatus) { mutableStateOf(initialStatus) }
    var priority by rememberSaveable { mutableStateOf("") }
    var period by rememberSaveable { mutableStateOf("") }
    var event by rememberSaveable { mutableStateOf("") }
    var direction by rememberSaveable { mutableStateOf("") }
    var owner by rememberSaveable { mutableStateOf("") }
    var localTab by rememberSaveable { mutableIntStateOf(if (mine && onMineChange == null) 1 else 0) }
    var sort by rememberSaveable { mutableIntStateOf(0) }
    var updated by remember(claims) { mutableStateOf(Clock.System.now()) }
    val tab = if (mine && onMineChange != null) 1 else localTab
    val filter = QueueFilter(
        query = search, status = status, priority = priority.takeUnless { it == Attention }.orEmpty(),
        period = period, eventType = event, operator = owner,
        tab = if (admin && tab == 1) 0 else tab,
    )
    val matches = filterClaims(claims, filter).filter {
        (direction.isBlank() || it.direction == direction) &&
            (priority != Attention || it.needsAttention) &&
            (!admin || tab != 1 || it.late) &&
            (admin || tab != 1 || !it.completed)
    }
    val sorted = if (sort == 0) matches else matches.sortedBy { it.waitMinutes() * sort }
    var page by rememberSaveable(filter, tab, priority, direction, sort) { mutableIntStateOf(0) }
    val current = page.coerceIn(0, (sorted.size - 1).coerceAtLeast(0) / DemoPageSize)
    val offset = current * DemoPageSize
    val visible = sorted.drop(offset).take(DemoPageSize)
    val free = claims.count { it.operator == null }
    val myWork = claims.count { it.editable }
    val late = claims.count { it.late }
    fun select(index: Int) {
        localTab = if (onMineChange != null && index == 1) 0 else index
        onMineChange?.invoke(index == 1)
    }
    fun reset(index: Int = 0) {
        status = ""
        priority = ""
        period = ""
        event = ""
        direction = ""
        owner = ""
        sort = 0
        page = 0
        clearSearch?.invoke()
        select(index)
    }
    val next = sorted.firstOrNull { it.operator == null && it.status == "В очереди" }
    QueueHeading(
        mine = !admin && tab == 1,
        updated = updated,
        onRefresh = { updated = Clock.System.now() },
        onDistribute = onDistribute,
        onTakeNext = if (next != null && onTake != null) ({ onTake(next.number) }) else null,
    )
    QueueMetrics(
        listOf(
            QueueMetric("В очереди", claims.count { !it.completed }, Res.drawable.ic_queue) { reset() },
            QueueMetric("Требуют внимания", claims.count { it.needsAttention }, Res.drawable.ic_alert) { reset(); priority = Attention },
            if (admin) QueueMetric("Без исполнителя", free, Res.drawable.ic_team) { reset(2) }
            else QueueMetric("Мои в работе", myWork, Res.drawable.ic_file) { reset(1) },
        ),
        demo = true,
    )
    StaffCard(padding = 0.dp, spacing = 0.dp) {
        QueueFilters(
            tabs = listOf(
                QueueTab("Все", claims.size),
                if (admin) QueueTab("Просрочены", late) else QueueTab("Мои", myWork),
                QueueTab("Без исполнителя", free),
            ),
            selected = tab, onTab = ::select,
            status = QueueSelect(status, claims.map { it.status }.distinct()) { status = it },
            priority = QueueSelect(priority, listOf("Обычный", "Повышенный", "Высокий", Attention)) { priority = it },
            extraActive = period.isNotBlank() || event.isNotBlank() || direction.isNotBlank() || owner.isNotBlank(),
            onReset = { reset() },
        ) {
            OperatorSelect(period, "Период", listOf("Сегодня", "Последние 7 дней", "Всё время"),
                { period = it }, Modifier.weight(1f), height = 38.dp)
            OperatorSelect(event, "Тип случая", listOf("ДТП"), { event = it }, Modifier.weight(1f), height = 38.dp)
            OperatorSelect(direction, "Направление", claims.map { it.direction }.distinct(),
                { direction = it }, Modifier.weight(1.3f), height = 38.dp)
            OperatorSelect(owner, "Исполнитель", claims.map { it.operator ?: "Не назначен" }.distinct(),
                { owner = it }, Modifier.weight(1.1f), height = 38.dp)
        }
        val rows = visible.map { claim ->
            QueueRow(
                claim = claim,
                date = "${claim.day} октября",
                event = if (admin) claim.client else "ДТП · ${claim.car}",
                policy = "КАСКО ${claim.policy}",
                waiting = claim.waiting,
                overdue = claim.late,
                onOpen = onOpen?.let { open -> { open(claim.number) } },
                onTake = if (onTake != null && claim.operator == null && claim.status == "В очереди")
                    ({ onTake(claim.number) }) else null,
                onAssign = if (onAssign != null && !claim.completed) ({ onAssign(claim.number) }) else null,
            )
        }
        QueueTable(
            rows, admin, sort, onSort = { sort = if (sort < 0) 1 else -1 },
            pageOnly = false, emptyMessage = "Обращения не найдены",
            emptyAction = "Сбросить фильтры", onEmptyAction = { reset() },
        )
        HorizontalDivider(color = ClientColors.Line)
        QueuePager(sorted.size.toLong(), offset.toLong(), DemoPageSize, rows.size,
            onPrevious = { page = current - 1 }, onNext = { page = current + 1 }, onJump = { page = it })
    }
}
