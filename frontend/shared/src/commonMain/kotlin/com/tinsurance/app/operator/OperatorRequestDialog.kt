package com.tinsurance.app.operator

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tinsurance.app.staff.*
import com.tinsurance.app.ui.*
import org.jetbrains.compose.resources.DrawableResource
import ru.tinsurance.api.operator.RequestMaterialsRequest
import tinsurance.shared.generated.resources.*

private const val DoorPhoto = "Новое фото передней левой двери"
private const val AccidentNotice = "Извещение о ДТП"

private fun demoMessage(client: String, photo: Boolean, notice: Boolean): String {
    val request = when {
        photo && notice -> "Пришлите крупное фото передней левой двери при дневном свете и все страницы извещения о ДТП."
        photo -> "Сфотографируйте переднюю левую дверь крупным планом при дневном свете и пришлите снимок."
        notice -> "Пришлите все страницы извещения о ДТП. Проверьте, что текст хорошо читается."
        else -> return ""
    }
    return "Здравствуйте, ${client.substringBefore(' ')}! $request"
}

@Composable
internal fun OperatorRequestDialog(claim: OperatorClaim, onDismiss: () -> Unit, onSend: (MaterialRequest) -> Unit) {
    var photo by rememberSaveable(claim.number) { mutableStateOf(true) }
    var notice by rememberSaveable(claim.number) { mutableStateOf(true) }
    // При изменении списка пересчитываем только поля, которые оператор ещё не редактировал.
    var customMessage by rememberSaveable(claim.number) { mutableStateOf<String?>(null) }
    var customReason by rememberSaveable(claim.number) { mutableStateOf<String?>(null) }
    val message = customMessage ?: demoMessage(claim.client, photo, notice)
    val reason = customReason ?: listOfNotNull(
        "На фото не видна глубина повреждения.".takeIf { photo },
        "Часть текста извещения не читается.".takeIf { notice },
    ).joinToString(" ")
    val request = MaterialRequest(photo, notice, message.trim(), reason.trim())
    RequestMaterialsLayout(
        claim, request.message, onDismiss, onSend = { onSend(request) },
        canSend = claim.editable && request.valid,
        preview = {
            if (photo) PreviewMaterial(Res.drawable.ic_image, DoorPhoto, "Крупным планом при дневном свете")
            if (notice) PreviewMaterial(Res.drawable.ic_file, AccidentNotice, "Все страницы с разборчивым текстом")
        },
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
            FormLabel("Какие материалы нужны")
            MaterialCheckbox(DoorPhoto, photo, claim.editable) { photo = it }
            MaterialCheckbox(AccidentNotice, notice, claim.editable) { notice = it }
            if (!photo && !notice) Caption("Выберите хотя бы один материал", color = ClientColors.Red)
        }
        OperatorTextArea(
            "Сообщение клиенту", message, { customMessage = it }, claim.editable,
            error = "Добавьте сообщение клиенту".takeIf { message.isBlank() },
        )
        OperatorTextArea(
            "Причина запроса", reason, { customReason = it }, claim.editable, privateField = true,
            error = "Укажите причину запроса".takeIf { reason.isBlank() },
        )
    }
}

@Composable
internal fun LiveOperatorRequestDialog(
    claim: OperatorClaim,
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
        claim, request.message, onDismiss, onSend = { onSend(request) }, submitting = submitting,
        canSend = editable && selected.isNotEmpty() && messageError == null,
        preview = {
            for (choice in selected) {
                val icon = when {
                    choice.item.fieldName != null -> Res.drawable.ic_pen
                    choice.item.documentType == "DAMAGE_PHOTO" || choice.item.fileId != null -> Res.drawable.ic_image
                    else -> Res.drawable.ic_file
                }
                PreviewMaterial(icon, choice.title, choice.item.comment)
            }
        },
    ) {
        MaterialChoices(if (replacementId == null) "Документы и фото" else "Замена фото", documents, selection, editable, select)
        MaterialChoices("Сведения об обращении", fields, selection, editable, select)
        if (selected.isEmpty()) Caption("Выберите хотя бы один пункт", color = ClientColors.Red)
        OperatorTextArea("Сообщение клиенту", message, { message = it }, editable, error = messageError)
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
    Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
        FormLabel(title)
        for (choice in choices) key(choice.key) {
            MaterialCheckbox(choice.title, choice.key in selection, enabled) { onSelect(choice.key, it) }
        }
    }
}

@Composable
private fun MaterialCheckbox(title: String, checked: Boolean, enabled: Boolean, onChange: (Boolean) -> Unit) {
    val shape = RoundedCornerShape(11.dp)
    val mark = RoundedCornerShape(6.dp)
    Row(
        Modifier.fillMaxWidth().heightIn(min = 47.dp).clip(shape)
            .background(if (checked) Color(0xFFF4F8FF) else Color.White)
            .border(1.dp, if (checked) Color(0xFFC4DCFF) else ClientColors.Line, shape)
            .toggleable(checked, enabled = enabled, role = Role.Checkbox, onValueChange = onChange)
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Box(
            Modifier.size(19.dp).then(
                if (checked) Modifier.background(ClientColors.Blue, mark)
                else Modifier.border(1.5.dp, Color(0xFFC9D3DF), mark)
            ),
            contentAlignment = Alignment.Center,
        ) {
            if (checked) StaffIcon(Res.drawable.ic_check, 15.dp, Color.White)
        }
        Text(title, style = MaterialTheme.typography.labelLarge, fontSize = 13.5.sp)
    }
}

@Composable
private fun RequestMaterialsLayout(
    claim: OperatorClaim,
    message: String,
    onDismiss: () -> Unit,
    onSend: () -> Unit,
    canSend: Boolean,
    submitting: Boolean = false,
    preview: @Composable ColumnScope.() -> Unit,
    form: @Composable ColumnScope.() -> Unit,
) {
    OperatorForm(
        title = "Запросить материалы",
        context = "${claim.number} · ${claim.client}",
        submitLabel = if (submitting) "Отправляем…" else "Отправить запрос",
        onSubmit = onSend,
        onDismiss = onDismiss,
        canSubmit = canSend,
        submitting = submitting,
        width = 968.dp,
        hint = "Статус изменится на «Нужно уточнение»",
    ) {
        BoxWithConstraints(Modifier.fillMaxWidth()) {
            if (maxWidth >= 740.dp) {
                Row(horizontalArrangement = Arrangement.spacedBy(30.dp)) {
                    Column(Modifier.weight(1.22f), verticalArrangement = Arrangement.spacedBy(21.dp), content = form)
                    RequestPreview(claim.number, message, Modifier.weight(1f), preview)
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                    form()
                    RequestPreview(claim.number, message, Modifier.fillMaxWidth(), preview)
                }
            }
        }
    }
}

@Composable
private fun RequestPreview(
    number: String,
    message: String,
    modifier: Modifier,
    materials: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier.background(ClientColors.Field, RoundedCornerShape(16.dp)).padding(horizontal = 20.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            StaffIcon(Res.drawable.ic_eye, 18.dp, ClientColors.Muted)
            Label("Клиент увидит", color = ClientColors.Muted)
        }
        StaffCard(padding = 18.dp, spacing = 13.dp) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(
                    Modifier.size(27.dp).background(ClientColors.Yellow, RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center,
                ) {
                    Text("Т", style = MaterialTheme.typography.titleMedium, fontSize = 17.sp)
                }
                Label("Страхование")
            }
            Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
                Text("Обращение № $number", style = MaterialTheme.typography.titleMedium, fontSize = 17.sp)
                StaffPill("Нужно уточнение", "amber")
            }
            if (message.isNotEmpty()) {
                Text(message, style = MaterialTheme.typography.bodySmall, fontSize = 13.sp, lineHeight = 20.sp)
            }
            HorizontalDivider(color = ClientColors.Line)
            materials()
        }
        Row(
            Modifier.align(Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            StaffIcon(Res.drawable.ic_bell, 15.dp, ClientColors.Muted)
            Caption("Уведомление в приложении", color = ClientColors.Muted)
        }
    }
}

@Composable
private fun PreviewMaterial(icon: DrawableResource, title: String, hint: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        StaffIconBox(icon, size = 34.dp)
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(title, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
            Caption(hint, color = ClientColors.Muted)
        }
    }
}
