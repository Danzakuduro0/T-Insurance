package com.tinsurance.app.client

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tinsurance.app.ui.*
import org.jetbrains.compose.resources.DrawableResource
import ru.tinsurance.api.UserDto
import tinsurance.shared.generated.resources.*

@Composable
fun ProfileScreen(
    user: UserDto,
    notificationsEnabled: Boolean,
    onNotificationsChange: (Boolean) -> Unit,
    onLogout: (() -> Unit)?,
    onDemo: () -> Unit,
) {
    ScreenBody(spacing = 14.dp) {
        ClientTitle("Профиль")
        ClientCard(padding = 19.dp) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                ProfileAvatar(user.fullName, 62.dp)
                Text(
                    user.fullName,
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 19.sp,
                    letterSpacing = (-0.4).sp,
                )
            }
        }
        user.phone?.takeIf { it.isNotBlank() }?.let { ContactCard(Res.drawable.ic_phone, "Телефон", it) }
        user.email?.takeIf { it.isNotBlank() }?.let { ContactCard(Res.drawable.ic_mail, "Электронная почта", it) }
        NotificationPreference(notificationsEnabled, onNotificationsChange)
        if (onLogout != null) {
            Box(Modifier.padding(top = 10.dp)) {
                ClientButton("Выйти", onLogout, secondary = true, icon = Res.drawable.ic_exit)
            }
        }
        TextLink("Выбрать роль в демосценарии", onDemo, centered = true)
    }
}

@Composable
private fun ContactCard(icon: DrawableResource, title: String, value: String) {
    ClientCard(padding = 17.dp) {
        Row(
            Modifier.heightIn(min = 54.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            ProfileIcon(icon)
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Caption(title)
                Label(value)
            }
        }
    }
}

@Composable
private fun NotificationPreference(checked: Boolean, onChange: (Boolean) -> Unit) {
    ClientCard(padding = 0.dp) {
        Row(
            Modifier.fillMaxWidth()
                .toggleable(checked, role = Role.Switch, onValueChange = onChange)
                .padding(horizontal = 17.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            ProfileIcon(Res.drawable.ic_bell)
            Text(
                "Уведомления в приложении",
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.labelLarge,
                fontSize = 14.sp,
                letterSpacing = (-0.2).sp,
            )
            Switch(
                checked = checked,
                onCheckedChange = null,
                colors = SwitchDefaults.colors(
                    checkedTrackColor = ClientColors.Yellow,
                    checkedThumbColor = Color.White,
                    uncheckedTrackColor = ClientColors.Muted,
                    uncheckedThumbColor = Color.White,
                    uncheckedBorderColor = Color.Transparent,
                ),
            )
        }
    }
}

@Composable
private fun ProfileIcon(icon: DrawableResource) {
    Box(
        Modifier.size(42.dp).background(ClientColors.Field, RoundedCornerShape(13.dp)),
        contentAlignment = Alignment.Center,
    ) {
        ClientIcon(icon)
    }
}
