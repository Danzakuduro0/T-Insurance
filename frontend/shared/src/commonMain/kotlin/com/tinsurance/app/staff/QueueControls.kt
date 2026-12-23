package com.tinsurance.app.staff

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tinsurance.app.operator.OperatorSelect
import com.tinsurance.app.operator.operatorDate
import com.tinsurance.app.ui.ClientColors
import kotlin.time.Instant
import org.jetbrains.compose.resources.DrawableResource
import tinsurance.shared.generated.resources.*

@Composable
internal fun QueueHeading(
    mine: Boolean,
    updated: Instant?,
    onRefresh: () -> Unit,
    onDistribute: (() -> Unit)?,
    onTakeNext: (() -> Unit)?,
) {
    Row(
        Modifier.fillMaxWidth().heightIn(min = 46.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            if (mine) "Мои обращения" else "Очередь обращений",
            Modifier.weight(1f).semantics { heading() },
            style = MaterialTheme.typography.headlineSmall, fontSize = 29.sp, lineHeight = 35.sp,
            letterSpacing = (-1).sp, color = ClientColors.Ink,
        )
        if (updated != null) {
            val time = updated.toString().operatorDate().substringAfter(", ")
            QueueText("Обновлено в $time", muted = true)
        }
        Box(
            Modifier.size(36.dp).clip(RoundedCornerShape(10.dp))
                .clickable(role = Role.Button, onClickLabel = "Обновить", onClick = onRefresh),
            contentAlignment = Alignment.Center,
        ) { StaffIcon(Res.drawable.ic_refresh, 19.dp, ClientColors.Muted, "Обновить") }
        if (onDistribute != null) {
            StaffButton("Распределить обращения", onDistribute, primary = true, icon = Res.drawable.ic_team)
        } else if (onTakeNext != null) {
            StaffButton("Взять следующее", onTakeNext, primary = true, icon = Res.drawable.ic_arrow)
        }
    }
}

internal data class QueueMetric(val title: String, val value: Number?, val icon: DrawableResource, val onClick: (() -> Unit)? = null)

@Composable
internal fun QueueMetrics(metrics: List<QueueMetric>, demo: Boolean) {
    Row(Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        metrics.forEachIndexed { index, item ->
            val tone = when (index) { 0 -> "blue"; 1 -> "amber"; else -> "green" }
            val click = if (item.onClick == null) Modifier else Modifier.clickable(role = Role.Button, onClick = item.onClick)
            StaffCard(modifier = Modifier.weight(1f), padding = 0.dp) {
                Row(
                    Modifier.fillMaxWidth().heightIn(min = 106.dp).then(click).padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    StaffIconBox(item.icon, tone, 46.dp)
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        QueueText(item.title, muted = true)
                        Text(
                            item.value?.toString() ?: "—", style = MaterialTheme.typography.headlineSmall,
                            fontSize = 31.sp, lineHeight = 35.sp, letterSpacing = (-1).sp,
                        )
                    }
                    if (demo) DemoSparkline(index, Modifier.align(Alignment.Bottom).padding(bottom = 20.dp))
                }
            }
        }
    }
}

private val demoCurves = listOf(
    listOf(9, 16, 13, 24, 21, 29, 24, 36),
    listOf(15, 12, 19, 14, 25, 22, 33, 29),
    listOf(9, 15, 14, 23, 16, 27, 25, 34),
)

@Composable
private fun DemoSparkline(index: Int, modifier: Modifier) {
    val samples = demoCurves[index]
    val color = when (index) { 0 -> Color(0xFF3383ED); 1 -> Color(0xFFF59D22); else -> Color(0xFF19AE7A) }
    Canvas(modifier.width(92.dp).height(38.dp)) {
        val step = (size.width - 6.dp.toPx()) / samples.lastIndex
        fun y(i: Int) = (42 - samples[i]) * size.height / 46f
        val path = Path().apply {
            moveTo(0f, y(0))
            for (i in 1..samples.lastIndex) {
                cubicTo((i - .54f) * step, y(i - 1), (i - .46f) * step, y(i), i * step, y(i))
            }
        }
        val end = Offset(samples.lastIndex * step, y(samples.lastIndex))
        drawPath(path, color, style = Stroke(width = 1.8.dp.toPx()))
        path.lineTo(end.x, size.height)
        path.lineTo(0f, size.height)
        path.close()
        drawPath(path, Brush.verticalGradient(listOf(color.copy(alpha = .21f), color.copy(alpha = .01f))))
        drawCircle(Color.White, 4.dp.toPx(), end)
        drawCircle(color, 2.8.dp.toPx(), end)
    }
}

internal data class QueueTab(val label: String, val count: Int? = null)
internal data class QueueSelect(val value: String, val options: List<String>, val onSelect: (String) -> Unit)

@Composable
internal fun QueueFilters(
    tabs: List<QueueTab>,
    selected: Int,
    onTab: (Int) -> Unit,
    status: QueueSelect,
    priority: QueueSelect,
    extraActive: Boolean,
    onReset: () -> Unit,
    extras: @Composable RowScope.() -> Unit,
) {
    var expanded by rememberSaveable { mutableStateOf(false) }
    Row(
        Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(Modifier.selectableGroup(), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
            tabs.forEachIndexed { index, tab ->
                val active = index == selected
                val color = if (active) ClientColors.Blue else ClientColors.Muted
                Row(
                    Modifier.clip(RoundedCornerShape(10.dp))
                        .background(if (active) ClientColors.BlueSoft else Color.Transparent)
                        .selectable(active, role = Role.Tab) { onTab(index) }
                        .heightIn(min = 38.dp).padding(horizontal = 11.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    QueueText(tab.label, color = color, bold = true)
                    if (tab.count != null) {
                        val badge = if (active) Color(0xFFD6E7FF) else Color(0xFFEDF0F5)
                        QueueText(tab.count.toString(), Modifier.background(badge, RoundedCornerShape(6.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp), color = color, bold = true, size = 11.5f)
                    }
                }
            }
        }
        Spacer(Modifier.weight(1f))
        OperatorSelect(status.value, "Статус", status.options, status.onSelect,
            Modifier.width(if (status.value.isEmpty()) 106.dp else 167.dp), height = 38.dp)
        OperatorSelect(priority.value, "Приоритет", priority.options, priority.onSelect,
            Modifier.width(if (priority.value.isEmpty()) 128.dp else 157.dp), height = 38.dp)
        val shape = RoundedCornerShape(10.dp)
        val active = expanded || extraActive
        val color = if (active) ClientColors.Blue else ClientColors.Ink
        Row(
            Modifier.heightIn(min = 38.dp).clip(shape).background(if (active) ClientColors.BlueSoft else Color.White)
                .border(1.dp, if (active) ClientColors.BlueSoft else ClientColors.Line, shape)
                .clickable(role = Role.Button) { expanded = !expanded }.padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            StaffIcon(Res.drawable.ic_settings, 18.dp, color)
            QueueText(if (extraActive) "Фильтры •" else "Фильтры", bold = true, color = color)
        }
    }
    if (expanded) {
        Row(
            Modifier.fillMaxWidth().padding(start = 18.dp, end = 18.dp, bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            extras()
            QueueLink("Сбросить", onReset)
        }
    }
}
