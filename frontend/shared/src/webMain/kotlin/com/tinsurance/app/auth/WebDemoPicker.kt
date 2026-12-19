package com.tinsurance.app.auth

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tinsurance.app.demo.DemoRole
import com.tinsurance.app.staff.StaffIconBox
import com.tinsurance.app.ui.ClientButton
import com.tinsurance.app.ui.ClientCard
import com.tinsurance.app.ui.ClientColors
import com.tinsurance.app.ui.ClientIcon
import tinsurance.shared.generated.resources.*

@Composable
internal fun WebDemoPicker(initialRole: DemoRole, onBack: () -> Unit, onOpen: (DemoRole) -> Unit) {
    var selectedName by rememberSaveable(initialRole) { mutableStateOf(initialRole.name) }
    val selected = DemoRole.valueOf(selectedName)
    WebAuthFrame(onDemo = null) { compact, mobile ->
        Column(Modifier.widthIn(max = if (compact) 570.dp else 1000.dp).fillMaxWidth()) {
            Row(
                Modifier.heightIn(min = 44.dp).clickable(role = Role.Button, onClick = onBack),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(7.dp),
            ) {
                ClientIcon(Res.drawable.ic_left, 18.dp, ClientColors.Blue)
                Text("Ко входу", style = MaterialTheme.typography.labelLarge, fontSize = 14.sp, color = ClientColors.Blue)
            }
            Spacer(Modifier.height(if (mobile) 8.dp else 22.dp))
            Text(
                "Выберите роль", Modifier.semantics { heading() },
                style = MaterialTheme.typography.headlineSmall,
                fontSize = if (mobile) 26.sp else 32.sp,
                lineHeight = if (mobile) 31.sp else 38.sp,
                letterSpacing = (-1).sp,
            )
            Spacer(Modifier.height(10.dp))
            Text(
                "Откройте демоверсию кабинета с тестовыми обращениями.",
                style = MaterialTheme.typography.bodyMedium, color = ClientColors.Muted,
                fontSize = if (mobile) 14.sp else 16.sp, lineHeight = if (mobile) 20.sp else 23.sp,
            )
            Spacer(Modifier.height(if (compact) 24.dp else 32.dp))
            if (compact) {
                Column(Modifier.selectableGroup(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    for (role in DemoRole.entries) {
                        RoleOption(role, selected == role, compact = true, mobile = mobile) { selectedName = role.name }
                    }
                }
            } else {
                Row(
                    Modifier.fillMaxWidth().height(IntrinsicSize.Max).selectableGroup(),
                    horizontalArrangement = Arrangement.spacedBy(18.dp),
                ) {
                    for (role in DemoRole.entries) {
                        RoleOption(role, selected == role, Modifier.weight(1f).fillMaxHeight()) { selectedName = role.name }
                    }
                }
            }
            Spacer(Modifier.height(if (compact) 16.dp else 22.dp))
            ClientCard(padding = if (compact) 18.dp else 21.dp, spacing = 13.dp) {
                if (mobile) {
                    DemoUser(selected)
                    ClientButton("Открыть кабинет", { onOpen(selected) })
                } else {
                    Row(
                        Modifier.fillMaxWidth().padding(horizontal = if (compact) 0.dp else 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        DemoUser(selected, Modifier.weight(1f))
                        Box(Modifier.width(238.dp)) { ClientButton("Открыть кабинет", { onOpen(selected) }) }
                    }
                }
            }
        }
    }
}

@Composable
private fun DemoUser(role: DemoRole, modifier: Modifier = Modifier) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text("Тестовый пользователь", style = MaterialTheme.typography.bodySmall, color = ClientColors.Muted)
        Text(role.user.substringBefore(" · "), style = MaterialTheme.typography.labelLarge, fontSize = 16.sp)
    }
}

@Composable
private fun RoleOption(
    role: DemoRole,
    selected: Boolean,
    modifier: Modifier = Modifier,
    compact: Boolean = false,
    mobile: Boolean = false,
    onSelect: () -> Unit,
) {
    val size = when {
        mobile -> 40.dp
        compact -> 48.dp
        else -> 54.dp
    }
    ClientCard(
        modifier.clip(RoundedCornerShape(18.dp)).selectable(selected, role = Role.RadioButton, onClick = onSelect),
        border = if (selected) ClientColors.Blue else ClientColors.Line,
        borderWidth = if (selected) 2.dp else 1.dp,
        padding = if (mobile) 13.dp else if (compact) 18.dp else 27.dp,
        spacing = 23.dp,
    ) {
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(if (mobile) 12.dp else 16.dp),
            verticalAlignment = if (compact) Alignment.CenterVertically else Alignment.Top,
        ) {
            when (role) {
                DemoRole.Client -> StaffIconBox(Res.drawable.ic_profile, "blue", size)
                DemoRole.Operator -> StaffIconBox(Res.drawable.admin_demo_headset, "green", size)
                DemoRole.Admin -> StaffIconBox(Res.drawable.ic_settings, "violet", size)
            }
            if (compact) RoleDescription(role, compact, Modifier.weight(1f)) else Spacer(Modifier.weight(1f))
            Box(
                Modifier.size(if (mobile) 18.dp else 21.dp).border(
                    if (selected) 6.dp else 1.dp,
                    if (selected) ClientColors.Blue else Color(0xFFBAC5D2),
                    CircleShape,
                ),
            )
        }
        if (!compact) RoleDescription(role, compact)
    }
}

@Composable
private fun RoleDescription(role: DemoRole, compact: Boolean, modifier: Modifier = Modifier) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(if (compact) 4.dp else 9.dp)) {
        Text(
            role.title, style = MaterialTheme.typography.titleMedium,
            fontSize = if (compact) 17.sp else 20.sp, lineHeight = if (compact) 24.sp else 29.sp,
        )
        Text(
            role.description, style = MaterialTheme.typography.bodyMedium, color = ClientColors.Muted,
            fontSize = if (compact) 13.sp else 14.sp, lineHeight = if (compact) 19.sp else 21.sp,
        )
    }
}
