package com.tinsurance.app.operator

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.dialog
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import com.tinsurance.app.staff.*
import com.tinsurance.app.ui.*
import org.jetbrains.compose.resources.DrawableResource
import tinsurance.shared.generated.resources.*

/** Закреплённые действия остаются доступны и при длинных списках материалов. */
@Composable
internal fun OperatorForm(
    title: String,
    context: String,
    submitLabel: String,
    onSubmit: () -> Unit,
    onDismiss: () -> Unit,
    canSubmit: Boolean,
    submitting: Boolean,
    width: Dp = 536.dp,
    sidePanel: Boolean = false,
    hint: String? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val dismiss = { if (!submitting) onDismiss() }
    Popup(onDismissRequest = dismiss, properties = PopupProperties(focusable = true)) {
        Box(
            Modifier.fillMaxSize().background(Color(0xFF17263B).copy(alpha = if (sidePanel) .23f else .35f))
                .windowInsetsPadding(WindowInsets.safeDrawing).imePadding()
                .padding(if (sidePanel) 0.dp else 16.dp),
            contentAlignment = if (sidePanel) Alignment.CenterEnd else Alignment.Center,
        ) {
            Box(Modifier.matchParentSize().pointerInput(dismiss) { detectTapGestures { dismiss() } })
            Surface(
                modifier = Modifier.widthIn(max = width).fillMaxWidth().semantics { dialog() },
                shape = if (sidePanel) RoundedCornerShape(topStart = 22.dp, bottomStart = 22.dp)
                    else RoundedCornerShape(22.dp),
                color = Color.White,
                contentColor = ClientColors.Ink,
                shadowElevation = 18.dp,
            ) {
                BoxWithConstraints {
                    val narrow = maxWidth < 460.dp
                    val hintBeside = hint != null && maxWidth >= 720.dp
                    val inset = if (narrow) 16.dp else 28.dp
                    val gap = if (maxHeight < 810.dp) 16.dp else 21.dp
                    Column {
                        Row(
                            Modifier.fillMaxWidth().padding(horizontal = inset, vertical = gap),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    title, Modifier.semantics { heading() },
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontSize = 24.sp, lineHeight = 32.sp, letterSpacing = (-.8).sp,
                                )
                                if (context.isNotBlank()) Caption(context, color = ClientColors.Muted)
                            }
                            Box(
                                Modifier.size(36.dp).clip(CircleShape).background(ClientColors.Field)
                                    .clickable(enabled = !submitting, role = Role.Button, onClick = dismiss),
                                contentAlignment = Alignment.Center,
                            ) { StaffIcon(Res.drawable.ic_close, 19.dp, ClientColors.Muted, "Закрыть") }
                        }
                        HorizontalDivider(color = ClientColors.Line)
                        Column(
                            Modifier.weight(1f, fill = sidePanel).fillMaxWidth().verticalScroll(rememberScrollState())
                                .padding(horizontal = inset, vertical = gap),
                            verticalArrangement = Arrangement.spacedBy(gap),
                            content = content,
                        )
                        HorizontalDivider(color = ClientColors.Line)
                        Column(
                            Modifier.fillMaxWidth().padding(horizontal = inset, vertical = gap),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            if (hint != null && !hintBeside) FormHint(hint)
                            Row(
                                Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                            ) {
                                if (hintBeside) FormHint(hint, Modifier.weight(1f))
                                StaffButton(
                                    "Отмена", dismiss,
                                    Modifier.width(if (narrow) 88.dp else 116.dp), enabled = !submitting,
                                )
                                StaffButton(
                                    submitLabel, onSubmit,
                                    if (hintBeside) Modifier.width(184.dp) else Modifier.weight(1f),
                                    primary = true, enabled = canSubmit && !submitting,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
internal fun FormHint(text: String, modifier: Modifier = Modifier, icon: DrawableResource = Res.drawable.ic_info) {
    Row(modifier, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        StaffIcon(icon, 18.dp, ClientColors.Muted)
        Text(text, color = ClientColors.Muted, style = MaterialTheme.typography.bodySmall, fontSize = 13.sp, lineHeight = 19.sp)
    }
}

@Composable
internal fun FormLabel(label: String, required: Boolean = false) {
    val text = buildAnnotatedString {
        append(label)
        if (required) withStyle(SpanStyle(color = ClientColors.Red)) { append(" *") }
    }
    Text(text, style = MaterialTheme.typography.labelLarge, fontSize = 13.5.sp, color = ClientColors.Ink)
}

@Composable
internal fun OperatorTextArea(
    label: String,
    value: String,
    onChange: (String) -> Unit,
    editable: Boolean,
    error: String? = null,
    privateField: Boolean = false,
) {
    var focused by remember { mutableStateOf(false) }
    val border = when {
        error != null -> ClientColors.Red
        focused -> ClientColors.Blue
        else -> Color(0xFFD9E1EB)
    }
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            FormLabel(label, required = true)
            if (privateField) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    StaffIcon(Res.drawable.ic_lock, 14.dp, ClientColors.Muted)
                    Caption("Только сотрудникам", color = ClientColors.Muted)
                }
            }
        }
        BasicTextField(
            value = value,
            onValueChange = onChange,
            readOnly = !editable,
            modifier = Modifier.fillMaxWidth()
                .heightIn(min = if (privateField) 76.dp else 95.dp, max = 165.dp)
                .border(1.dp, border, RoundedCornerShape(11.dp))
                .padding(horizontal = 14.dp, vertical = 12.dp)
                .onFocusChanged { focused = it.isFocused }
                .semantics { contentDescription = label },
            textStyle = MaterialTheme.typography.bodyMedium.copy(color = ClientColors.Ink, lineHeight = 21.sp),
            cursorBrush = SolidColor(ClientColors.Blue),
        )
        if (error != null) Caption(error, color = ClientColors.Red)
    }
}
