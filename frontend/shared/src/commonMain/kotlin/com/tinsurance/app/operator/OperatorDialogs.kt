package com.tinsurance.app.operator

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.dialog
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import com.tinsurance.app.staff.*
import com.tinsurance.app.ui.*
import tinsurance.shared.generated.resources.*

@Composable
internal fun OperatorCorrectionDialog(
    claim: OperatorClaim,
    photo: Int,
    current: PhotoCorrection?,
    onDismiss: () -> Unit,
    onSave: (PhotoCorrection) -> Unit,
    live: OperatorDecisionOptions? = null,
    submitting: Boolean = false,
    error: String? = null,
    allowed: Boolean = claim.editable,
    onConfirm: (() -> Unit)? = null,
) {
    var chosenResult by rememberSaveable(claim.number, photo) { mutableStateOf<String?>(null) }
    var chosenDirection by rememberSaveable(claim.number, photo) { mutableStateOf<String?>(null) }
    var chosenPriority by rememberSaveable(claim.number, photo) { mutableStateOf<String?>(null) }
    var reason by rememberSaveable(claim.number, photo) {
        mutableStateOf(current?.reason ?: if (live == null) DefaultCorrectionReason else "")
    }
    val before = current?.result ?: if (live == null && photo != 2) "Царапина" else ""
    val result = chosenResult ?: current?.result ?: if (live == null) "Вмятина" else ""
    val direction = chosenDirection ?: current?.direction ?: claim.direction
    val priority = chosenPriority ?: current?.priority ?: claim.priority
    val editable = allowed && !submitting
    val correction = PhotoCorrection(result, direction, priority, reason.trim())
    val canSave = if (live == null) {
        val changed = result != before || direction != claim.direction || priority != claim.priority
        changed && reason.isNotBlank() && result.isNotBlank()
    } else {
        live.overrides(correction).isNotEmpty()
    }
    OperatorForm(
        title = "Исправить результат",
        context = if (live == null) "${claim.number} · Фото ${photo + 1}" else "${claim.number} · Решение по обращению",
        submitLabel = if (submitting) "Сохраняем…" else "Сохранить исправление",
        onSubmit = { onSave(correction) },
        onDismiss = onDismiss,
        canSubmit = allowed && canSave,
        submitting = submitting,
        sidePanel = true,
        width = 488.dp,
    ) {
        CorrectionSource(photo, live)
        val results = live?.damageTypes?.keys?.toList()
            ?: listOf("Царапина", "Вмятина", "Трещина", "Скол", "Нет повреждения")
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            FormLabel("Результат специалиста", required = true)
            OperatorSelect(
                result, "Результат специалиста", results,
                { chosenResult = it.takeUnless { option -> option == current?.result } },
                Modifier.fillMaxWidth(), allowAll = false, height = 46.dp, enabled = editable,
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            val directionChoices = live?.directionCodes?.keys?.toList()
                ?: listOf("Ручная проверка", "Проверка комплекта", "Ремонт", "Оценка ущерба")
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                FormLabel("Направление")
                OperatorSelect(
                    direction, "Направление", directionChoices,
                    { chosenDirection = it.takeUnless { option -> option == current?.direction } },
                    allowAll = false, height = 46.dp, enabled = editable && directionChoices.isNotEmpty(),
                )
            }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                FormLabel("Приоритет")
                OperatorSelect(
                    priority, "Приоритет", listOf("Обычный", "Повышенный", "Высокий"),
                    { chosenPriority = it.takeUnless { option -> option == current?.priority } },
                    allowAll = false, height = 46.dp, enabled = editable,
                )
            }
        }
        OperatorTextArea(
            "Причина изменения", reason, { reason = it }, editable,
            error = "Укажите причину изменения".takeIf { reason.isBlank() },
        )
        val oldDirection = current?.direction ?: claim.direction
        val oldPriority = current?.priority ?: claim.priority
        if (result != before || (oldDirection == direction && oldPriority == priority)) {
            ComparisonRow(before.ifBlank { "Не определено" }, result.ifBlank { "Не определено" })
        }
        if (direction != oldDirection) ComparisonRow(oldDirection.ifBlank { "Не задано" }, direction)
        if (priority != oldPriority) ComparisonRow(oldPriority.ifBlank { "Не задан" }, priority)
        FormHint("Исходный результат, автор и причина изменения останутся в истории обращения.", icon = Res.drawable.ic_history)
        error?.let { OperatorNotice(it, warning = true) }
        if (onConfirm != null) {
            TextButton(onClick = onConfirm, enabled = editable) { Text("Подтвердить текущие решения") }
        }
    }
}

@Composable
private fun CorrectionSource(photo: Int, live: OperatorDecisionOptions?) {
    Row(
        Modifier.fillMaxWidth().background(ClientColors.Field, RoundedCornerShape(15.dp)).padding(14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        if (live == null) {
            OperatorPhoto(
                Modifier.size(103.dp, 76.dp),
                image = if (photo == 2) Res.drawable.operator_photo_dark else Res.drawable.operator_photo_door,
            )
        } else {
            StaffIconBox(Res.drawable.ic_file)
        }
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Caption(if (live == null) "Результат модели" else "Текущее решение", color = ClientColors.Muted)
            val title = if (live != null) live.current.result.ifBlank { "Повреждение не определено" }
                else if (photo == 2) "Анализ недоступен" else "Царапина"
            Text(title, style = MaterialTheme.typography.titleMedium, fontSize = 17.sp)
            if (live != null) {
                live.currentDamage?.confidence?.let { Caption("Уверенность модели ${(it * 100).toInt()}%") }
            } else {
                Caption(if (photo == 2) "Проверьте снимок вручную" else "Уверенность 64% · порог 75%")
            }
        }
    }
}

@Composable
private fun ComparisonRow(before: String, after: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        val shape = RoundedCornerShape(13.dp)
        Column(
            Modifier.weight(1f).border(1.dp, ClientColors.Line, shape).padding(horizontal = 16.dp, vertical = 13.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Caption("Было", color = ClientColors.Muted)
            Label(before, color = ClientColors.Ink)
        }
        StaffIcon(Res.drawable.ic_arrow, 21.dp, Color(0xFF93A0B2))
        Column(
            Modifier.weight(1f).background(ClientColors.BlueSoft, shape).padding(horizontal = 16.dp, vertical = 13.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Caption("Станет", color = ClientColors.Blue)
            Label(after, color = ClientColors.Blue)
        }
    }
}

@Composable
internal fun OperatorModal(onDismiss: () -> Unit, content: @Composable () -> Unit) {
    Popup(onDismissRequest = onDismiss, properties = PopupProperties(focusable = true)) {
        Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = .28f)).semantics { dialog() }) {
            content()
        }
    }
}
