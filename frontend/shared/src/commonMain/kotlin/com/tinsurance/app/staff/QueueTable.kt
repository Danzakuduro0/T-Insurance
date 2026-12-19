package com.tinsurance.app.staff

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tinsurance.app.operator.OperatorClaim
import com.tinsurance.app.operator.statusTone
import com.tinsurance.app.ui.ClientColors
import org.jetbrains.compose.resources.DrawableResource
import tinsurance.shared.generated.resources.*

internal data class QueueRow(
    val claim: OperatorClaim,
    val date: String,
    val event: String,
    val policy: String,
    val waiting: String,
    val overdue: Boolean,
    val direction: String? = null,
    val onOpen: (() -> Unit)? = null,
    val onTake: (() -> Unit)? = null,
    val onAssign: (() -> Unit)? = null,
)

@Composable
internal fun QueueTable(
    rows: List<QueueRow>,
    admin: Boolean,
    sort: Int,
    onSort: () -> Unit,
    pageOnly: Boolean,
    emptyMessage: String,
    emptyAction: String?,
    onEmptyAction: () -> Unit,
) {
    val sortLabel = if (pageOnly) "Сортировать по ожиданию на этой странице" else "Сортировать по ожиданию"
    Row(
        Modifier.fillMaxWidth().background(Color(0xFFF7F9FB)).heightIn(min = 44.dp).padding(horizontal = 22.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        listOf("Обращение", if (admin) "Клиент и договор" else "Событие и договор", "Статус", "Приоритет")
            .forEachIndexed { index, text ->
                QueueText(text, Modifier.weight(ColumnWidths[index]), muted = true, bold = true, size = 12.5f)
            }
        Row(
            Modifier.weight(ColumnWidths[4]).heightIn(min = 44.dp)
                .clickable(role = Role.Button, onClickLabel = sortLabel, onClick = onSort),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            QueueText("Ожидание", muted = true, bold = true, size = 12.5f)
            if (sort == 0) StaffIcon(Res.drawable.ic_sort, 16.dp, ClientColors.Muted)
            else QueueText(if (sort < 0) "↓" else "↑", color = ClientColors.Blue, bold = true)
        }
        QueueText("Исполнитель", Modifier.weight(ColumnWidths[5]), muted = true, bold = true, size = 12.5f)
        Spacer(Modifier.width(18.dp))
    }
    if (pageOnly && sort != 0) {
        QueueText("Сортировка по ожиданию на текущей странице", Modifier.padding(horizontal = 22.dp, vertical = 6.dp), muted = true)
    }
    if (rows.isEmpty()) {
        Column(
            Modifier.fillMaxWidth().heightIn(min = 220.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            QueueText(emptyMessage, muted = true)
            if (emptyAction != null) QueueLink(emptyAction, onEmptyAction)
        }
    }
    rows.forEachIndexed { index, row ->
        key(row.claim.number) {
            HorizontalDivider(color = ClientColors.Line)
            ClaimLine(row, index == 0)
        }
    }
}

private val ColumnWidths = listOf(14.5f, 21f, 21f, 14f, 13f, 16.5f)

@Composable
private fun ClaimLine(row: QueueRow, highlight: Boolean) {
    val claim = row.claim
    val accent = if (highlight) Modifier.background(Color(0xFFF6FAFF)).drawBehind {
        val x = 1.5.dp.toPx()
        drawLine(ClientColors.Blue, Offset(x, 0f), Offset(x, size.height), x * 2)
    } else Modifier
    val click = if (row.onOpen == null) Modifier else Modifier.clickable(
        role = Role.Button, onClickLabel = "Открыть ${claim.number}", onClick = row.onOpen,
    )
    Row(
        Modifier.fillMaxWidth().heightIn(min = 76.dp).then(accent).then(click)
            .padding(horizontal = 22.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.weight(ColumnWidths[0]).padding(end = 8.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
            QueueText(claim.number, bold = true, color = if (row.onOpen != null) ClientColors.Blue else ClientColors.Ink, size = 14f)
            QueueText(row.date, muted = true, size = 12f)
        }
        Column(Modifier.weight(ColumnWidths[1]).padding(end = 8.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
            QueueText(row.event, bold = true, size = 13.5f)
            QueueText(row.policy, muted = true, size = 12f)
        }
        Column(Modifier.weight(ColumnWidths[2]).padding(end = 6.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            StaffPill(claim.status, statusTone(claim.status))
            if (!row.direction.isNullOrBlank()) QueueText(row.direction, muted = true, size = 12f)
        }
        StaffPriority(claim.priority, Modifier.weight(ColumnWidths[3]).padding(end = 6.dp))
        Row(
            Modifier.weight(ColumnWidths[4]).padding(end = 6.dp)
                .semantics { if (row.overdue) stateDescription = "Просрочено" },
            horizontalArrangement = Arrangement.spacedBy(5.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (row.overdue) StaffIcon(Res.drawable.ic_clock, 15.dp, ClientColors.Red)
            QueueText(row.waiting, color = if (row.overdue) ClientColors.Red else ClientColors.Ink)
        }
        Column(Modifier.weight(ColumnWidths[5]).padding(end = 4.dp)) {
            if (claim.operator != null) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StaffAvatar(claim.operator)
                    QueueText(claim.operator, Modifier.weight(1f))
                }
            }
            when {
                row.onTake != null -> QueueLink("Взять в работу", row.onTake, filled = true)
                row.onAssign != null -> QueueLink(if (claim.operator == null) "Назначить" else "Переназначить", row.onAssign)
                claim.operator == null -> QueueText("Не назначен", muted = true)
                claim.status == "В работе у коллеги" -> QueueText("Только просмотр", muted = true, size = 12f)
            }
        }
        if (row.onOpen != null) StaffIcon(Res.drawable.ic_chev, 18.dp, Color(0xFF93A0B2))
        else Spacer(Modifier.width(18.dp))
    }
}

@Composable
internal fun StaffPriority(priority: String, modifier: Modifier = Modifier) {
    val level = when (priority) {
        "Высокий" -> 3
        "Повышенный" -> 2
        "Обычный" -> 1
        else -> 0
    }
    val color = when (level) {
        3 -> Color(0xFFEC5165)
        2 -> Color(0xFFF5A123)
        else -> Color(0xFF8594A5)
    }
    Row(modifier, horizontalArrangement = Arrangement.spacedBy(7.dp), verticalAlignment = Alignment.CenterVertically) {
        Row(Modifier.height(14.dp), horizontalArrangement = Arrangement.spacedBy(2.dp), verticalAlignment = Alignment.Bottom) {
            repeat(3) { i ->
                Spacer(Modifier.size(3.dp, (5 + i * 4).dp)
                    .background(if (i < level) color else ClientColors.Line, RoundedCornerShape(1.dp)))
            }
        }
        QueueText(priority)
    }
}

@Composable
internal fun QueueText(
    text: String,
    modifier: Modifier = Modifier,
    muted: Boolean = false,
    bold: Boolean = false,
    color: Color = if (muted) ClientColors.Muted else ClientColors.Ink,
    size: Float = 13f,
) {
    Text(
        text, modifier, style = MaterialTheme.typography.bodyMedium, color = color, fontSize = size.sp,
        fontWeight = if (bold) FontWeight.SemiBold else FontWeight.Normal, letterSpacing = (-0.15).sp,
        lineHeight = (size + 5).sp, maxLines = 2, overflow = TextOverflow.Ellipsis,
    )
}

@Composable
internal fun QueueLink(text: String, onClick: () -> Unit, filled: Boolean = false) {
    Box(
        Modifier.clip(RoundedCornerShape(10.dp))
            .background(if (filled) ClientColors.BlueSoft else Color.Transparent)
            .clickable(role = Role.Button, onClick = onClick)
            .heightIn(min = if (filled) 36.dp else 30.dp)
            .padding(horizontal = if (filled) 10.dp else 0.dp),
        contentAlignment = Alignment.Center,
    ) { QueueText(text, bold = true, color = ClientColors.Blue, size = 12.5f) }
}

@Composable
internal fun QueuePager(
    total: Long, offset: Long, limit: Int, visible: Int,
    onPrevious: () -> Unit, onNext: () -> Unit, onJump: ((Int) -> Unit)? = null,
) {
    val size = limit.coerceAtLeast(1)
    val current = offset / size + 1
    val last = (total - 1).coerceAtLeast(0) / size + 1
    val range = if (visible == 0) "0" else "${offset + 1}–${offset + visible}"
    Row(
        Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp),
    ) {
        QueueText("$range из $total", Modifier.weight(1f), muted = true)
        PageArrow(Res.drawable.ic_back, "Предыдущая страница", current > 1, onPrevious)
        if (onJump != null) {
            val pages = listOf(1L, 2L, 3L, current - 1, current, current + 1, last)
                .filter { it in 1L..last }.distinct().sorted()
            pages.forEachIndexed { index, page ->
                if (index > 0 && page > pages[index - 1] + 1) QueueText("…", muted = true)
                val selected = current == page
                Box(
                    Modifier.size(34.dp).clip(RoundedCornerShape(9.dp))
                        .background(if (selected) ClientColors.BlueSoft else Color.Transparent)
                        .clickable(role = Role.Button, onClickLabel = "Страница $page") { onJump(page.toInt() - 1) },
                    contentAlignment = Alignment.Center,
                ) { QueueText(page.toString(), bold = true, color = if (selected) ClientColors.Blue else ClientColors.Muted) }
            }
        } else QueueText("$current из $last", bold = true)
        PageArrow(Res.drawable.ic_chev, "Следующая страница", current < last, onNext)
    }
}

@Composable
private fun PageArrow(icon: DrawableResource, label: String, enabled: Boolean, onClick: () -> Unit) {
    Box(
        Modifier.size(34.dp).clip(RoundedCornerShape(9.dp))
            .clickable(enabled = enabled, role = Role.Button, onClickLabel = label, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) { StaffIcon(icon, 17.dp, if (enabled) ClientColors.Muted else Color(0xFFB8C2CE), label) }
}
