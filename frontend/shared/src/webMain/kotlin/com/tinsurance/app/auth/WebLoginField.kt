package com.tinsurance.app.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.error as fieldError
import androidx.compose.ui.semantics.password
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tinsurance.app.ui.ClientColors
import com.tinsurance.app.ui.ClientIcon
import tinsurance.shared.generated.resources.*

@Composable
internal fun WebLoginField(
    label: String,
    value: String,
    onChange: (String) -> Unit,
    placeholder: String,
    keyboard: KeyboardType,
    enabled: Boolean,
    compact: Boolean,
    error: String?,
    onSubmit: () -> Unit,
) {
    val isPassword = keyboard == KeyboardType.Password
    var revealed by remember(enabled, keyboard) { mutableStateOf(false) }
    var focused by remember { mutableStateOf(false) }
    val mask = isPassword && !revealed
    val icon = when (keyboard) {
        KeyboardType.Phone -> Res.drawable.ic_phone
        KeyboardType.Email -> Res.drawable.ic_mail
        else -> Res.drawable.ic_lock
    }
    val shape = RoundedCornerShape(13.dp)
    val (background, border, tint) = when {
        error != null -> Triple(Color(0xFFFFF9FA), Color(0xFFED7D8C), Color(0xFFC82F45))
        focused -> Triple(Color.White, Color(0xFF3684F2), ClientColors.Blue)
        else -> Triple(ClientColors.Field, Color(0xFFE9EDF2), Color(0xFF768193))
    }
    val textStyle = MaterialTheme.typography.bodyMedium.copy(
        color = ClientColors.Ink, fontSize = 16.sp, lineHeight = 22.sp,
    )
    Column(Modifier.fillMaxWidth()) {
        Text(label, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        BasicTextField(
            value = value,
            onValueChange = onChange,
            enabled = enabled,
            modifier = Modifier.fillMaxWidth()
                .onFocusChanged { focused = it.isFocused }
                .semantics {
                    contentDescription = label
                    if (isPassword) password()
                    if (error != null) fieldError(error)
                },
            singleLine = true,
            textStyle = if (mask) textStyle.copy(letterSpacing = 2.sp) else textStyle,
            cursorBrush = SolidColor(ClientColors.Blue),
            keyboardOptions = KeyboardOptions(
                keyboardType = keyboard,
                autoCorrectEnabled = false,
                imeAction = ImeAction.Done,
            ),
            keyboardActions = KeyboardActions(onDone = { if (enabled) onSubmit() }),
            visualTransformation = if (mask) PasswordVisualTransformation() else VisualTransformation.None,
            decorationBox = { input ->
                Row(
                    Modifier.fillMaxWidth().heightIn(min = if (compact) 50.dp else 54.dp)
                        .background(background, shape).border(1.dp, border, shape)
                        .padding(start = if (compact) 12.dp else 15.dp, end = if (isPassword) 5.dp else 15.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    ClientIcon(icon, 20.dp, tint)
                    Spacer(Modifier.width(if (compact) 9.dp else 11.dp))
                    Box(Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
                        if (value.isEmpty()) {
                            Text(placeholder, style = textStyle, color = Color(0xFF7A8698), maxLines = 1)
                        }
                        input()
                    }
                    if (isPassword) {
                        PasswordVisibility(revealed, enabled) { revealed = !revealed }
                    }
                }
            },
        )
        if (error != null) {
            Text(
                error, Modifier.padding(top = 6.dp), color = Color(0xFFC82F45),
                style = MaterialTheme.typography.bodySmall, fontSize = 13.sp, lineHeight = 18.sp,
            )
        }
    }
}

@Composable
private fun PasswordVisibility(revealed: Boolean, enabled: Boolean, onClick: () -> Unit) {
    val tint = if (revealed) ClientColors.Blue else Color(0xFF6B798F)
    Box(
        Modifier.size(44.dp).clip(RoundedCornerShape(12.dp))
            .clickable(enabled = enabled, role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        ClientIcon(
            Res.drawable.ic_eye, 22.dp, tint,
            description = if (revealed) "Скрыть пароль" else "Показать пароль",
            modifier = Modifier.drawWithContent {
                drawContent()
                if (revealed) {
                    val inset = 3.dp.toPx()
                    drawLine(
                        tint, Offset(inset, inset), Offset(size.width - inset, size.height - inset),
                        strokeWidth = 2.dp.toPx(), cap = StrokeCap.Round,
                    )
                }
            },
        )
    }
}
