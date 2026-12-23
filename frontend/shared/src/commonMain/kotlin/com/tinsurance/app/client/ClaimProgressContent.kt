package com.tinsurance.app.client

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tinsurance.app.ui.*
import org.jetbrains.compose.resources.DrawableResource
import ru.tinsurance.api.ClaimStatus
import tinsurance.shared.generated.resources.*

@Composable
internal fun ClaimProgressContent(
    status: ClaimStatus,
    title: String,
    hint: String,
    subject: String,
    contract: String,
    events: List<TimelineItem>,
    fileCount: Int,
    onMaterials: () -> Unit,
    onDetails: () -> Unit,
) {
    val (background, accent) = statusColors(status)
    ClientCard(background = background, border = null) {
        Row(
            Modifier.fillMaxWidth().heightIn(min = 57.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Box(
                Modifier.size(44.dp).background(accent.copy(alpha = 0.09f), CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                ClientIcon(statusIcon(status), 24.dp, accent)
            }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(title, style = MaterialTheme.typography.titleMedium, color = accent)
                Text(hint, style = MaterialTheme.typography.bodySmall, fontSize = 13.5.sp, color = ClientColors.Muted)
            }
        }
    }
    if (subject.isNotBlank() || contract.isNotBlank()) {
        ClientCard {
            Row(
                Modifier.fillMaxWidth().heightIn(min = 44.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                ClientIcon(Res.drawable.ic_car, 26.dp)
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    if (subject.isNotBlank()) Label(subject)
                    if (contract.isNotBlank()) Caption(contract)
                }
            }
        }
    }
    if (events.isNotEmpty()) ProgressTimeline(events)
    Column {
        DetailLink(Res.drawable.ic_file, "Материалы · ${filesCount(fileCount)}", onMaterials)
        HorizontalDivider(Modifier.padding(start = 38.dp), color = ClientColors.Line)
        DetailLink(Res.drawable.ic_info, "Сведения об обращении", onDetails)
    }
}

@Composable
private fun DetailLink(image: DrawableResource, title: String, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().heightIn(min = 48.dp)
            .clickable(role = Role.Button, onClick = onClick).padding(horizontal = 4.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        ClientIcon(image, 22.dp)
        Label(title, Modifier.weight(1f))
        ClientIcon(Res.drawable.ic_chev, 18.dp, ClientColors.Muted)
    }
}

private val TimelineItem.day: String?
    get() = time?.substringBeforeLast(", ", "")?.takeIf { it.isNotBlank() }

@Composable
private fun ProgressTimeline(events: List<TimelineItem>) {
    val days = events.mapNotNull { it.day }.distinct()
    ClientCard(spacing = 10.dp) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Ход обработки", modifier = Modifier.weight(1f), style = MaterialTheme.typography.titleMedium)
            days.singleOrNull()?.let { Caption(it) }
        }
        Column {
            events.forEachIndexed { index, event ->
                ProgressStep(
                    event = event,
                    date = event.day?.takeIf { days.size > 1 && it != events.getOrNull(index - 1)?.day },
                    first = index == 0,
                    last = index == events.lastIndex,
                )
            }
        }
    }
}

@Composable
private fun ProgressStep(event: TimelineItem, date: String?, first: Boolean, last: Boolean) {
    val current = event.status == "current"
    val (accent, icon) = when (event.status) {
        "current" -> ClientColors.Blue to Res.drawable.ic_clock
        "waiting" -> ClientColors.Muted to Res.drawable.ic_clock
        "request" -> ClientColors.Amber to Res.drawable.ic_alert
        else -> ClientColors.Green to Res.drawable.ic_check
    }
    Row(
        Modifier.fillMaxWidth().heightIn(min = 41.dp)
            .semantics(mergeDescendants = true) {
                stateDescription = when (event.status) {
                    "current" -> "Текущий этап"
                    "waiting" -> "Предстоит"
                    "request" -> "Запрос материалов"
                    else -> "Выполнено"
                }
            }
            .drawBehind {
                val x = 11.dp.toPx()
                val start = if (first) center.y else 0f
                val end = if (last) center.y else size.height
                drawLine(ClientColors.Line, Offset(x, start), Offset(x, end), strokeWidth = 1.5.dp.toPx())
            }.padding(vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(11.dp),
    ) {
        Box(
            Modifier.size(22.dp).background(Color.White, CircleShape)
                .background(accent.copy(alpha = 0.10f), CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            ClientIcon(icon, 15.dp, accent)
        }
        Column(Modifier.weight(1f)) {
            if (date != null) Caption(date)
            Text(
                event.title,
                style = MaterialTheme.typography.bodySmall,
                color = if (current || event.status == "waiting") accent else ClientColors.Ink,
                fontWeight = if (current) FontWeight.SemiBold else FontWeight.Normal,
            )
        }
        event.time?.let { time ->
            Text(
                time.substringAfterLast(", "),
                style = MaterialTheme.typography.bodySmall,
                fontSize = 12.sp,
                color = ClientColors.Muted,
            )
        }
    }
}
