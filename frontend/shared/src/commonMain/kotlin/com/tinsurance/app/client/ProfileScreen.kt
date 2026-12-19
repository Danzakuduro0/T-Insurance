package com.tinsurance.app.client

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tinsurance.app.ui.Caption
import com.tinsurance.app.ui.InsuranceButton
import com.tinsurance.app.ui.InsuranceCard
import com.tinsurance.app.ui.InsuranceCheckbox
import com.tinsurance.app.ui.Label
import com.tinsurance.app.ui.PageTitle
import com.tinsurance.app.ui.ProfileAvatar
import com.tinsurance.app.ui.ScreenBody
import com.tinsurance.app.ui.TextLink
import ru.tinsurance.api.UserDto

@Composable
fun ProfileScreen(
    user: UserDto,
    notificationsEnabled: Boolean,
    onNotificationsChange: (Boolean) -> Unit,
    onLogout: (() -> Unit)?,
    onDemo: () -> Unit,
) {
    ScreenBody {
        PageTitle("Профиль")
        InsuranceCard(padding = 16.dp) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                ProfileAvatar(user.fullName, 52.dp)
                Label(user.fullName, Modifier.weight(1f))
            }
        }
        val phone = user.phone?.takeIf { it.isNotBlank() }
        val email = user.email?.takeIf { it.isNotBlank() }
        if (phone != null || email != null) {
            InsuranceCard(padding = 16.dp, spacing = 8.dp) {
                if (phone != null) {
                    Caption("Телефон")
                    Label(phone)
                }
                if (email != null) {
                    Caption("Электронная почта")
                    Label(email)
                }
            }
        }
        InsuranceCard {
            InsuranceCheckbox("Уведомления в приложении", notificationsEnabled, onNotificationsChange)
        }
        if (onLogout != null) InsuranceButton("Выйти", onLogout, secondary = true)
        TextLink("Выбрать роль в демосценарии", onDemo)
    }
}
