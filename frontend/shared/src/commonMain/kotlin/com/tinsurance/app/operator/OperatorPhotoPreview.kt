package com.tinsurance.app.operator

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.tinsurance.app.data.ApiException
import com.tinsurance.app.staff.StaffCard
import com.tinsurance.app.staff.StaffIcon
import com.tinsurance.app.ui.Caption
import com.tinsurance.app.ui.ClientColors
import com.tinsurance.app.ui.Label
import kotlinx.coroutines.CancellationException
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.decodeToImageBitmap
import org.jetbrains.compose.resources.painterResource
import ru.tinsurance.api.operator.OperatorFileDto
import tinsurance.shared.generated.resources.*

@OptIn(ExperimentalResourceApi::class)
@Composable
internal fun OperatorPhotoPreview(
    item: OperatorFileDto?,
    selected: Int,
    counter: String,
    load: (suspend (Long) -> ByteArray)?,
    onDownload: () -> Unit,
) {
    val file = item?.file
    var attempt by remember { mutableIntStateOf(0) }
    val photo by produceState<OperatorLoad<ImageBitmap>>(OperatorLoad.Loading, file?.id, attempt) {
        if (file == null || !file.canRead || load == null) return@produceState
        value = OperatorLoad.Loading
        value = try {
            OperatorLoad.Ready(load(file.id).decodeToImageBitmap())
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (error: ApiException) {
            OperatorLoad.Failed(error.message ?: "Не удалось загрузить фото")
        } catch (_: Exception) {
            OperatorLoad.Failed("Не удалось открыть фото")
        }
    }
    val area = remember(item?.analysis?.damageArea) { DamageArea.from(item?.analysis?.damageArea) }
    var zoom by rememberSaveable { mutableIntStateOf(100) }
    var expanded by rememberSaveable { mutableStateOf(false) }
    val available = file == null || (file.canRead && load != null && photo is OperatorLoad.Ready)
    val panel: @Composable (Boolean) -> Unit = { fullscreen ->
        StaffCard(Modifier.widthIn(max = if (fullscreen) 1200.dp else 610.dp), padding = 0.dp, spacing = 0.dp) {
            val frame = if (fullscreen) Modifier.weight(1f).fillMaxWidth() else Modifier.fillMaxWidth().aspectRatio(4f / 3)
            Box(
                frame.background(ClientColors.Field).clipToBounds()
                    .clickable(enabled = available, role = Role.Button, onClickLabel = if (fullscreen) "Свернуть" else "Развернуть") {
                        expanded = !fullscreen
                    },
                contentAlignment = Alignment.Center,
            ) {
                val result = photo
                when {
                    file == null -> ZoomablePhoto(zoom) { DemoDamagePhoto(selected) }
                    !file.canRead || load == null -> Caption("Фото недоступно")
                    result is OperatorLoad.Ready -> ZoomablePhoto(zoom) {
                        val bitmap = result.value
                        val image = Modifier.fillMaxSize().drawWithContent {
                            drawContent()
                            if (area != null) {
                                val source = Size(bitmap.width.toFloat(), bitmap.height.toFloat())
                                val bounds = area.inPreview(source, size)
                                drawRect(ClientColors.Yellow, bounds.topLeft, bounds.size, style = Stroke(2.dp.toPx()))
                            }
                        }
                        Image(bitmap, file.fileLabel, image, contentScale = ContentScale.Fit)
                    }
                    result is OperatorLoad.Failed -> Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Caption(result.message)
                        TextButton(onClick = { attempt++ }) { Text("Повторить") }
                    }
                    else -> Caption("Загрузка фото…")
                }
                Caption(
                    counter,
                    Modifier.align(Alignment.TopStart).padding(14.dp)
                        .background(Color(0xAA151920), RoundedCornerShape(9.dp))
                        .padding(horizontal = 12.dp, vertical = 7.dp),
                    Color.White,
                )
            }
            Row(Modifier.fillMaxWidth().padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                if (available) {
                    FileAction(Res.drawable.ic_minus, "Уменьшить фото", enabled = zoom > 50) { zoom -= 25 }
                    Box(
                        Modifier.width(58.dp).height(40.dp).clickable(
                            role = Role.Button, onClickLabel = "Сбросить масштаб",
                        ) { zoom = 100 },
                        contentAlignment = Alignment.Center,
                    ) { Label("$zoom%") }
                    FileAction(Res.drawable.ic_plus, "Увеличить фото", enabled = zoom < 250) { zoom += 25 }
                }
                Spacer(Modifier.weight(1f))
                if (fullscreen) FileAction(Res.drawable.ic_close, "Закрыть фото") { expanded = false }
                else if (available) FileAction(Res.drawable.ic_expand, "Развернуть фото") { expanded = true }
                if (file?.canRead != false) FileAction(Res.drawable.ic_download, "Скачать фото", onClick = onDownload)
            }
        }
    }
    panel(false)
    if (expanded && available) OperatorModal({ expanded = false }) {
        Box(Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) { panel(true) }
    }
}

@Composable
private fun ZoomablePhoto(zoom: Int, content: @Composable () -> Unit) {
    val scale = zoom / 100f
    var shift by remember(zoom) { mutableStateOf(Offset.Zero) }
    val pan = if (zoom <= 100) Modifier else Modifier.pointerInput(zoom) {
        detectDragGestures { change, distance ->
            change.consume()
            val dx = size.width * (scale - 1) / 2
            val dy = size.height * (scale - 1) / 2
            shift = Offset((shift.x + distance.x).coerceIn(-dx, dx), (shift.y + distance.y).coerceIn(-dy, dy))
        }
    }
    Box(Modifier.fillMaxSize().then(pan).graphicsLayer {
        scaleX = scale
        scaleY = scale
        translationX = shift.x
        translationY = shift.y
    }, contentAlignment = Alignment.Center) { content() }
}

@Composable
private fun DemoDamagePhoto(selected: Int) {
    BoxWithConstraints(Modifier.aspectRatio(4f / 3f)) {
        DemoThumbnail(selected, Modifier.fillMaxSize())
        if (selected != 2) Image(
            painterResource(Res.drawable.operator_damage_outline), "Область повреждения",
            Modifier.offset(x = maxWidth * .32f, y = maxHeight * .5f)
                .width(maxWidth * .43f).height(maxHeight * .37f),
            contentScale = ContentScale.Fit,
        )
    }
}

@Composable
internal fun DemoThumbnail(index: Int, modifier: Modifier) {
    val resource = if (index == 2) Res.drawable.operator_photo_dark else Res.drawable.operator_photo_door
    Image(
        painterResource(resource), "Фото ${index + 1}", modifier, contentScale = ContentScale.Crop,
        alignment = when (index) {
            1 -> Alignment.TopCenter
            3 -> Alignment.BottomCenter
            else -> Alignment.Center
        },
    )
}

@Composable
internal fun FileAction(icon: DrawableResource, description: String, enabled: Boolean = true, onClick: () -> Unit) {
    Box(
        Modifier.size(40.dp).clip(RoundedCornerShape(10.dp))
            .clickable(enabled = enabled, role = Role.Button, onClickLabel = description, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        StaffIcon(icon, 19.dp, if (enabled) ClientColors.Ink else ClientColors.Line, description)
    }
}
