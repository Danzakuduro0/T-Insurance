package com.tinsurance.app.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.tinsurance.app.staff.StaffIcon
import com.tinsurance.app.ui.ClientColors
import ru.tinsurance.api.OperatorAvailability
import ru.tinsurance.api.operator.OperatorDto
import tinsurance.shared.generated.resources.*

/** Карточка нагрузки для обзора и выбора исполнителя. В API нет персональной длины очереди. */
internal data class MemberLoad<K>(
    val key: K,
    val name: String,
    val status: String,
    val onShift: Boolean,
    val directions: String,
    val active: Int,
    val capacity: Int,
    val queued: Int? = null,
) {
    val free get() = if (onShift) (capacity - active).coerceAtLeast(0) else 0
    val busy get() = onShift && free == 0
    val statusLabel get() = if (busy) "Занят" else status
    val statusTone get() = when {
        !onShift -> "neutral"
        busy -> "red"
        else -> "green"
    }
}

internal fun TeamOperator.workload() = MemberLoad(
    name, name, status, onDuty || status == "Занят", specialization, active, capacity, queued,
)

internal fun OperatorDto.workload(directionNames: Map<String, String>) = MemberLoad(
    id, fullName, availability.adminTitle(), availability == OperatorAvailability.ONLINE,
    directions.joinToString(", ") { directionNames[it] ?: it }.ifBlank { "Без специализации" },
    activeClaims, maxActiveClaims,
)

internal fun OperatorAvailability?.adminTitle(): String = when (this) {
    OperatorAvailability.ONLINE -> "На смене"
    OperatorAvailability.BREAK -> "Перерыв"
    OperatorAvailability.OFFLINE -> "Не на смене"
    null -> "Смена не указана"
}

internal fun Int.places(): String = when {
    this % 100 in 11..14 -> "$this мест"
    this % 10 == 1 -> "$this место"
    this % 10 in 2..4 -> "$this места"
    else -> "$this мест"
}

@Composable
internal fun WorkloadBar(member: MemberLoad<*>) {
    val fraction = (member.active.toFloat() / member.capacity.coerceAtLeast(1)).coerceIn(0f, 1f)
    val color = when {
        !member.onShift -> ClientColors.Muted
        member.busy -> Color(0xFFED5366)
        fraction >= 0.75f -> Color(0xFFFFC526)
        else -> Color(0xFF19AC7A)
    }
    Box(Modifier.fillMaxWidth().height(6.dp).background(Color(0xFFEBEFF5), CircleShape)) {
        Box(Modifier.fillMaxWidth(fraction).fillMaxHeight().background(color, CircleShape))
    }
}

@Composable
internal fun DashboardLink(text: String, onClick: () -> Unit) {
    Row(
        Modifier.clip(RoundedCornerShape(8.dp)).clickable(role = Role.Button, onClick = onClick)
            .heightIn(min = 32.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold,
            color = ClientColors.Blue)
        StaffIcon(Res.drawable.ic_arrow, 16.dp, ClientColors.Blue)
    }
}
