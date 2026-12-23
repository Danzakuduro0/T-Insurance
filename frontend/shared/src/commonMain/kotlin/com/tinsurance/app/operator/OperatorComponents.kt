package com.tinsurance.app.operator

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.tinsurance.app.staff.StaffIcon
import com.tinsurance.app.staff.StaffPill
import com.tinsurance.app.ui.*
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import tinsurance.shared.generated.resources.*

internal val OperatorBackground = Color(0xFFF4F6F9)
internal val OperatorSelected = Color(0xFFFFF4B0)

@Composable
internal fun OperatorHeading(
    title: String,
    subtitle: String? = null,
    actions: @Composable RowScope.() -> Unit = {},
) {
    Row(Modifier.fillMaxWidth().heightIn(min = 46.dp), horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(title, Modifier.semantics { heading() }, style = MaterialTheme.typography.headlineSmall)
            if (subtitle != null) Caption(subtitle)
        }
        actions()
    }
}

@Composable
internal fun OperatorTitle(text: String) {
    Text(text, Modifier.semantics { heading() }, style = MaterialTheme.typography.titleMedium)
}

@Composable
internal fun OperatorValue(label: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Caption(label)
        Text(value, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
internal fun OperatorSelect(
    value: String,
    placeholder: String,
    options: List<String>,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier,
    allowAll: Boolean = true,
    label: String? = null,
    height: Dp = 44.dp,
    enabled: Boolean = true,
) {
    var expanded by remember { mutableStateOf(false) }
    Column(modifier, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        if (label != null) Caption(label)
        Box {
            val shape = RoundedCornerShape(10.dp)
            Row(
                Modifier.fillMaxWidth().height(height).clip(shape)
                    .background(if (enabled) Color.White else ClientColors.Field)
                    .border(1.dp, if (expanded) ClientColors.Blue else ClientColors.Line, shape)
                    .clickable(enabled = enabled, role = Role.Button, onClickLabel = label ?: placeholder) { expanded = true }
                    .padding(horizontal = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    value.ifEmpty { placeholder }, Modifier.weight(1f),
                    style = if (height < 42.dp) MaterialTheme.typography.bodySmall else MaterialTheme.typography.bodyMedium,
                    color = if (enabled) ClientColors.Ink else ClientColors.Muted,
                    maxLines = 1, overflow = TextOverflow.Ellipsis,
                )
                StaffIcon(Res.drawable.ic_down, 16.dp, ClientColors.Muted)
            }
            DropdownMenu(expanded && enabled, onDismissRequest = { expanded = false }) {
                if (allowAll) DropdownMenuItem(
                    text = { Text("Все · $placeholder") }, onClick = { onSelect(""); expanded = false },
                )
                options.distinct().forEach { option ->
                    DropdownMenuItem(text = { Text(option) }, onClick = { onSelect(option); expanded = false })
                }
            }
        }
    }
}

@Composable
internal fun OperatorBadge(text: String, modifier: Modifier = Modifier, tone: String = "neutral") {
    StaffPill(text, tone, modifier)
}

internal fun statusTone(status: String) = when (status) {
    "На рассмотрении", "В работе у коллеги", "Назначен специалист", "Подано" -> "info"
    "Проверка материалов" -> "violet"
    "Нужно уточнение" -> "warning"
    "Обработка завершена" -> "success"
    "Просрочено", "Отклонён" -> "red"
    else -> "neutral"
}

@Composable
internal fun OperatorPhoto(modifier: Modifier, image: DrawableResource = Res.drawable.operator_photo_door) {
    Image(
        painterResource(image),
        "Фото повреждения передней левой двери",
        modifier.clip(RoundedCornerShape(12.dp)), contentScale = ContentScale.Crop,
    )
}

@Composable
internal fun OperatorNotice(text: String, warning: Boolean = false) {
    val color = if (warning) ClientColors.Amber else ClientColors.Blue
    val background = if (warning) ClientColors.AmberSoft else ClientColors.BlueSoft
    Row(
        Modifier.fillMaxWidth().background(background, RoundedCornerShape(12.dp))
            .padding(horizontal = 16.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        StaffIcon(if (warning) Res.drawable.ic_alert else Res.drawable.ic_info, 18.dp, color)
        Caption(text, Modifier.weight(1f), color)
    }
}

@Composable
internal fun OperatorRule() {
    Box(Modifier.fillMaxWidth().height(1.dp).background(ClientColors.Line))
}
