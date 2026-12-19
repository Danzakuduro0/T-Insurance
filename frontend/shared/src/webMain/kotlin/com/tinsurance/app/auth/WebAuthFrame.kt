package com.tinsurance.app.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tinsurance.app.ui.ClientColors
import com.tinsurance.app.ui.ClientIcon
import com.tinsurance.app.ui.InsuranceTheme
import tinsurance.shared.generated.resources.*

@Composable
internal fun WebAuthFrame(
    onDemo: (() -> Unit)?,
    content: @Composable (compact: Boolean, mobile: Boolean) -> Unit,
) {
    InsuranceTheme(client = true) {
        BoxWithConstraints(Modifier.fillMaxSize().background(Color(0xFFF4F6F9)).imePadding()) {
            val compact = maxWidth <= 940.dp
            val mobile = maxWidth <= 535.dp
            val short = maxHeight <= 760.dp
            val margin = when {
                mobile -> 12.dp
                compact -> 18.dp
                else -> 32.dp
            }
            val headerHeight = if (compact || short) 64.dp else 76.dp
            val footerHeight = if (short) 44.dp else if (compact) 60.dp else 76.dp
            val bodyHeight = (maxHeight - headerHeight - footerHeight - 1.dp).coerceAtLeast(0.dp)
            Column(
                Modifier.fillMaxSize().verticalScroll(rememberScrollState()).heightIn(min = maxHeight),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                AuthHeader(onDemo, mobile, headerHeight)
                HorizontalDivider(color = ClientColors.Line)
                Box(
                    Modifier.fillMaxWidth().heightIn(min = bodyHeight).padding(
                        horizontal = margin,
                        vertical = if (short) 15.dp else if (compact) 22.dp else 40.dp,
                    ),
                    contentAlignment = Alignment.Center,
                ) {
                    content(compact, mobile)
                }
                Box(Modifier.height(footerHeight), contentAlignment = Alignment.Center) {
                    ClientIcon(Res.drawable.auth_shield, 17.dp, ClientColors.Muted)
                }
            }
        }
    }
}

@Composable
private fun AuthHeader(onDemo: (() -> Unit)?, mobile: Boolean, height: Dp) {
    Box(Modifier.fillMaxWidth().background(Color.White), contentAlignment = Alignment.Center) {
        Row(
            Modifier.widthIn(max = 1328.dp).fillMaxWidth().heightIn(min = height)
                .padding(horizontal = if (mobile) 13.dp else 32.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(if (mobile) 8.dp else 10.dp),
        ) {
            Box(
                Modifier.size(if (mobile) 33.dp else 38.dp).background(ClientColors.Yellow, RoundedCornerShape(11.dp)),
                contentAlignment = Alignment.Center,
            ) {
                Text("Т", style = MaterialTheme.typography.titleMedium, fontSize = if (mobile) 21.sp else 24.sp)
            }
            Text(
                "Страхование", Modifier.weight(1f), style = MaterialTheme.typography.titleMedium,
                fontSize = if (mobile) 15.sp else 18.sp, letterSpacing = (-0.55).sp,
            )
            if (onDemo != null) {
                Row(
                    Modifier.clip(RoundedCornerShape(12.dp)).background(ClientColors.Field)
                        .clickable(role = Role.Button, onClick = onDemo).heightIn(min = 44.dp)
                        .padding(horizontal = if (mobile) 10.dp else 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    ClientIcon(Res.drawable.auth_play, if (mobile) 16.dp else 19.dp)
                    Text("Деморежим", style = MaterialTheme.typography.labelLarge, fontSize = if (mobile) 13.sp else 14.sp)
                }
            }
        }
    }
}
