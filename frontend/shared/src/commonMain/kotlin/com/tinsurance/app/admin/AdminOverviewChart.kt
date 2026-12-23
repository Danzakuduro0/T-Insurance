package com.tinsurance.app.admin

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tinsurance.app.operator.OperatorTitle
import com.tinsurance.app.staff.StaffCard
import com.tinsurance.app.ui.Caption
import com.tinsurance.app.ui.ClientColors
import kotlin.math.roundToInt

// Демонстрационные почасовые срезы. В DashboardDto сервер передаёт только итоги.
private val arrivals = listOf(5, 13, 16, 25, 30, 42, 50, 53, 58, 66, 68, 75, 86)
private val completions = listOf(2, 4, 10, 11, 18, 22, 30, 36, 39, 44, 52, 55, 63)
private val arrivalColor = Color(0xFF2477EE)
private val completionColor = Color(0xFFF5B913)

private fun hour(index: Int) = (index + 8).toString().padStart(2, '0') + ":00"

@Composable
internal fun DemoOverviewChart(modifier: Modifier) {
    val measurer = rememberTextMeasurer()
    val axis = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp, color = ClientColors.Muted)
    var selected by remember { mutableStateOf<Int?>(null) }
    val last = arrivals.lastIndex
    StaffCard(modifier, spacing = 10.dp) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)) {
            Box(Modifier.weight(1f)) { OperatorTitle("Поступило и обработано") }
            Legend("Поступило", arrivals.last(), arrivalColor)
            Legend("Обработано", completions.last(), completionColor)
        }
        BoxWithConstraints(Modifier.fillMaxWidth().height(222.dp)) {
            val left = 34.dp
            val right = 19.dp
            val step = (maxWidth - left - right) / last
            Canvas(Modifier.fillMaxSize().semantics {
                contentDescription = "С 08:00 до 20:00 поступило ${arrivals.last()} обращений, обработано ${completions.last()}"
            }.pointerInput(step) {
                awaitPointerEventScope {
                    while (true) {
                        val event = awaitPointerEvent()
                        selected = when (event.type) {
                            PointerEventType.Exit -> null
                            PointerEventType.Move, PointerEventType.Press, PointerEventType.Enter ->
                                ((event.changes.first().position.x - left.toPx()) / step.toPx()).roundToInt().coerceIn(0, last)
                            else -> selected
                        }
                    }
                }
            }) {
                val bottom = size.height - 29.dp.toPx()
                val height = bottom - 12.dp.toPx()
                fun x(i: Int) = left.toPx() + i * step.toPx()
                fun y(value: Int) = bottom - height * value / 100f
                val dash = PathEffect.dashPathEffect(floatArrayOf(4.dp.toPx(), 3.dp.toPx()))
                for (n in 0..100 step 25) {
                    drawLine(ClientColors.Line, Offset(x(0), y(n)), Offset(x(last), y(n)), 1.dp.toPx(), pathEffect = dash)
                    val tick = measurer.measure(n.toString(), axis)
                    drawText(tick, topLeft = Offset(x(0) - 9.dp.toPx() - tick.size.width, y(n) - tick.size.height / 2f))
                }
                for (i in 0..last step 2) {
                    val tick = measurer.measure(hour(i), axis)
                    drawText(tick, topLeft = Offset(x(i) - tick.size.width / 2f, bottom + 10.dp.toPx()))
                }
                selected?.let { drawLine(ClientColors.Muted, Offset(x(it), y(100)), Offset(x(it), bottom),
                    1.dp.toPx(), pathEffect = dash) }
                fun series(values: List<Int>, color: Color) {
                    val line = Path().apply {
                        moveTo(x(0), y(values.first()))
                        for (i in 1..last) {
                            val middle = (x(i - 1) + x(i)) / 2
                            cubicTo(middle, y(values[i - 1]), middle, y(values[i]), x(i), y(values[i]))
                        }
                    }
                    drawPath(line, color, style = Stroke(width = 2.7.dp.toPx()))
                    line.lineTo(x(last), bottom)
                    line.lineTo(x(0), bottom)
                    line.close()
                    drawPath(line, Brush.verticalGradient(listOf(color.copy(alpha = 0.15f), Color.Transparent),
                        startY = y(values.last()), endY = bottom))
                    val i = selected ?: last
                    val point = Offset(x(i), y(values[i]))
                    drawCircle(Color.White, 5.dp.toPx(), point)
                    drawCircle(color, 3.5.dp.toPx(), point)
                }
                series(arrivals, arrivalColor)
                series(completions, completionColor)
            }
            selected?.let { i ->
                val x = left + step * i
                Column(
                    Modifier.offset(x = if (i <= last / 2) x + 8.dp else x - 158.dp, y = 8.dp)
                        .width(150.dp).background(ClientColors.Ink, RoundedCornerShape(10.dp)).padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Caption(hour(i), color = Color.White)
                    Caption("Поступило · ${arrivals[i]}", color = Color.White)
                    Caption("Обработано · ${completions[i]}", color = Color.White)
                }
            }
        }
    }
}

@Composable
private fun Legend(label: String, value: Int, color: Color) {
    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(9.dp).background(color, CircleShape))
        Caption(label)
        Text(value.toString(), style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
    }
}
