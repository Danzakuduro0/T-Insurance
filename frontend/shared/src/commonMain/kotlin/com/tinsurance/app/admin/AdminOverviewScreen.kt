package com.tinsurance.app.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tinsurance.app.operator.*
import com.tinsurance.app.staff.*
import com.tinsurance.app.ui.Caption
import com.tinsurance.app.ui.ClientColors
import com.tinsurance.app.ui.Label
import org.jetbrains.compose.resources.DrawableResource
import ru.tinsurance.api.operator.DashboardDto
import kotlin.math.roundToLong
import tinsurance.shared.generated.resources.*

@Composable
fun AdminOverviewScreen(
    state: AdminState,
    onDistribute: () -> Unit,
    onOpen: (String) -> Unit,
    onTasks: () -> Unit,
    onQueue: () -> Unit,
) {
    val queued = state.claims.count { !it.completed }
    val photoTasks = state.claims.count { it.status == "Проверка материалов" }
    StaffBody {
        OverviewTitle("17 октября 2026", onDistribute)
        if (queued > 40) {
            OverloadBanner("В очереди $queued при лимите 40", onQueue)
        }
        AdminMetrics("86", queued.toString(), "18 мин", "2 ч 10 мин", "12", 8L)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            DemoOverviewChart(Modifier.weight(1.86f))
            OperatorLoads(state.operators.map { it.workload() }.filter { it.onShift }, onDistribute,
                Modifier.weight(1f).heightIn(min = 296.dp))
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            AttentionCard(state, onOpen, onQueue, Modifier.weight(1.86f))
            StaffCard(Modifier.weight(1f).heightIn(min = 206.dp), spacing = 10.dp) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    StaffIconBox(Res.drawable.ic_image)
                    OperatorTitle("Анализ фото")
                }
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Label("Ожидают проверки · $photoTasks")
                    Caption("Файлы сохранены. Операторы могут проверить фотографии вручную.")
                }
                DashboardLink("Перейти к задачам", onTasks)
            }
        }
    }
}

@Composable
private fun AttentionCard(state: AdminState, onOpen: (String) -> Unit, onQueue: () -> Unit, modifier: Modifier) {
    StaffCard(modifier, padding = 0.dp, spacing = 0.dp) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(top = 12.dp, bottom = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            OperatorTitle("Требуют внимания")
            DashboardLink("Все обращения", onQueue)
        }
        listOf("ТС-10403", "ТС-10411", "ТС-10418").forEachIndexed { index, number ->
            val claim = state.claims.find { it.number == number } ?: return@forEachIndexed
            if (index > 0) OperatorRule()
            Row(Modifier.fillMaxWidth().clickable(role = Role.Button) { onOpen(number) }
                .heightIn(min = 52.dp).padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(number, Modifier.weight(0.85f), color = ClientColors.Blue,
                    style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                Caption(claim.client, Modifier.weight(1.4f), ClientColors.Ink)
                Box(Modifier.weight(1.4f)) {
                    if (claim.status == "Нужно уточнение") StaffPill(claim.status, "amber")
                    else StaffPill("Просрочено", "red")
                }
                Caption(claim.waiting, Modifier.weight(0.8f), ClientColors.Ink)
                StaffIcon(Res.drawable.ic_chev, 16.dp, ClientColors.Muted)
            }
        }
    }
}

@Composable
internal fun AdminOverviewScreen(
    state: OperatorLoad<DashboardDto>,
    directionNames: Map<String, String>,
    onRefresh: () -> Unit,
    onTeam: () -> Unit,
    onDistribute: () -> Unit,
) {
    val dashboard = (state as? OperatorLoad.Ready)?.value
    StaffBody {
        OverviewTitle(dashboard?.generatedAt?.operatorDate(), onDistribute, onRefresh, state != OperatorLoad.Loading)
        if (dashboard == null) {
            StaffCard { AdminLoadMessage(state, "Загружаем метрики…", onRefresh) }
            return@StaffBody
        }
        if (dashboard.overloadWarning) {
            OverloadBanner(
                "Пороги на направление — ${dashboard.queuedThreshold} в очереди и ${dashboard.overdueThreshold} просроченных.",
                onDistribute, dashboard.recommendations.map { it.message },
            )
        }
        val metrics = dashboard.metrics
        AdminMetrics(metrics.createdToday.toString(), dashboard.queues.sumOf { it.queued }.toString(),
            metrics.averageFirstReviewSeconds.adminDuration(), metrics.averageCompletionSeconds.adminDuration(),
            metrics.needsInfoTransitions.toString(), metrics.overdueClaims)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            QueueLoads(dashboard, directionNames, Modifier.weight(1.86f))
            OperatorLoads(dashboard.operators.map { it.workload(directionNames) }, onTeam, Modifier.weight(1f))
        }
    }
}

@Composable
private fun OverviewTitle(
    date: String?,
    onDistribute: () -> Unit,
    onRefresh: (() -> Unit)? = null,
    refreshEnabled: Boolean = true,
) {
    OperatorHeading("Обзор обработки") {
        if (date != null) {
            StaffIcon(Res.drawable.ic_calendar, 17.dp, ClientColors.Muted)
            Caption(date)
            Box(Modifier.padding(horizontal = 6.dp).width(1.dp).height(22.dp).background(ClientColors.Line))
        }
        if (onRefresh != null) StaffButton("Обновить", onRefresh, enabled = refreshEnabled, icon = Res.drawable.ic_refresh)
        StaffButton("Распределить обращения", onDistribute, primary = true, icon = Res.drawable.ic_team)
    }
}

@Composable
private fun OverloadBanner(description: String, onQueue: () -> Unit, recommendations: List<String> = emptyList()) {
    val amber = ClientColors.Amber
    Column(
        Modifier.fillMaxWidth().background(ClientColors.AmberSoft, RoundedCornerShape(14.dp))
            .padding(horizontal = 18.dp, vertical = 7.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            StaffIcon(Res.drawable.ic_alert, 20.dp, amber)
            Text("Очередь выше порога", style = MaterialTheme.typography.bodySmall,
                color = amber, fontWeight = FontWeight.SemiBold)
            Caption(description, Modifier.weight(1f), amber)
            DashboardLink("Открыть очередь", onQueue)
        }
        recommendations.forEach { Caption(it, Modifier.padding(start = 32.dp, bottom = 4.dp), amber) }
    }
}

@Composable
private fun AdminMetrics(
    created: String,
    queued: String,
    firstReview: String,
    completion: String,
    requests: String,
    overdue: Long,
) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Metric("Новые сегодня", created, Res.drawable.ic_file, ClientColors.Blue)
        Metric("В очереди", queued, Res.drawable.ic_queue, ClientColors.Blue)
        Metric("До начала", firstReview, Res.drawable.ic_clock, Color(0xFF8873CB))
        Metric("До завершения", completion, Res.drawable.ic_ok, ClientColors.Green)
        Metric("Уточнения", requests, Res.drawable.ic_mail, ClientColors.Amber)
        Metric("Просрочены", overdue.toString(), Res.drawable.ic_alert, ClientColors.Red, highlight = overdue > 0)
    }
}

@Composable
private fun RowScope.Metric(label: String, value: String, icon: DrawableResource, color: Color, highlight: Boolean = false) {
    StaffCard(Modifier.weight(1f), padding = 14.dp, spacing = 8.dp) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            StaffIcon(icon, 17.dp, color)
            Text(label, color = ClientColors.Muted, style = MaterialTheme.typography.bodySmall, fontSize = 12.sp)
        }
        Text(value, style = MaterialTheme.typography.headlineSmall, fontSize = 24.sp, lineHeight = 30.sp,
            color = if (highlight) ClientColors.Red else ClientColors.Ink)
    }
}

@Composable
private fun QueueLoads(dashboard: DashboardDto, directionNames: Map<String, String>, modifier: Modifier) {
    val widths = listOf(170f, 85f, 75f, 104f, 134f)
    val peak = dashboard.queues.maxOfOrNull { it.queued }?.coerceAtLeast(1) ?: 1L
    StaffCard(modifier) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            OperatorTitle("Нагрузка по направлениям")
            Caption("На рассмотрении · ${dashboard.metrics.inReviewClaims}")
        }
        AdminTableRow(listOf("Направление", "В очереди", "Срочные", "Просрочены", "Дольше всех с"), widths, header = true)
        dashboard.queues.forEach { queue ->
            val name = directionNames[queue.directionCode] ?: queue.directionCode
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                AdminTableRow(listOf(
                    if (queue.overloadWarning) "$name · перегрузка" else name,
                    queue.queued.toString(), queue.queuedUrgent.toString(), queue.overdue.toString(),
                    queue.oldestQueuedAt.operatorDate(),
                ), widths, height = 40.dp)
                Box(Modifier.fillMaxWidth().height(5.dp).background(ClientColors.Field, RoundedCornerShape(4.dp))) {
                    Box(Modifier.fillMaxWidth((queue.queued.toFloat() / peak).coerceIn(0f, 1f))
                        .fillMaxHeight().background(if (queue.overloadWarning) ClientColors.Red else ClientColors.Blue,
                            RoundedCornerShape(4.dp)))
                }
            }
        }
        if (dashboard.queues.isEmpty()) Caption("Очередей пока нет")
    }
}

@Composable
private fun OperatorLoads(members: List<MemberLoad<*>>, onTeam: () -> Unit, modifier: Modifier) {
    StaffCard(modifier, spacing = 18.dp) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically) {
            OperatorTitle("Загрузка операторов")
            DashboardLink("Команда", onTeam)
        }
        if (members.isEmpty()) Caption("Активных операторов пока нет")
        members.forEach { member ->
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(11.dp)) {
                StaffAvatar(member.name, 35.dp)
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(member.name, Modifier.weight(1f), style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.SemiBold)
                        Caption("${member.active} / ${member.capacity}")
                    }
                    WorkloadBar(member)
                }
                Box(Modifier.width(68.dp), contentAlignment = Alignment.CenterEnd) {
                    Caption(if (member.free > 0) member.free.places() else member.statusLabel,
                        color = if (member.busy) ClientColors.Red else ClientColors.Muted)
                }
            }
        }
    }
}

private fun Double?.adminDuration(): String {
    val seconds = this?.roundToLong() ?: return "—"
    val minutes = seconds / 60
    return when {
        seconds < 60 -> "$seconds с"
        minutes < 60 -> "$minutes мин"
        else -> "${minutes / 60} ч ${minutes % 60} мин"
    }
}
