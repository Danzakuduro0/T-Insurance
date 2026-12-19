package com.tinsurance.app.staff

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tinsurance.app.operator.OperatorBackground
import com.tinsurance.app.ui.ClientColors
import org.jetbrains.compose.resources.DrawableResource
import ru.tinsurance.api.OperatorAvailability
import tinsurance.shared.generated.resources.*

internal enum class StaffRole(val title: String) {
    Operator("Оператор"),
    Admin("Администратор"),
}

internal data class StaffAccount(
    val name: String,
    val role: StaffRole,
    val onProfile: () -> Unit,
    val availability: OperatorAvailability? = null,
    val onLogout: (() -> Unit)? = null,
    val onSwitchDemoRole: (() -> Unit)? = null,
)

internal data class StaffNavItem(
    val title: String,
    val icon: DrawableResource,
    val selected: Boolean = false,
    val count: Long? = null,
    val onOpen: () -> Unit,
)

@Composable
internal fun StaffShell(
    account: StaffAccount,
    menu: List<StaffNavItem>,
    search: String,
    onSearch: (String) -> Unit,
    onHelp: () -> Unit,
    onNotifications: (() -> Unit)? = null,
    unread: Int = 0,
    content: @Composable () -> Unit,
) {
    BoxWithConstraints(
        Modifier.fillMaxSize().background(OperatorBackground)
            .windowInsetsPadding(WindowInsets.safeDrawing).imePadding(),
    ) {
        val workspaceWidth = maxWidth.coerceAtLeast(1280.dp)
        Row(Modifier.fillMaxSize().horizontalScroll(rememberScrollState()).width(workspaceWidth)) {
            StaffSidebar(account, menu, onHelp)
            Column(Modifier.weight(1f).fillMaxHeight(), horizontalAlignment = Alignment.CenterHorizontally) {
                StaffHeader(account, search, onSearch, onNotifications, unread)
                Box(Modifier.weight(1f).widthIn(max = 1580.dp).fillMaxWidth()) { content() }
            }
        }
    }
}

@Composable
internal fun StaffBrand() {
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(36.dp).background(ClientColors.Yellow, RoundedCornerShape(11.dp)), contentAlignment = Alignment.Center) {
            Text("Т", style = MaterialTheme.typography.titleMedium, fontSize = 23.sp)
        }
        Text("Страхование", style = MaterialTheme.typography.titleMedium, fontSize = 17.sp, letterSpacing = (-0.55).sp)
    }
}

@Composable
private fun StaffSidebar(account: StaffAccount, menu: List<StaffNavItem>, onHelp: () -> Unit) {
    BoxWithConstraints(Modifier.width(224.dp).fillMaxHeight().background(Color.White)) {
        Spacer(Modifier.align(Alignment.CenterEnd).fillMaxHeight().width(1.dp).background(ClientColors.Line))
        Column(
            Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).heightIn(min = maxHeight)
                .padding(start = 15.dp, end = 16.dp, bottom = 20.dp),
        ) {
            Box(
                Modifier.fillMaxWidth().height(76.dp).clickable(role = Role.Button, onClick = menu.first().onOpen)
                    .padding(horizontal = 8.dp),
                contentAlignment = Alignment.CenterStart,
            ) { StaffBrand() }
            Spacer(Modifier.height(26.dp))
            Column(Modifier.selectableGroup(), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                menu.forEach { StaffNavigationRow(it) }
            }
            Spacer(Modifier.weight(1f))
            StaffNavigationRow(StaffNavItem("Помощь", Res.drawable.ic_help, onOpen = onHelp), tab = false)
            Spacer(Modifier.height(14.dp))
            Spacer(Modifier.fillMaxWidth().height(1.dp).background(ClientColors.Line))
            Row(
                Modifier.fillMaxWidth().clickable(role = Role.Button, onClickLabel = "Профиль", onClick = account.onProfile)
                    .padding(start = 5.dp, end = 5.dp, top = 17.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                StaffAvatar(account.name, 38.dp)
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(account.name, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold,
                        maxLines = 2, overflow = TextOverflow.Ellipsis)
                    Text(account.role.title, style = MaterialTheme.typography.bodySmall, fontSize = 12.sp,
                        color = ClientColors.Muted)
                }
                StaffIcon(Res.drawable.ic_chev, 15.dp, ClientColors.Muted)
            }
        }
    }
}

@Composable
private fun StaffNavigationRow(item: StaffNavItem, tab: Boolean = true) {
    val ink = if (item.selected) ClientColors.Blue else Color(0xFF435062)
    val action = if (tab) Modifier.selectable(item.selected, role = Role.Tab, onClick = item.onOpen)
        else Modifier.clickable(role = Role.Button, onClick = item.onOpen)
    Row(
        Modifier.fillMaxWidth().heightIn(min = 46.dp).clip(RoundedCornerShape(12.dp))
            .background(if (item.selected) ClientColors.BlueSoft else Color.Transparent)
            .then(action).padding(horizontal = 11.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(9.dp),
    ) {
        StaffIcon(item.icon, 20.dp, ink)
        Text(item.title, Modifier.weight(1f), color = ink, style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold, fontSize = 13.5.sp)
        if (item.count != null) {
            Box(
                Modifier.sizeIn(minWidth = 22.dp, minHeight = 22.dp)
                    .background(if (item.selected) Color(0xFFD6E7FF) else Color(0xFFEDF0F5), RoundedCornerShape(7.dp))
                    .padding(horizontal = 5.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(item.count.toString(), style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold,
                    color = if (item.selected) ink else ClientColors.Muted, fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun StaffHeader(
    account: StaffAccount,
    search: String,
    onSearch: (String) -> Unit,
    onNotifications: (() -> Unit)?,
    unread: Int,
) {
    Row(
        Modifier.fillMaxWidth().height(75.dp).background(Color.White).padding(horizontal = 32.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        Box(Modifier.fillMaxWidth(0.43f)) { StaffSearch(search, onSearch) }
        Spacer(Modifier.weight(1f))
        account.onSwitchDemoRole?.let { switch ->
            DemoRoleSwitch(account.role, switch)
            Spacer(Modifier.width(1.dp).height(26.dp).background(ClientColors.Line))
        }
        Row(
            Modifier.height(42.dp).clip(RoundedCornerShape(10.dp)).clickable(
                role = Role.Button, onClickLabel = "Профиль", onClick = account.onProfile,
            ).padding(horizontal = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            val availability = account.availability
            if (availability != null) {
                val color = when (availability) {
                    OperatorAvailability.ONLINE -> ClientColors.Green
                    OperatorAvailability.BREAK -> ClientColors.Amber
                    OperatorAvailability.OFFLINE -> ClientColors.Muted
                }
                Spacer(Modifier.size(7.dp).background(color, CircleShape))
            } else {
                StaffAvatar(account.name, 30.dp)
            }
            Text(availability?.shiftTitle() ?: "Профиль",
                style = MaterialTheme.typography.bodySmall, color = ClientColors.Muted)
            StaffIcon(Res.drawable.ic_down, 15.dp, ClientColors.Muted)
        }
        if (onNotifications != null) {
            Box(
                Modifier.size(40.dp).clip(RoundedCornerShape(10.dp))
                    .clickable(role = Role.Button, onClick = onNotifications),
                contentAlignment = Alignment.Center,
            ) {
                StaffIcon(Res.drawable.ic_bell, 23.dp, ClientColors.Muted, "Уведомления")
                if (unread > 0) {
                    Box(
                        Modifier.align(Alignment.TopEnd).sizeIn(minWidth = 18.dp, minHeight = 18.dp)
                            .background(ClientColors.Red, CircleShape).border(2.dp, Color.White, CircleShape)
                            .padding(horizontal = 5.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(if (unread > 99) "99+" else unread.toString(), color = Color.White,
                            style = MaterialTheme.typography.labelSmall, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
        account.onLogout?.let { logout ->
            Row(
                Modifier.height(42.dp).clip(RoundedCornerShape(10.dp))
                    .clickable(role = Role.Button, onClick = logout).padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(7.dp),
            ) {
                StaffIcon(Res.drawable.ic_exit, 18.dp, ClientColors.Muted)
                Text("Выйти", style = MaterialTheme.typography.bodySmall, color = ClientColors.Muted)
            }
        }
    }
    Spacer(Modifier.fillMaxWidth().height(1.dp).background(ClientColors.Line))
}

@Composable
private fun DemoRoleSwitch(current: StaffRole, onSwitch: () -> Unit) {
    Row(Modifier.selectableGroup().background(ClientColors.Field, RoundedCornerShape(12.dp)).padding(4.dp)) {
        StaffRole.entries.forEach { role ->
            val selected = current == role
            Text(
                role.title,
                Modifier.clip(RoundedCornerShape(9.dp)).background(if (selected) Color.White else Color.Transparent)
                    .selectable(selected, role = Role.Tab, onClick = { if (!selected) onSwitch() })
                    .padding(horizontal = 15.dp, vertical = 8.dp),
                style = MaterialTheme.typography.bodySmall,
                color = if (selected) ClientColors.Ink else ClientColors.Muted,
                fontWeight = FontWeight.SemiBold,
            )
        }
    }
}

@Composable
private fun StaffSearch(value: String, onChange: (String) -> Unit) {
    val hint = "Номер обращения, полиса или клиент"
    val shape = RoundedCornerShape(12.dp)
    var focused by remember { mutableStateOf(false) }
    BasicTextField(
        value = value, onValueChange = onChange, singleLine = true,
        modifier = Modifier.widthIn(max = 495.dp).fillMaxWidth().height(42.dp)
            .onFocusChanged { focused = it.isFocused }.semantics { contentDescription = hint }
            .background(ClientColors.Field, shape)
            .border(1.dp, if (focused) ClientColors.Blue else Color.Transparent, shape),
        cursorBrush = SolidColor(ClientColors.Blue),
        textStyle = MaterialTheme.typography.bodyMedium.copy(color = ClientColors.Ink),
        decorationBox = { input ->
            Row(
                Modifier.fillMaxSize().padding(start = 14.dp, end = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                StaffIcon(Res.drawable.ic_search, 20.dp, ClientColors.Muted)
                Box(Modifier.weight(1f)) {
                    if (value.isEmpty()) Text(hint, color = ClientColors.Muted, style = MaterialTheme.typography.bodyMedium,
                        maxLines = 1, overflow = TextOverflow.Ellipsis)
                    input()
                }
                if (value.isNotEmpty()) {
                    Box(
                        Modifier.size(34.dp).clip(CircleShape).clickable(role = Role.Button) { onChange("") },
                        contentAlignment = Alignment.Center,
                    ) { StaffIcon(Res.drawable.ic_close, 18.dp, ClientColors.Muted, "Очистить поиск") }
                }
            }
        },
    )
}

internal fun OperatorAvailability.shiftTitle(): String = when (this) {
    OperatorAvailability.ONLINE -> "На смене"
    OperatorAvailability.BREAK -> "Перерыв"
    OperatorAvailability.OFFLINE -> "Вне смены"
}
