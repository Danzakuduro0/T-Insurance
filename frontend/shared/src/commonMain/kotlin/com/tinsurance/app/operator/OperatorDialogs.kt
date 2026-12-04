package com.tinsurance.app.operator

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.dialog
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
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
    var reason by rememberSaveable(claim.number, photo) { mutableStateOf(current?.reason ?: DefaultCorrectionReason) }
    val result = chosenResult ?: current?.result ?: "Вмятина"
    val direction = chosenDirection ?: current?.direction ?: claim.direction
    val priority = chosenPriority ?: current?.priority ?: claim.priority
    val editable = allowed && !submitting
    val correction = PhotoCorrection(result, direction, priority, reason)
    val canSave = if (live == null) reason.isNotBlank() && result.isNotBlank() else live.overrides(correction).isNotEmpty()
    OperatorModal(onDismiss) {
        Box(Modifier.fillMaxSize().pointerInput(onDismiss) { detectTapGestures { onDismiss() } }, contentAlignment = Alignment.CenterEnd) {
            Column(
                Modifier.widthIn(max = 480.dp).fillMaxWidth().fillMaxHeight().background(Color.White)
                    .pointerInput(Unit) { detectTapGestures {} }.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Column(Modifier.weight(1f).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Text("Исправить результат", style = MaterialTheme.typography.headlineSmall)
                    Caption(if (live == null) "${claim.number} · Фото ${photo + 1}" else "${claim.number} · Решение по обращению")
                    InsuranceCard(background = InsuranceColors.Field, border = null, padding = 16.dp, spacing = 8.dp) {
                        if (live == null) {
                            Caption("Автоматический результат")
                            Label(if (photo == 2) "Анализ пока недоступен" else "Царапина · уверенность 64%")
                            Caption(if (photo == 2) "Исходный файл сохранён без результата анализа" else "Определено моделью 17.10.2026 в 10:14")
                        } else {
                            Caption("Текущее решение")
                            Label(live.current.result.ifBlank { "Повреждение не определено" })
                            live.currentDamage?.confidence?.let { Caption("Уверенность модели ${(it * 100).toInt()}%") }
                        }
                    }
                    val results = live?.damageTypes?.keys?.toList() ?: listOf("Царапина", "Вмятина", "Трещина", "Скол", "Нет повреждения")
                    OperatorSelect(result, "Результат специалиста", results,
                        { chosenResult = it.takeUnless { option -> option == current?.result } },
                        Modifier.fillMaxWidth(), allowAll = false, label = "Результат специалиста *", enabled = editable)
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        val directionChoices = live?.directionCodes?.keys?.toList() ?: listOf("Ручная проверка", "Ремонт", "Оценка ущерба")
                        OperatorSelect(direction, "Направление", directionChoices,
                            { chosenDirection = it.takeUnless { option -> option == current?.direction } },
                            Modifier.weight(1f), allowAll = false, label = "Направление", enabled = editable)
                        OperatorSelect(priority, "Приоритет", listOf("Обычный", "Повышенный", "Высокий"),
                            { chosenPriority = it.takeUnless { option -> option == current?.priority } },
                            Modifier.weight(1f), allowAll = false, label = "Приоритет", enabled = editable)
                    }
                    InsuranceField("Причина изменения *", reason, { reason = it }, multiline = true,
                        inputMinHeight = 104.dp, readOnly = submitting,
                        error = if (reason.isBlank()) "Укажите причину изменения" else null)
                    Caption("Сравнение результатов")
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        val before = current?.result.orEmpty().ifBlank { if (live != null || photo == 2) "Не определено" else "Царапина" }
                        OperatorBadge(before, Modifier.weight(185f))
                        InsuranceIcon(Res.drawable.operator_arrow, 24.dp)
                        OperatorBadge(result.ifBlank { "Не определено" }, Modifier.weight(199f), "warning")
                    }
                    OperatorNotice("Исходный результат сохранится в истории вместе с автором и причиной.")
                    error?.let { OperatorNotice(it, warning = true) }
                    if (onConfirm != null) {
                        TextButton(onClick = onConfirm, enabled = allowed && !submitting) {
                            Text("Подтвердить текущие решения")
                        }
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Box(Modifier.weight(144f)) { InsuranceButton("Отмена", onDismiss, secondary = true, enabled = !submitting) }
                    Box(Modifier.weight(276f)) {
                        val label = if (submitting) "Сохраняем…" else "Сохранить исправление"
                        InsuranceButton(label, { onSave(correction) }, enabled = allowed && !submitting && canSave)
                    }
                }
            }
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
