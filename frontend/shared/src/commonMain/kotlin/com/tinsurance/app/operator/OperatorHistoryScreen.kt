package com.tinsurance.app.operator

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tinsurance.app.staff.StaffBody
import com.tinsurance.app.staff.StaffCard
import com.tinsurance.app.staff.StaffIcon
import com.tinsurance.app.ui.*
import ru.tinsurance.api.operator.ClaimCard
import tinsurance.shared.generated.resources.*

@Composable
fun OperatorHistoryScreen(
    claim: OperatorClaim,
    events: List<OperatorEvent>,
    eventType: String = "ДТП",
    onBack: (() -> Unit)? = null,
    showClientEvents: Boolean = false,
    audit: (@Composable () -> Unit)? = null,
    card: ClaimCard? = null,
    onQueue: (() -> Unit)? = null,
    onMaterials: ((Int) -> Unit)? = null,
    onRequest: (() -> Unit)? = null,
    onComplete: (() -> Unit)? = null,
    actionPending: Boolean = false,
) {
    var tab by rememberSaveable(claim.number, showClientEvents) { mutableStateOf(0) }
    var expanded by remember(claim.number, events) { mutableStateOf<OperatorEvent?>(null) }
    val eventTabs = if (showClientEvents) listOf("Все события", "Для клиента")
        else listOf("Все события", "Изменения", "Уведомления")
    val tabs = if (audit == null) eventTabs else eventTabs + "Журнал операций"
    val showAudit = audit != null && tab == tabs.lastIndex
    val shown = remember(events, tab, showClientEvents) {
        when {
            showClientEvents && tab == 1 -> events.filter { it.visibleToClient }
            !showClientEvents && tab == 1 -> events.filterNot { it.notification }
            !showClientEvents && tab == 2 -> events.filter { it.notification }
            else -> events
        }
    }
    StaffBody {
        if (card == null && (showClientEvents || eventType != "ДТП")) {
            OperatorHeading("История обращения", "№ ${claim.number} · $eventType · ${claim.car} · ${claim.policy}") {
                if (onBack != null) CaseLink("К карточке", onBack, leading = Res.drawable.ic_left)
            }
        } else {
            OperatorCaseHeader(
                claim, card, CaseTab.History, onQueue = onQueue, onBack = onBack, onMaterials = onMaterials,
                onRequest = onRequest, onComplete = onComplete, actionPending = actionPending,
            )
        }
        StaffCard(padding = 0.dp, spacing = 0.dp) {
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 22.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                OperatorTitle("История обращения")
                Box(Modifier.width(418.dp)) {
                    SegmentedTabs(tabs, tab.coerceIn(tabs.indices)) { tab = it }
                }
            }
            if (!showAudit) {
                if (shown.isEmpty()) Caption("В этой категории пока нет событий", Modifier.padding(22.dp))
                val demoDay = if (card == null && !showClientEvents) "${claim.day} октября 2026" else ""
                shown.forEachIndexed { index, event ->
                    val date = event.time.substringBeforeLast(", ", demoDay)
                    val previous = shown.getOrNull(index - 1)?.time?.substringBeforeLast(", ", demoDay)
                    val next = shown.getOrNull(index + 1)?.time?.substringBeforeLast(", ", demoDay)
                    if (previous != date && date.isNotBlank()) {
                        Text(
                            date,
                            Modifier.fillMaxWidth().background(ClientColors.Field).padding(horizontal = 22.dp, vertical = 12.dp),
                            style = MaterialTheme.typography.labelLarge, fontSize = 13.sp, color = ClientColors.Muted,
                        )
                    }
                    TimelineEvent(event, previous == date, next == date, expanded == event) {
                        expanded = if (expanded == event) null else event
                    }
                    if (next == date) HorizontalDivider(color = ClientColors.Line)
                }
            }
        }
        if (showAudit) audit()
        else OperatorNotice("Внутренний журнал видят только сотрудники. Клиент получает только публичные события.")
    }
}

@Composable
private fun TimelineEvent(
    event: OperatorEvent,
    hasPrevious: Boolean,
    hasNext: Boolean,
    expanded: Boolean,
    onExpand: () -> Unit,
) {
    val clickable = if (event.correction == null) Modifier else Modifier.clickable(
        role = Role.Button, onClickLabel = if (expanded) "Скрыть исправление" else "Подробности исправления",
        onClick = onExpand,
    )
    val icon = when {
        event.notification -> Res.drawable.ic_bell
        event.correction != null || event.action.startsWith("Исправление") -> Res.drawable.ic_pen
        event.action == "Исполнитель" -> Res.drawable.ic_team
        event.action == "Результат модели" || event.action == "Повреждение" -> Res.drawable.ic_image
        event.action == "Статус" -> Res.drawable.ic_clock
        else -> Res.drawable.ic_file
    }
    val description = buildString {
        if (event.before.isNotBlank() && event.before != "—") append("${event.before} → ")
        append(event.after)
        if (event.comment.isNotBlank() && event.comment != event.after) append(". ${event.comment}")
    }
    Row(
        clickable.fillMaxWidth().padding(horizontal = 22.dp).heightIn(min = 76.dp)
            .drawBehind {
                val x = 102.dp.toPx()
                val start = if (hasPrevious) 0f else center.y
                val end = if (hasNext) size.height else center.y
                drawLine(ClientColors.Line, Offset(x, start), Offset(x, end), 2.dp.toPx())
            }.padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            event.time.substringAfterLast(", "), Modifier.width(82.dp),
            style = MaterialTheme.typography.labelLarge, color = ClientColors.Muted,
        )
        val edit = icon == Res.drawable.ic_pen
        Box(
            Modifier.size(40.dp).background(if (edit) ClientColors.GreenSoft else ClientColors.BlueSoft, CircleShape),
            contentAlignment = Alignment.Center,
        ) { StaffIcon(icon, 19.dp, if (edit) ClientColors.Green else ClientColors.Blue) }
        Spacer(Modifier.width(16.dp))
        Text(event.action, Modifier.weight(.38f).padding(end = 16.dp), style = MaterialTheme.typography.labelLarge)
        Text(
            description, Modifier.weight(.62f).padding(end = 18.dp),
            style = MaterialTheme.typography.bodyMedium, color = ClientColors.Muted, fontSize = 13.5.sp, lineHeight = 20.sp,
        )
        StaffIcon(Res.drawable.ic_profile, 17.dp, ClientColors.Muted)
        Text(
            event.author, Modifier.width(152.dp).padding(start = 8.dp),
            style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium,
        )
        if (event.correction != null) StaffIcon(if (expanded) Res.drawable.ic_down else Res.drawable.ic_chev, 18.dp, ClientColors.Muted)
        else Spacer(Modifier.width(18.dp))
    }
    if (expanded && event.correction != null) {
        Column(
            Modifier.fillMaxWidth().background(ClientColors.Field).padding(horizontal = 22.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                OperatorValue("Исходный результат", event.originalResult, Modifier.weight(1f))
                OperatorValue("Новый результат", event.correction.result, Modifier.weight(1f))
            }
            Caption("Причина: ${event.correction.reason}", color = ClientColors.Ink)
            Caption("Первоначальная запись сохранена в истории.")
        }
    }
}

// Табличная разметка отдельного журнала операций.
@Composable
internal fun HistoryRow(values: List<String>, header: Boolean = false, modifier: Modifier = Modifier) {
    Row(modifier.fillMaxWidth().heightIn(min = if (header) 32.dp else 50.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        values.zip(listOf(64f, 196f, 300f, 200f, 344f)).forEach { (value, weight) ->
            Caption(value, Modifier.weight(weight), if (header) ClientColors.Muted else ClientColors.Ink)
        }
    }
}
