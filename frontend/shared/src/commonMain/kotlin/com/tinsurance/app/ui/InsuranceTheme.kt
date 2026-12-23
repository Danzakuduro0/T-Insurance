package com.tinsurance.app.ui

import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import tinsurance.shared.generated.resources.*

object InsuranceColors {
    val Yellow = Color(0xFFFFDD2D)
    val Ink = Color(0xFF222222)
    val Muted = Color(0xFF757A80)
    val Field = Color(0xFFF0F1F3)
    val Line = Color(0xFFE3E6EA)
    val Blue = Color(0xFF2477E8)
    val BlueSoft = Color(0xFFEAF2FF)
    val Green = Color(0xFF209C63)
    val GreenSoft = Color(0xFFE8F7EE)
    val Amber = Color(0xFFB36A16)
    val AmberSoft = Color(0xFFFFF3D8)
    val Red = Color(0xFFD94351)
    val RedSoft = Color(0xFFFFF0F1)
}

internal object ClientColors {
    val Yellow = InsuranceColors.Yellow
    val Ink = Color(0xFF1D2026)
    val Muted = Color(0xFF616C7B)
    val Field = Color(0xFFF3F5F8)
    val Line = Color(0xFFE3E7ED)
    val Blue = Color(0xFF1665D8)
    val BlueSoft = InsuranceColors.BlueSoft
    val Green = Color(0xFF147950)
    val GreenSoft = Color(0xFFE3F7EC)
    val Amber = Color(0xFF95540B)
    val AmberSoft = Color(0xFFFFF2D8)
    val Red = Color(0xFFDC3B4D)
    val RedSoft = InsuranceColors.RedSoft
}

internal val LocalClientStyle = staticCompositionLocalOf { false }

@Composable
fun InsuranceTheme(client: Boolean = false, content: @Composable () -> Unit) {
    val ink = if (client) ClientColors.Ink else InsuranceColors.Ink
    val inter =
        FontFamily(
            Font(Res.font.inter_regular, FontWeight.Normal),
            Font(Res.font.inter_semibold, FontWeight.SemiBold),
            Font(Res.font.inter_bold, FontWeight.Bold),
        )
    fun text(size: Int, height: Int, weight: FontWeight = FontWeight.Normal) =
        TextStyle(
            fontFamily = inter,
            fontSize = size.sp,
            lineHeight = height.sp,
            fontWeight = weight,
            letterSpacing = if (client && size >= 14) (-0.2).sp else 0.sp,
            lineHeightStyle =
                LineHeightStyle(LineHeightStyle.Alignment.Center, LineHeightStyle.Trim.None),
        )
    MaterialTheme(
        colorScheme =
            lightColorScheme(
                primary = if (client) ClientColors.Blue else InsuranceColors.Blue,
                onPrimary = Color.White,
                primaryContainer = InsuranceColors.Yellow,
                onPrimaryContainer = ink,
                background = Color.White,
                surface = Color.White,
                onSurface = ink,
                onSurfaceVariant = if (client) ClientColors.Muted else InsuranceColors.Muted,
                onBackground = ink,
                error = InsuranceColors.Red,
            ),
        typography =
            Typography(
                headlineSmall = text(24, 32, FontWeight.Bold),
                titleMedium = text(18, 24, FontWeight.Bold),
                labelLarge = text(if (client) 15 else 14, 20, FontWeight.SemiBold),
                bodyMedium = text(14, 20),
                bodySmall = if (client) text(13, 18) else text(12, 16),
                labelSmall = text(10, 14),
            ),
        content = {
            CompositionLocalProvider(
                LocalClientStyle provides client,
                LocalContentColor provides ink,
                content = content,
            )
        },
    )
}
