package com.tinsurance.app.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.painterResource
import tinsurance.shared.generated.resources.*

@Composable
internal fun WebLoginCard(
    staff: Boolean,
    compact: Boolean,
    mobile: Boolean,
    form: @Composable () -> Unit,
) {
    val shape = RoundedCornerShape(if (mobile) 22.dp else if (compact) 25.dp else 30.dp)
    val card = Modifier.widthIn(max = if (compact) 504.dp else 1032.dp).fillMaxWidth()
        .shadow(6.dp, shape, ambientColor = Color(0x35213B60), spotColor = Color(0x25213B60))
        .background(Color.White).border(1.dp, Color(0xFFE8EBF0), shape)
    if (compact) {
        Column(card.padding(if (mobile) 0.dp else 12.dp)) {
            LoginBanner(staff, compact, mobile, Modifier.fillMaxWidth().heightIn(min = 138.dp))
            Box(Modifier.padding(start = 20.dp, end = 20.dp, top = 22.dp, bottom = if (mobile) 13.dp else 7.dp)) {
                form()
            }
        }
    } else {
        Box(card.heightIn(min = 568.dp).padding(14.dp)) {
            Box(Modifier.matchParentSize()) {
                LoginBanner(staff, compact, mobile, Modifier.fillMaxWidth(0.486f).fillMaxHeight())
            }
            Box(
                Modifier.align(Alignment.CenterEnd).fillMaxWidth(0.514f).padding(horizontal = 32.dp, vertical = 34.dp),
                contentAlignment = Alignment.Center,
            ) {
                Box(Modifier.widthIn(max = 386.dp)) { form() }
            }
        }
    }
}

@Composable
private fun LoginBanner(staff: Boolean, compact: Boolean, mobile: Boolean, modifier: Modifier) {
    val gradient = if (staff) {
        listOf(Color(0xFFF4F4FF), Color(0xFFE6EAFF), Color(0xFFD9E3FF))
    } else {
        listOf(Color(0xFFF1F7FF), Color(0xFFDEECFF), Color(0xFFD1E4FF))
    }
    val shape = RoundedCornerShape(if (mobile) 0.dp else if (compact) 17.dp else 20.dp)
    Box(
        modifier.clip(shape).background(Brush.linearGradient(gradient)).drawBehind {
            val center = if (compact) Offset(size.width * .87f, size.height * .58f)
                else Offset(size.width * .62f, size.height * 1.03f)
            val radii = if (compact) Size(size.width * .18f, size.width * .18f)
                else Size(size.width * .7f, size.width * .46f)
            rotate(if (compact) 0f else -18f, center) {
                repeat(3) { i ->
                    val r = radii * (1f + .18f * i)
                    drawOval(
                        Color.White.copy(alpha = .7f - i * .14f), center - Offset(r.width, r.height),
                        r * 2f, style = Stroke(1.2.dp.toPx()),
                    )
                }
            }
        },
        contentAlignment = if (compact) Alignment.CenterStart else Alignment.TopStart,
    ) {
        Box(Modifier.matchParentSize(), contentAlignment = if (compact) Alignment.CenterEnd else Alignment.BottomCenter) {
            val fraction = if (compact) {
                if (staff) .36f else .40f
            } else {
                if (staff) .88f else .94f
            }
            Image(
                painterResource(if (staff) Res.drawable.auth_staff else Res.drawable.auth_client), null,
                Modifier.padding(end = if (compact) 10.dp else 0.dp, bottom = if (compact) 0.dp else 32.dp)
                    .fillMaxWidth(fraction).aspectRatio(4f / 3),
            )
        }
        Column(
            Modifier.padding(horizontal = if (compact) 20.dp else 34.dp, vertical = if (compact) 17.dp else 42.dp)
                .fillMaxWidth(if (compact) .58f else 1f),
            verticalArrangement = Arrangement.spacedBy(if (compact) 8.dp else 14.dp),
        ) {
            Text(
                if (staff) "Кабинет сотрудника" else "Личный кабинет",
                Modifier.semantics { heading() }, style = MaterialTheme.typography.headlineSmall,
                fontSize = if (mobile) 21.sp else if (compact) 24.sp else 33.sp,
                lineHeight = if (compact) 27.sp else 38.sp,
                letterSpacing = if (compact) (-.8).sp else (-1.25).sp,
            )
            Text(
                if (staff) "Проверяйте материалы и управляйте очередью обращений."
                else "Сообщайте о страховых случаях и следите за статусом обращений.",
                Modifier.widthIn(max = if (compact) 258.dp else 347.dp),
                style = MaterialTheme.typography.bodyMedium, color = Color(0xFF4B5E76),
                fontSize = if (mobile) 13.sp else if (compact) 13.5.sp else 16.sp,
                lineHeight = if (compact) 19.sp else 24.sp,
            )
        }
    }
}
