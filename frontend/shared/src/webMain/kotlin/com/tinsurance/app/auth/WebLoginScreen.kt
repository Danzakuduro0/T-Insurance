package com.tinsurance.app.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tinsurance.app.ui.ClientColors
import com.tinsurance.app.ui.ClientIcon
import tinsurance.shared.generated.resources.*

internal fun loginFieldError(staff: Boolean, value: String): String? {
    val login = value.trim()
    return when {
        login.isEmpty() -> if (staff) "Введите рабочую почту" else "Введите номер телефона"
        staff -> if (EmailPattern.matches(login)) null else "Проверьте адрес рабочей почты"
        !PhonePattern.matches(login.filterNot { it.isWhitespace() || it in "()-" }) -> "Проверьте номер телефона"
        else -> null
    }
}

private val EmailPattern = Regex("""[^@\s]+@[^@\s]+\.[^@\s]+""")
private val PhonePattern = Regex("""(?:\+7|7|8)?[0-9]{10}""")

@Composable
internal fun WebLoginScreen(
    staff: Boolean,
    loading: Boolean,
    error: String?,
    online: Boolean,
    onLogin: (String, String) -> Unit,
    onSwitch: () -> Unit,
    onDemo: () -> Unit,
    onRetry: (() -> Unit)? = null,
) {
    var login by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var loginError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }
    var showHelp by remember { mutableStateOf(false) }
    var showError by remember(error, loading) { mutableStateOf(true) }
    val enabled = online && !loading && (!staff || (login.isNotBlank() && password.isNotBlank()))
    val message = when {
        !online -> "Нет подключения к интернету. Проверьте сеть и повторите попытку."
        showError -> error
        else -> null
    }
    fun submit() {
        if (!enabled) return
        loginError = loginFieldError(staff, login)
        passwordError = if (password.isBlank()) "Введите пароль" else null
        if (loginError == null && passwordError == null) {
            showError = true
            onLogin(login.trim(), password)
        }
    }

    WebAuthFrame(onDemo) { compact, mobile ->
        WebLoginCard(staff, compact, mobile) {
            Column(Modifier.fillMaxWidth()) {
                if (!compact) {
                    Text("Вход", style = MaterialTheme.typography.headlineSmall, fontSize = 32.sp,
                        lineHeight = 38.sp, letterSpacing = (-1.2).sp)
                    Spacer(Modifier.height(23.dp))
                }
                LoginTabs(staff, mobile, onSwitch)
                Spacer(Modifier.height(if (compact) 20.dp else 27.dp))
                WebLoginField(
                    label = if (staff) "Рабочая почта" else "Номер телефона",
                    value = login,
                    onChange = {
                        login = it
                        loginError = null
                        showError = false
                    },
                    placeholder = if (staff) "name@company.ru" else "+7 (___) ___-__-__",
                    keyboard = if (staff) KeyboardType.Email else KeyboardType.Phone,
                    enabled = !loading, compact = compact, error = loginError, onSubmit = ::submit,
                )
                Spacer(Modifier.height(if (compact) 16.dp else 19.dp))
                WebLoginField(
                    label = "Пароль",
                    value = password,
                    onChange = {
                        password = it
                        passwordError = null
                        showError = false
                    },
                    placeholder = "Введите пароль",
                    keyboard = KeyboardType.Password,
                    enabled = !loading, compact = compact, error = passwordError, onSubmit = ::submit,
                )
                if (message != null) {
                    Spacer(Modifier.height(18.dp))
                    LoginNotice(message)
                }
                Spacer(Modifier.height(if (message != null) 18.dp else if (compact) 22.dp else 27.dp))
                LoginButton(enabled, loading, compact, ::submit)
                Spacer(Modifier.height(if (compact) 9.dp else 13.dp))
                Row(
                    Modifier.align(Alignment.CenterHorizontally).heightIn(min = 44.dp)
                        .clickable(role = Role.Button) { showHelp = true },
                    horizontalArrangement = Arrangement.spacedBy(7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    ClientIcon(Res.drawable.ic_help, 18.dp, ClientColors.Blue)
                    Text("Не получается войти?", style = MaterialTheme.typography.labelLarge,
                        fontSize = 14.sp, color = ClientColors.Blue)
                }
                if (onRetry != null) {
                    TextButton(onClick = onRetry, enabled = online && !loading, modifier = Modifier.align(Alignment.CenterHorizontally)) {
                        Text("Восстановить сессию")
                    }
                }
            }
        }
        if (showHelp) LoginHelp(staff, onDismiss = { showHelp = false }, onDemo = onDemo)
    }
}

@Composable
private fun LoginTabs(staff: Boolean, mobile: Boolean, onSwitch: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().background(Color(0xFFF1F3F7), RoundedCornerShape(14.dp))
            .padding(4.dp).selectableGroup(),
    ) {
        for (employee in listOf(false, true)) {
            val selected = employee == staff
            val shape = RoundedCornerShape(11.dp)
            val background = if (selected) Modifier.shadow(2.dp, shape).background(Color.White) else Modifier.clip(shape)
            Row(
                Modifier.weight(1f).then(background)
                    .selectable(selected, role = Role.Tab) { if (!selected) onSwitch() }
                    .heightIn(min = 44.dp),
                horizontalArrangement = Arrangement.spacedBy(if (mobile) 5.dp else 8.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                ClientIcon(
                    if (employee) Res.drawable.auth_case else Res.drawable.ic_profile,
                    if (mobile) 16.dp else 18.dp, if (selected) ClientColors.Blue else ClientColors.Muted,
                )
                Text(
                    if (employee) "Сотрудник" else "Клиент",
                    style = MaterialTheme.typography.labelLarge, fontSize = if (mobile) 13.sp else 14.sp,
                    color = if (selected) ClientColors.Ink else ClientColors.Muted,
                )
            }
        }
    }
}

@Composable
private fun LoginButton(enabled: Boolean, loading: Boolean, compact: Boolean, onClick: () -> Unit) {
    val background = if (loading || enabled) ClientColors.Yellow else Color(0xFFEDF0F4)
    val color = if (loading || enabled) ClientColors.Ink else ClientColors.Muted
    Row(
        Modifier.fillMaxWidth().heightIn(min = if (compact) 50.dp else 54.dp)
            .clip(RoundedCornerShape(13.dp)).background(background)
            .clickable(enabled = enabled, role = Role.Button, onClick = onClick),
        horizontalArrangement = Arrangement.spacedBy(9.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (loading) CircularProgressIndicator(Modifier.size(18.dp), color = color, strokeWidth = 2.dp)
        Text(if (loading) "Входим…" else "Войти", color = color,
            style = MaterialTheme.typography.labelLarge, fontSize = 16.sp)
    }
}

@Composable
private fun LoginNotice(message: String) {
    val color = Color(0xFFB7263A)
    Row(
        Modifier.fillMaxWidth().semantics { liveRegion = LiveRegionMode.Polite }
            .background(ClientColors.RedSoft, RoundedCornerShape(12.dp)).padding(14.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically,
    ) {
        ClientIcon(Res.drawable.ic_alert, 20.dp, color)
        Text(message, style = MaterialTheme.typography.bodyMedium, color = color)
    }
}

@Composable
private fun LoginHelp(staff: Boolean, onDismiss: () -> Unit, onDemo: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        title = { Text("Помощь со входом", style = MaterialTheme.typography.headlineSmall) },
        text = {
            Text(
                if (staff) "Введите рабочую почту и пароль. Кабинет оператора или администратора откроется в зависимости от прав вашей учётной записи."
                else "Введите номер телефона, указанный при оформлении полиса, и пароль. Проверьте раскладку клавиатуры и Caps Lock.",
                style = MaterialTheme.typography.bodyMedium,
            )
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Понятно") } },
        dismissButton = { TextButton(onClick = onDemo) { Text("Выбрать роль в деморежиме") } },
    )
}
