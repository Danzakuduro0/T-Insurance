package com.tinsurance.app.operator

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.tinsurance.app.data.ApiException
import com.tinsurance.app.ui.*
import kotlinx.coroutines.CancellationException
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.decodeToImageBitmap
import org.jetbrains.compose.resources.painterResource
import ru.tinsurance.api.AnalysisStatus
import ru.tinsurance.api.ClaimFileDto
import ru.tinsurance.api.operator.ClaimCard
import ru.tinsurance.api.operator.OperatorFileDto
import tinsurance.shared.generated.resources.*

@Composable
fun OperatorMaterialsScreen(
    claim: OperatorClaim,
    selected: Int,
    correction: PhotoCorrection?,
    onSelect: (Int) -> Unit,
    onCorrect: (() -> Unit)?,
    onRequest: (() -> Unit)?,
    onDownload: (Int) -> Unit,
    card: ClaimCard? = null,
    loadPhoto: (suspend (Long) -> ByteArray)? = null,
    onBack: (() -> Unit)? = null,
    onOpenPdf: ((Long) -> Unit)? = null,
    actionPending: Boolean = false,
    onQualityReview: (() -> Unit)? = null,
) {
    val item = card?.files?.getOrNull(selected)
    val file = item?.file
    val photo = if (card == null) selected < 4 else file?.isPhoto == true
    val canChange = !actionPending && (card != null || claim.editable)
    var zoom by rememberSaveable(selected, claim.number) { mutableStateOf(100) }
    OperatorBody {
        val subtitle = if (card == null) {
            if (photo) "Фото ${selected + 1} из 4 · Извещение о ДТП" else "Извещение о ДТП · PDF"
        } else file?.documentTypeName
        OperatorHeading("${claim.number} · Материалы", subtitle) {
            if (onBack != null) TextButton(onClick = onBack) { Text("К карточке") }
        }
        if (card != null && file == null) {
            OperatorNotice("Материалы пока не загружены")
            return@OperatorBody
        }
        InsuranceCard(padding = 16.dp) {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                OperatorValue("Клиент", claim.client, Modifier.width(180.dp))
                OperatorValue("Договор", claim.policy, Modifier.width(160.dp))
                OperatorValue("Автомобиль", claim.car.replace(" 2019", ", 2019"), Modifier.width(170.dp))
                OperatorValue("Дата события", if (card == null) "16.10.2026, 18:35" else card.eventAt.operatorDate(), Modifier.width(240.dp))
                OperatorValue("Регистрация", if (card == null) "17.10.2026, 09:41" else card.createdAt.operatorDate(), Modifier.width(238.dp))
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.Top) {
            InsuranceCard(Modifier.width(208.dp), padding = 12.dp, spacing = 12.dp) {
                Label("Материалы дела")
                repeat(card?.files?.size ?: 5) { index ->
                    val attachment = card?.files?.get(index)
                    val name = attachment?.file?.fileLabel ?: if (index < 4) "Фото ${index + 1}" else "Извещение.pdf"
                    Row(
                        Modifier.fillMaxWidth().height(74.dp).clip(RoundedCornerShape(10.dp))
                            .background(if (selected == index) OperatorSelected else androidx.compose.ui.graphics.Color.Transparent)
                            .clickable(role = Role.Tab, onClickLabel = name) { onSelect(index) }
                            .padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        if (attachment == null && index < 4) {
                            OperatorPhoto(Modifier.width(52.dp).height(46.dp), Res.drawable.operator_photo_thumbnail)
                        } else {
                            InsuranceIcon(if (attachment?.file?.isPhoto == true) Res.drawable.operator_file else Res.drawable.operator_pdf, 32.dp)
                        }
                        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(name, style = MaterialTheme.typography.bodySmall, maxLines = 2,
                                overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis)
                            val summary = attachment?.let { "${it.file.statusLabel} · ${it.file.fileSize}" }
                                ?: if (index == 2) "Анализ ожидается" else if (index < 4) "JPG · 2,1 МБ" else "PDF · 1,2 МБ"
                            Text(summary, style = MaterialTheme.typography.labelSmall,
                                color = if (attachment == null && index == 2) InsuranceColors.Blue else InsuranceColors.Muted)
                        }
                    }
                }
            }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                if (photo) {
                    BoxWithConstraints(Modifier.fillMaxWidth().aspectRatio(4f / 3f).clip(RoundedCornerShape(12.dp))) {
                        val width = maxWidth
                        Box(Modifier.fillMaxSize().graphicsLayer(scaleX = zoom / 100f, scaleY = zoom / 100f)) {
                            if (file != null && loadPhoto != null) {
                                val damageArea = item.analysis?.damageArea
                                val area = remember(damageArea) { DamageArea.from(damageArea) }
                                key(file.id) { StoredOperatorPhoto(file, loadPhoto, area) }
                            } else if (card == null) OperatorPhoto(Modifier.fillMaxSize())
                            // Область повреждения экспортирована из Figma отдельно от фотографии.
                            if (card == null && selected != 2) Image(
                                painterResource(Res.drawable.operator_damage_outline), "Область повреждения",
                                Modifier.offset(x = width * (180f / 560f), y = width * (225f / 560f))
                                    .width(width * (240f / 560f)).height(width * (155f / 560f)),
                                contentScale = ContentScale.Fit,
                            )
                        }
                    }
                    Row(Modifier.fillMaxWidth().height(40.dp).background(InsuranceColors.Field).padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        OperatorIconButton(Res.drawable.operator_zoom, "Сбросить масштаб", { zoom = 100 }, 20.dp)
                        Caption("$zoom%", Modifier.width(80.dp), InsuranceColors.Ink)
                        OperatorIconButton(Res.drawable.operator_plus, "Увеличить фото", { zoom = if (zoom >= 200) 100 else zoom + 25 }, 20.dp)
                        if (file == null || file.canRead) {
                            OperatorIconButton(Res.drawable.operator_download, "Скачать фото", { onDownload(selected) }, 20.dp)
                        }
                        Caption(file?.fileLabel ?: "Фото ${selected + 1} · исходный файл", Modifier.weight(1f))
                    }
                    if (card == null) {
                        OperatorNotice("Анализ фото 3 временно недоступен. Файл сохранён, доступна ручная проверка.")
                    } else {
                        file?.hint?.let { OperatorNotice(it, warning = true) }
                    }
                } else {
                    InsuranceCard(padding = 24.dp, spacing = 16.dp) {
                        InsuranceIcon(Res.drawable.operator_pdf, 64.dp)
                        OperatorTitle(file?.fileLabel ?: "Извещение.pdf")
                        Caption(file?.let { "${it.statusLabel} · ${it.fileSize}" } ?: "PDF · 3 страницы · 1,2 МБ")
                        Text(file?.documentTypeName ?: "Извещение о дорожно-транспортном происшествии")
                        if (file == null || file.canRead) {
                            if (file != null && onOpenPdf != null) {
                                InsuranceButton("Открыть PDF", { onOpenPdf(file.id) }, secondary = true)
                            }
                            InsuranceButton("Скачать PDF", { onDownload(selected) })
                        } else file.hint?.let { OperatorNotice(it, warning = true) }
                    }
                }
            }
            if (photo) {
                InsuranceCard(Modifier.width(384.dp), padding = 16.dp, spacing = 12.dp) {
                    OperatorTitle("Результат анализа")
                    if (item != null) {
                        OperatorFileAnalysis(item)
                        if (onQualityReview != null && item.canReviewQuality) {
                            InsuranceButton("Оценить качество фото", onQualityReview, secondary = true, enabled = canChange)
                        }
                    } else {
                        OperatorBadge(
                            when { correction != null -> "Проверено специалистом"; selected == 2 -> "Анализ ожидается"; else -> "Нужна ручная проверка" },
                            Modifier.fillMaxWidth(),
                            when { correction != null -> "success"; selected == 2 -> "info"; else -> "warning" },
                        )
                        OperatorValue(if (correction == null) "Вероятное повреждение" else "Результат специалиста",
                            correction?.result ?: if (selected == 2) "Не определено" else "Царапина")
                        if (selected != 2) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Caption("Уверенность модели", Modifier.weight(1f))
                                Label("64%")
                            }
                            Box(Modifier.fillMaxWidth().height(8.dp).background(InsuranceColors.Field, RoundedCornerShape(4.dp))) {
                                Box(Modifier.fillMaxWidth(.64f).fillMaxHeight().background(InsuranceColors.Yellow, RoundedCornerShape(4.dp)))
                            }
                            Caption("Порог уверенности — 75%")
                            OperatorValue("Деталь", "Передняя левая дверь · 87%")
                        }
                        Label("Проверки качества фото")
                        if (selected == 2) Caption("Автоматическая проверка пока недоступна")
                        else listOf("Резкость — подходит", "Освещение — подходит", "Разрешение подходит").forEach { text ->
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                InsuranceIcon(Res.drawable.operator_check_green, 22.dp)
                                Label(text, Modifier.weight(1f), InsuranceColors.Green)
                            }
                        }
                    }
                    if (onCorrect != null) InsuranceButton("Проверить результат", onCorrect, enabled = canChange)
                    if (onRequest != null) InsuranceButton("Запросить другое фото", onRequest, secondary = true, enabled = canChange)
                    if (card == null && !claim.editable) {
                        Caption(if (claim.colleague) "Только просмотр · ${claim.operator}" else "Возьмите обращение в работу для изменения")
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalResourceApi::class)
@Composable
private fun StoredOperatorPhoto(file: ClaimFileDto, load: suspend (Long) -> ByteArray, area: DamageArea?) {
    if (!file.canRead) {
        Box(Modifier.fillMaxSize().background(InsuranceColors.Field), contentAlignment = Alignment.Center) {
            Caption("Фото недоступно")
        }
        return
    }
    var attempt by remember { mutableStateOf(0) }
    val loaded by produceState<OperatorLoad<ImageBitmap>>(OperatorLoad.Loading, file.id, attempt) {
        value = OperatorLoad.Loading
        value = try {
            OperatorLoad.Ready(load(file.id).decodeToImageBitmap())
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (error: ApiException) {
            OperatorLoad.Failed(error.message ?: "Не удалось загрузить фото")
        } catch (_: Throwable) {
            OperatorLoad.Failed("Не удалось открыть фото")
        }
    }
    when (val result = loaded) {
        OperatorLoad.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Caption("Загрузка фото…") }
        is OperatorLoad.Ready -> {
            val bitmap = result.value
            val frame = Modifier.fillMaxSize().drawWithContent {
                drawContent()
                if (area != null) {
                    val bounds = area.inPreview(Size(bitmap.width.toFloat(), bitmap.height.toFloat()), size)
                    drawRect(InsuranceColors.Yellow, bounds.topLeft, bounds.size, style = Stroke(2.dp.toPx()))
                }
            }
            Image(bitmap, file.fileLabel, frame, contentScale = ContentScale.Fit)
        }
        is OperatorLoad.Failed -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Caption(result.message)
                TextButton(onClick = { attempt++ }) { Text("Повторить") }
            }
        }
    }
}

@Composable
private fun OperatorFileAnalysis(item: OperatorFileDto) {
    val analysis = item.analysis
    OperatorBadge(
        item.analysisStatus.operatorTitle, Modifier.fillMaxWidth(),
        if (item.analysisStatus == AnalysisStatus.DONE) "success" else "neutral",
    )
    if (analysis != null) {
        OperatorValue("Вероятное повреждение", damageTitle(analysis.damageType))
        analysis.damageConfidence?.let { OperatorValue("Уверенность модели", "${(it * 100).toInt()}%") }
        analysis.carPart?.let { OperatorValue("Деталь", it) }
        OperatorValue("Автоматическая проверка качества", analysis.qualityOk.qualityLabel())
    }
    item.qualityReview?.let { review ->
        OperatorValue("Оценка сотрудника", review.acceptable.qualityLabel())
        Caption(listOfNotNull(review.actorName, review.at.operatorDate()).joinToString(" · "))
        Caption(review.reason)
    }
    item.foundInOtherClaim?.let { OperatorNotice("${it.matchTitle} в обращении ${it.claimNumber}", warning = true) }
}
