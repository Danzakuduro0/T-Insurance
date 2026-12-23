package com.tinsurance.app.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tinsurance.app.client.ClientScreen
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import tinsurance.shared.generated.resources.*

@Composable
internal fun ClientFrame(
    showStatusBar: Boolean,
    offline: Boolean,
    screen: ClientScreen?,
    selectedTab: ClientScreen,
    onSelectTab: (ClientScreen) -> Unit,
    signedOut: @Composable () -> Unit,
    header: (@Composable () -> Unit)? = null,
    content: @Composable ColumnScope.(ClientScreen) -> Unit,
) {
    BoxWithConstraints(
        Modifier.fillMaxSize()
            .background(if (showStatusBar) ClientColors.Field else Color.White)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .imePadding(),
        contentAlignment = Alignment.TopCenter,
    ) {
        // Рамка «телефона» — только для сравнения с макетом; иначе раскладка по ширине окна.
        val windowWidth = if (showStatusBar) WindowWidth.Compact else WindowWidth.of(maxWidth)
        val frameSize =
            if (showStatusBar) {
                Modifier.widthIn(max = 390.dp).heightIn(max = 844.dp)
            } else {
                Modifier.widthIn(max = windowWidth.contentMaxWidth)
            }
        CompositionLocalProvider(LocalWindowWidth provides windowWidth) {
            Column(
                frameSize
                    .fillMaxSize()
                    .clip(RoundedCornerShape(if (showStatusBar) 29.dp else 0.dp))
                    .background(Color.White)
            ) {
                header?.invoke()
                if (showStatusBar) PreviewStatusBar()
                if (offline) {
                    Caption(
                        "Нет подключения к серверу",
                        Modifier.fillMaxWidth().background(ClientColors.AmberSoft)
                            .padding(horizontal = 16.dp, vertical = 6.dp),
                        ClientColors.Amber,
                    )
                }
                ScreenTransition(screen, Modifier.weight(1f).fillMaxWidth()) { displayedScreen ->
                    if (displayedScreen == null) {
                        signedOut()
                    } else if (screen != null) {
                        Column(Modifier.fillMaxSize()) { content(displayedScreen) }
                    }
                }
                val showNavigation = screen?.showsClientNavigation == true
                AnimatedVisibility(
                    visible = showNavigation,
                    enter = expandVertically(expandFrom = Alignment.Bottom) + fadeIn(),
                    exit = shrinkVertically(shrinkTowards = Alignment.Bottom) + fadeOut(),
                ) {
                    ClientNavigation(selectedTab) { if (showNavigation) onSelectTab(it) }
                }
                if (showStatusBar) {
                    Box(Modifier.fillMaxWidth().height(22.dp), contentAlignment = Alignment.Center) {
                        Spacer(Modifier.size(134.dp, 4.dp).background(ClientColors.Ink, CircleShape))
                    }
                }
            }
        }
    }
}

@Composable
fun BrandHeader(
    profileName: String,
    onNotifications: () -> Unit,
    onProfile: () -> Unit,
    unread: Int = 0,
) {
    Row(
        Modifier.fillMaxWidth().heightIn(min = 58.dp).padding(start = 20.dp, end = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            Modifier.size(33.dp).background(ClientColors.Yellow, RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center,
        ) {
            Text("Т", style = MaterialTheme.typography.titleMedium, fontSize = 20.sp)
        }
        Spacer(Modifier.width(10.dp))
        Text(
            "Страхование",
            Modifier.weight(1f),
            style = MaterialTheme.typography.labelLarge,
            fontSize = 16.sp,
        )
        Box(
            Modifier.size(MinTouchTarget)
                .clickable(
                    role = Role.Button,
                    onClickLabel = "Уведомления",
                    onClick = onNotifications,
                ),
            contentAlignment = Alignment.Center,
        ) {
            ClientIcon(Res.drawable.ic_bell, 24.dp, description = "Уведомления")
            if (unread > 0) UnreadBadge(unread, Modifier.align(Alignment.TopEnd))
        }
        Spacer(Modifier.width(5.dp))
        Box(
            Modifier.size(MinTouchTarget)
                .clip(CircleShape)
                .semantics { contentDescription = "Профиль" }
                .clickable(role = Role.Button, onClickLabel = "Профиль", onClick = onProfile),
            contentAlignment = Alignment.Center,
        ) {
            ProfileAvatar(profileName, 37.dp)
        }
    }
}

@Composable
internal fun ProfileAvatar(name: String, size: Dp) {
    val initials = remember(name) {
        name.trim().split(Regex("\\s+"), limit = 3)
            .take(2).mapNotNull { it.firstOrNull()?.uppercase() }.joinToString("")
    }
    Box(
        Modifier.size(size).background(Color(0xFFFFF1B1), CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        if (initials.isEmpty()) ClientIcon(Res.drawable.ic_profile)
        else Text(
            initials,
            style = MaterialTheme.typography.labelLarge,
            fontSize = if (size >= 48.dp) 24.sp else 13.sp,
            color = Color(0xFF44350F),
            maxLines = 1,
        )
    }
}

@Composable
fun BackHeader(title: String, onBack: () -> Unit, step: Int? = null) {
    Row(
        Modifier.fillMaxWidth().heightIn(min = 58.dp).padding(start = 6.dp, end = 20.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Box(
            Modifier.size(MinTouchTarget)
                .clickable(role = Role.Button, onClickLabel = "Назад", onClick = onBack),
            contentAlignment = Alignment.Center,
        ) {
            ClientIcon(Res.drawable.ic_back, 21.dp, description = "Назад")
        }
        if (step != null) {
            Column(Modifier.weight(1f).padding(start = 6.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                Text(
                    "Шаг $step из 4",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.SemiBold,
                    color = ClientColors.Muted,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    repeat(4) { index ->
                        Box(
                            Modifier.weight(1f)
                                .height(5.dp)
                                .background(
                                    if (index < step) ClientColors.Yellow
                                    else ClientColors.Line,
                                    RoundedCornerShape(2.dp),
                                )
                        )
                    }
                }
            }
        } else Text(title, Modifier.weight(1f), style = MaterialTheme.typography.labelLarge, fontSize = 16.sp)
    }
}

private enum class ClientTab(val screen: ClientScreen, val title: String, val icon: DrawableResource) {
    Claims(ClientScreen.Claims, "Обращения", Res.drawable.ic_file),
    Policies(ClientScreen.Policies, "Полисы", Res.drawable.ic_shield),
    Profile(ClientScreen.Profile, "Профиль", Res.drawable.ic_profile),
}

@Composable
fun ClientNavigation(selectedTab: ClientScreen, onSelect: (ClientScreen) -> Unit) {
    Column {
        HorizontalDivider(color = ClientColors.Line)
        Row(
            Modifier.fillMaxWidth().selectableGroup().padding(horizontal = 10.dp, vertical = 5.dp),
        ) {
            ClientTab.entries.forEach { tab ->
                val selected = tab.screen == selectedTab
                val color by animateColorAsState(
                    if (selected) ClientColors.Blue else ClientColors.Muted,
                    animationSpec = tween(180),
                    label = "Client tab color",
                )
                val highlight by animateColorAsState(
                    if (selected) ClientColors.BlueSoft else Color.Transparent,
                    animationSpec = tween(180),
                    label = "Client tab highlight",
                )
                Column(
                    Modifier.weight(1f).heightIn(min = 60.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .selectable(selected, role = Role.Tab, onClick = { onSelect(tab.screen) }),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(3.dp, Alignment.CenterVertically),
                ) {
                    Box(
                        Modifier.size(50.dp, 31.dp).background(highlight, CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        ClientIcon(tab.icon, 23.dp, color)
                    }
                    Text(
                        tab.title,
                        style = MaterialTheme.typography.bodySmall,
                        fontSize = 12.sp,
                        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                        color = color,
                        textAlign = TextAlign.Center,
                    )
                }
            }
        }
    }
}

// Строка состояния для макета. На Android и iOS она системная.
@Composable
fun PreviewStatusBar() {
    Row(
        Modifier.fillMaxWidth().height(36.dp).padding(horizontal = 29.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text("9:41", Modifier.weight(1f), style = MaterialTheme.typography.labelLarge, fontSize = 14.sp)
        Image(painterResource(Res.drawable.ic_preview_status), contentDescription = null)
    }
}

/** Число непрочитанных уведомлений; больше 99 — «99+». */
@Composable
private fun UnreadBadge(count: Int, modifier: Modifier = Modifier) {
    Box(
        modifier
            .heightIn(min = 20.dp).widthIn(min = 20.dp)
            .background(Color.White, CircleShape).padding(1.5.dp)
            .background(ClientColors.Red, CircleShape)
            .padding(horizontal = 4.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            if (count > 99) "99+" else count.toString(),
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            fontSize = 11.sp,
            color = Color.White,
        )
    }
}

private val ClientScreen.showsClientNavigation: Boolean
    get() = when (this) {
        ClientScreen.Claims,
        ClientScreen.Policies,
        ClientScreen.Profile,
        ClientScreen.Progress,
        ClientScreen.Notifications -> true
        else -> false
    }
