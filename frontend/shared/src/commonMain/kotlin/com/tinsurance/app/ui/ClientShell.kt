package com.tinsurance.app.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.tinsurance.app.client.ClientScreen
import org.jetbrains.compose.resources.painterResource
import tinsurance.shared.generated.resources.*

@Composable
internal fun ClientFrame(
    showStatusBar: Boolean,
    screen: ClientScreen?,
    selectedTab: ClientScreen,
    onSelectTab: (ClientScreen) -> Unit,
    signedOut: @Composable () -> Unit,
    content: @Composable ColumnScope.(ClientScreen) -> Unit,
) {
    BoxWithConstraints(
        Modifier.fillMaxSize()
            .background(if (showStatusBar) InsuranceColors.Field else Color.White)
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
                    .clip(RoundedCornerShape(if (showStatusBar) 24.dp else 0.dp))
                    .background(Color.White)
            ) {
                if (showStatusBar) PreviewStatusBar()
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
        Modifier.fillMaxWidth().heightIn(min = 56.dp).padding(start = 20.dp, end = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            Modifier.size(32.dp).background(InsuranceColors.Yellow, RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center,
        ) {
            Text("Т", style = MaterialTheme.typography.titleMedium)
        }
        Spacer(Modifier.width(8.dp))
        Label("Страхование")
        Spacer(Modifier.weight(1f))
        Box(
            Modifier.size(MinTouchTarget)
                .clickable(
                    role = Role.Button,
                    onClickLabel = "Уведомления",
                    onClick = onNotifications,
                ),
            contentAlignment = Alignment.Center,
        ) {
            InsuranceIcon(Res.drawable.bell_header, 24.dp, description = "Уведомления")
            if (unread > 0) UnreadBadge(unread, Modifier.align(Alignment.TopEnd))
        }
        // Круг аватара как в макете (36 px), а нажимается область 44 px вокруг него.
        Box(
            Modifier.size(MinTouchTarget)
                .clip(CircleShape)
                .semantics { contentDescription = "Профиль" }
                .clickable(role = Role.Button, onClickLabel = "Профиль", onClick = onProfile),
            contentAlignment = Alignment.Center,
        ) {
            ProfileAvatar(profileName, 36.dp)
        }
    }
}

@Composable
internal fun ProfileAvatar(name: String, size: Dp) {
    val initials = name.trim().split(Regex("\\s+"), limit = 3)
        .take(2).mapNotNull { it.firstOrNull()?.uppercase() }.joinToString("")
    Box(
        Modifier.size(size).background(InsuranceColors.Field, CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        if (initials.isEmpty()) InsuranceIcon(Res.drawable.nav_profile)
        else Label(initials)
    }
}

@Composable
fun BackHeader(title: String, onBack: () -> Unit, step: Int? = null) {
    Row(
        Modifier.fillMaxWidth().heightIn(min = 56.dp).padding(start = 12.dp, end = 20.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Box(
            Modifier.size(MinTouchTarget)
                .clickable(role = Role.Button, onClickLabel = "Назад", onClick = onBack),
            contentAlignment = Alignment.Center,
        ) {
            InsuranceIcon(if (step == null) Res.drawable.back else Res.drawable.back_small, 24.dp)
        }
        if (step != null) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                Caption("Шаг $step из 4")
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    repeat(4) { index ->
                        Box(
                            Modifier.weight(1f)
                                .height(4.dp)
                                .background(
                                    if (index < step) InsuranceColors.Yellow
                                    else InsuranceColors.Line,
                                    RoundedCornerShape(2.dp),
                                )
                        )
                    }
                }
            }
        } else Label(title, Modifier.weight(1f))
    }
}

@Composable
fun ClientNavigation(
    selectedTab: ClientScreen,
    onSelect: (ClientScreen) -> Unit,
) {
    val tabs = listOf(
        Triple(ClientScreen.Claims, "Обращения", Res.drawable.nav_claims),
        Triple(ClientScreen.Policies, "Полисы", Res.drawable.nav_policies),
        Triple(ClientScreen.Profile, "Профиль", Res.drawable.nav_profile),
    )
    Row(
        Modifier.fillMaxWidth()
            .heightIn(min = 72.dp)
            .padding(horizontal = 12.dp, vertical = 8.dp)
            .selectableGroup()
    ) {
        tabs.forEach { (tab, label, icon) ->
            val selected = tab == selectedTab
            val color by animateColorAsState(
                if (selected) InsuranceColors.Blue else InsuranceColors.Muted,
                animationSpec = tween(180),
                label = "Client tab color",
            )
            Column(
                Modifier.weight(1f)
                    .heightIn(min = 56.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .selectable(selected, role = Role.Tab, onClick = { onSelect(tab) }),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(3.dp, Alignment.CenterVertically),
            ) {
                Icon(painterResource(icon), contentDescription = null, modifier = Modifier.size(23.dp), tint = color)
                Text(
                    label,
                    style = MaterialTheme.typography.labelSmall,
                    color = color,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

// The web preview has no system status bar. Android and iOS use their own insets.
@Composable
fun PreviewStatusBar() {
    Row(
        Modifier.fillMaxWidth().height(28.dp).padding(horizontal = 20.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Caption("9:41", Modifier.weight(1f), InsuranceColors.Ink)
        Caption("LTE  ▰", color = InsuranceColors.Ink)
    }
}

/** Число непрочитанных уведомлений; больше 99 — «99+». */
@Composable
private fun UnreadBadge(count: Int, modifier: Modifier = Modifier) {
    Box(
        modifier
            .heightIn(min = 16.dp)
            .widthIn(min = 16.dp)
            .background(InsuranceColors.Red, CircleShape)
            .padding(horizontal = 4.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            if (count > 99) "99+" else count.toString(),
            style = MaterialTheme.typography.labelSmall,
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
