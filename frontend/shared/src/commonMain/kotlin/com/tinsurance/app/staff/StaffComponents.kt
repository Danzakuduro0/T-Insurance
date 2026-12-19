package com.tinsurance.app.staff

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tinsurance.app.ui.ClientCard
import com.tinsurance.app.ui.ClientColors
import com.tinsurance.app.ui.InsuranceTheme
import org.jetbrains.compose.resources.DrawableResource

@Composable
internal fun StaffTheme(content: @Composable () -> Unit) {
    InsuranceTheme(client = true) {
        val base = MaterialTheme.typography
        MaterialTheme(
            typography = base.copy(
                headlineSmall = base.headlineSmall.copy(fontSize = 29.sp, lineHeight = 36.sp, letterSpacing = (-1).sp),
                titleMedium = base.titleMedium.copy(letterSpacing = (-0.5).sp),
                titleSmall = base.labelLarge,
                labelLarge = base.labelLarge.copy(fontSize = 14.sp),
                labelMedium = base.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                labelSmall = base.bodySmall.copy(fontSize = 12.sp, lineHeight = 17.sp, fontWeight = FontWeight.SemiBold),
                bodyLarge = base.bodyMedium.copy(fontSize = 15.sp, lineHeight = 22.sp),
            ),
            content = content,
        )
    }
}

@Composable
internal fun StaffBody(content: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 32.dp, vertical = 26.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        content = content,
    )
}

@Composable
internal fun StaffCard(
    modifier: Modifier = Modifier,
    padding: Dp = 20.dp,
    spacing: Dp = 12.dp,
    content: @Composable ColumnScope.() -> Unit,
) {
    ClientCard(modifier, padding = padding, spacing = spacing, content = content)
}

private enum class Accent(val background: Color, val ink: Color) {
    Blue(ClientColors.BlueSoft, ClientColors.Blue),
    Green(ClientColors.GreenSoft, ClientColors.Green),
    Amber(ClientColors.AmberSoft, ClientColors.Amber),
    Red(ClientColors.RedSoft, Color(0xFFC93448)),
    Violet(Color(0xFFF0ECFF), Color(0xFF7351BB)),
    Neutral(Color(0xFFEDF1F6), Color(0xFF586778)),
}

private fun accent(tone: String) = when (tone) {
    "blue", "info" -> Accent.Blue
    "green", "success" -> Accent.Green
    "amber", "warning" -> Accent.Amber
    "red", "error" -> Accent.Red
    "violet" -> Accent.Violet
    else -> Accent.Neutral
}

@Composable
internal fun StaffIconBox(name: DrawableResource, tone: String = "blue", size: Dp = 40.dp) {
    val colors = accent(tone)
    Box(
        Modifier.size(size).background(colors.background, RoundedCornerShape(30)),
        contentAlignment = Alignment.Center,
    ) {
        StaffIcon(name, size * 0.53f, colors.ink)
    }
}

@Composable
internal fun StaffPill(text: String, tone: String = "neutral", modifier: Modifier = Modifier) {
    val colors = accent(tone)
    Row(
        modifier.background(colors.background, CircleShape).padding(horizontal = 10.dp, vertical = 5.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(Modifier.size(6.dp).background(colors.ink, CircleShape))
        Text(text, style = MaterialTheme.typography.labelSmall, color = colors.ink,
            maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}

@Composable
internal fun StaffAvatar(name: String, size: Dp = 32.dp) {
    val initials = remember(name) {
        name.trim().split(Regex("\\s+")).take(2).joinToString("") { it.take(1) }.uppercase()
    }
    val colors = when (initials.firstOrNull()) {
        'Е' -> Accent.Amber
        'И' -> Accent.Blue
        'М' -> Accent.Violet
        'А' -> Accent.Green
        'В' -> Accent.Red
        else -> Accent.Neutral
    }
    Box(Modifier.size(size).background(colors.background, CircleShape), contentAlignment = Alignment.Center) {
        Text(initials, style = MaterialTheme.typography.labelSmall, color = colors.ink,
            fontSize = (size.value * 0.36f).sp, maxLines = 1)
    }
}

@Composable
internal fun StaffButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    primary: Boolean = false,
    enabled: Boolean = true,
    icon: DrawableResource? = null,
) {
    val ink = if (enabled) ClientColors.Ink else ClientColors.Muted
    val background = when {
        !enabled -> ClientColors.Field
        primary -> ClientColors.Yellow
        else -> Accent.Neutral.background
    }
    Row(
        modifier.heightIn(min = 42.dp)
            .clip(RoundedCornerShape(11.dp))
            .background(background)
            .clickable(enabled = enabled, role = Role.Button, onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
    ) {
        if (icon != null) StaffIcon(icon, 17.dp, ink)
        Text(text, style = MaterialTheme.typography.labelLarge, color = ink, maxLines = 2,
            overflow = TextOverflow.Ellipsis)
    }
}
