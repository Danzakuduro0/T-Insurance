package com.tinsurance.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@Composable
internal fun ClientIcon(
    image: DrawableResource,
    size: Dp = 22.dp,
    color: Color = ClientColors.Ink,
    modifier: Modifier = Modifier,
    description: String? = null,
) {
    Icon(painterResource(image), description, modifier.size(size), tint = color)
}

@Composable
internal fun ClientTitle(text: String) {
    Text(
        text,
        modifier = Modifier.fillMaxWidth().semantics { heading() },
        style = MaterialTheme.typography.headlineSmall,
        fontSize = 28.sp,
        lineHeight = 34.sp,
        letterSpacing = (-0.85).sp,
    )
}

@Composable
internal fun ClientCard(
    modifier: Modifier = Modifier,
    background: Color = Color.White,
    border: Color? = ClientColors.Line,
    padding: Dp = 16.dp,
    spacing: Dp = 8.dp,
    onClick: (() -> Unit)? = null,
    borderWidth: Dp = 1.dp,
    content: @Composable ColumnScope.() -> Unit,
) {
    val radius = 18.dp
    val shape = RoundedCornerShape(radius)
    Column(
        modifier.fillMaxWidth()
            .drawBehind {
                drawRoundRect(
                    Color(0x07344762),
                    topLeft = Offset(0f, 3.dp.toPx()),
                    size = size,
                    cornerRadius = CornerRadius(radius.toPx()),
                )
            }
            .clip(shape)
            .background(background)
            .then(if (border == null) Modifier else Modifier.border(borderWidth, border, shape))
            .then(if (onClick == null) Modifier else Modifier.clickable(role = Role.Button, onClick = onClick))
            .padding(padding),
        verticalArrangement = Arrangement.spacedBy(spacing),
        content = content,
    )
}

@Composable
internal fun ClientButton(
    text: String,
    onClick: () -> Unit,
    secondary: Boolean = false,
    enabled: Boolean = true,
    icon: DrawableResource? = null,
) {
    val color = if (enabled) ClientColors.Ink else ClientColors.Muted
    Row(
        Modifier.fillMaxWidth()
            .heightIn(min = if (secondary) 52.dp else 54.dp)
            .clip(RoundedCornerShape(15.dp))
            .background(if (secondary || !enabled) ClientColors.Field else ClientColors.Yellow)
            .clickable(enabled = enabled, role = Role.Button, onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (icon != null) ClientIcon(icon, 21.dp, color)
        Text(
            text,
            color = color,
            style = MaterialTheme.typography.labelLarge,
            fontSize = 15.5.sp,
            textAlign = TextAlign.Center,
        )
    }
}
