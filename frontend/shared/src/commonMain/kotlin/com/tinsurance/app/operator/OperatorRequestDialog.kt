package com.tinsurance.app.operator

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.tinsurance.app.ui.*
import ru.tinsurance.api.operator.RequestMaterialsRequest
import tinsurance.shared.generated.resources.*

@Composable
internal fun OperatorRequestDialog(claim: OperatorClaim, onDismiss: () -> Unit, onSend: (MaterialRequest) -> Unit) {
    var photo by rememberSaveable(claim.number) { mutableStateOf(true) }
    var notice by rememberSaveable(claim.number) { mutableStateOf(true) }
    var message by rememberSaveable(claim.number) {
        mutableStateOf("Здравствуйте, Анна! Пришлите, пожалуйста, фото двери при дневном свете и все страницы извещения о ДТП.")
    }
    var reason by rememberSaveable(claim.number) { mutableStateOf("Недостаточная освещённость фото, отсутствует извещение") }
    val request = MaterialRequest(photo, notice, message, reason)
    RequestMaterialsLayout(
        onDismiss = onDismiss, onSend = { onSend(request) }, canSend = claim.editable && request.valid,
        preview = {
            OperatorTitle(when {
                photo && notice -> "Добавьте два материала"
                photo || notice -> "Добавьте материал"
                else -> "Выберите материалы"
            })
            if (photo) InfoRow(Res.drawable.operator_camera, "Новое фото двери", "При дневном свете, крупным планом")
            if (notice) InfoRow(Res.drawable.operator_file, "Извещение о ДТП", "Все страницы, текст читается")
            OperatorNotice("Вы получите уведомление, когда клиент отправит материалы.")
        },
    ) {
        Label("Какие материалы запросить")
        InsuranceCheckbox("Новое фото передней левой двери", photo, Res.drawable.operator_check,
            enabled = claim.editable) { photo = it }
        InsuranceCheckbox("Извещение о ДТП", notice, Res.drawable.operator_check, enabled = claim.editable) { notice = it }
        Caption("Снимите дверь крупно при дневном свете. Загрузите все страницы извещения.")
        InsuranceField("Сообщение клиенту", message, { message = it }, multiline = true,
            error = "Добавьте сообщение клиенту".takeIf { message.isBlank() })
        InsuranceField("Причина запроса *", reason, { reason = it },
            error = "Укажите причину запроса".takeIf { reason.isBlank() })
        Caption("Уведомление внутри приложения")
        if (!photo && !notice) Caption("Выберите хотя бы один материал", color = InsuranceColors.Red)
    }
}

@Composable
internal fun LiveOperatorRequestDialog(
    claimId: Long,
    replacementId: Long?,
    choices: List<OperatorMaterialChoice>,
    onDismiss: () -> Unit,
    onSend: (RequestMaterialsRequest) -> Unit,
    submitting: Boolean,
    error: String?,
    allowed: Boolean,
) {
    var selection by rememberSaveable(claimId, replacementId) {
        val default = choices.firstOrNull { it.item.fileId != null || it.item.documentType == "DAMAGE_PHOTO" }
        mutableStateOf(listOfNotNull(default?.key))
    }
    var message by rememberSaveable(claimId, replacementId) { mutableStateOf("") }
    val selected = choices.filter { it.key in selection }
    val (documents, fields) = choices.partition { it.item.fieldName == null }
    val request = RequestMaterialsRequest(message.trim(), selected.map { it.item })
    val editable = allowed && !submitting
    val messageError = when {
        request.message.isEmpty() -> "Добавьте сообщение клиенту"
        request.message.length > 4000 -> "Не более 4000 символов"
        else -> null
    }
    val select: (String, Boolean) -> Unit = { key, checked ->
        selection = if (checked) selection + key else selection - key
    }

    RequestMaterialsLayout(
        onDismiss = onDismiss, onSend = { onSend(request) }, submitting = submitting,
        canSend = editable && selected.isNotEmpty() && messageError == null,
        preview = { SelectedMaterialsPreview(request.message, selected) },
    ) {
        MaterialChoices(if (replacementId == null) "Документы и фото" else "Замена фото", documents, selection, editable, select)
        MaterialChoices("Сведения об обращении", fields, selection, editable, select)
        if (selected.isEmpty()) Caption("Выберите хотя бы один пункт", color = InsuranceColors.Red)
        InsuranceField("Сообщение клиенту", message, { message = it }, multiline = true, readOnly = !editable, error = messageError)
        Caption("Уведомление внутри приложения")
        error?.let { OperatorNotice(it, warning = true) }
    }
}

@Composable
private fun MaterialChoices(
    title: String,
    choices: List<OperatorMaterialChoice>,
    selection: List<String>,
    enabled: Boolean,
    onSelect: (String, Boolean) -> Unit,
) {
    if (choices.isEmpty()) return
    Label(title)
    for (choice in choices) key(choice.key) {
        InsuranceCheckbox(choice.title, choice.key in selection, Res.drawable.operator_check, enabled = enabled) {
            onSelect(choice.key, it)
        }
    }
}

@Composable
private fun SelectedMaterialsPreview(message: String, selected: List<OperatorMaterialChoice>) {
    if (message.isNotBlank()) Caption(message)
    for (choice in selected) {
        val icon = when {
            choice.item.fieldName != null -> Res.drawable.operator_edit
            choice.item.documentType == "DAMAGE_PHOTO" -> Res.drawable.operator_camera
            else -> Res.drawable.operator_file
        }
        InfoRow(icon, choice.title, choice.item.comment)
    }
}

@Composable
private fun RequestMaterialsLayout(
    onDismiss: () -> Unit,
    onSend: () -> Unit,
    canSend: Boolean,
    submitting: Boolean = false,
    preview: @Composable ColumnScope.() -> Unit,
    form: @Composable ColumnScope.() -> Unit,
) {
    OperatorModal(onDismiss) {
        Box(Modifier.fillMaxSize().padding(16.dp).pointerInput(onDismiss) { detectTapGestures { onDismiss() } },
            contentAlignment = Alignment.Center) {
            Column(
                Modifier.widthIn(max = 900.dp).fillMaxWidth().heightIn(max = 700.dp).fillMaxHeight()
                    .background(Color.White, RoundedCornerShape(20.dp))
                    .pointerInput(Unit) { detectTapGestures {} }.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp),
            ) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text("Запросить материалы", Modifier.weight(1f), style = MaterialTheme.typography.headlineSmall)
                    OperatorIconButton(Res.drawable.operator_close, "Закрыть запрос", onDismiss)
                }
                Row(Modifier.weight(1f).verticalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                    Column(Modifier.weight(500f), verticalArrangement = Arrangement.spacedBy(12.dp), content = form)
                    InsuranceCard(Modifier.weight(328f), background = InsuranceColors.Field, border = null, padding = 16.dp, spacing = 16.dp) {
                        Label("Клиент увидит")
                        OperatorBadge("Нужно уточнение", Modifier.fillMaxWidth(), "warning")
                        preview()
                    }
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Spacer(Modifier.weight(1f))
                    Box(Modifier.width(180.dp)) {
                        InsuranceButton("Отмена", onDismiss, secondary = true, enabled = !submitting)
                    }
                    Box(Modifier.width(230.dp)) {
                        InsuranceButton(if (submitting) "Отправляем…" else "Отправить запрос", onSend, enabled = canSend)
                    }
                }
                Caption("Статус изменится на «Нужно уточнение»")
            }
        }
    }
}
