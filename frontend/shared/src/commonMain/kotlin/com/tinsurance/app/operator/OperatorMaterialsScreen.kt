package com.tinsurance.app.operator

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.tinsurance.app.staff.*
import com.tinsurance.app.ui.Caption
import com.tinsurance.app.ui.ClientColors
import com.tinsurance.app.ui.Label
import ru.tinsurance.api.AnalysisStatus
import ru.tinsurance.api.ClaimFileDto
import ru.tinsurance.api.FileStatus
import ru.tinsurance.api.operator.ClaimCard
import ru.tinsurance.api.operator.OperatorFileDto
import kotlin.math.roundToInt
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
    onQueue: (() -> Unit)? = null,
    onHistory: (() -> Unit)? = null,
    onComplete: (() -> Unit)? = null,
    onRequestMaterials: (() -> Unit)? = null,
    correctionFor: (Int) -> PhotoCorrection? = { null },
) {
    val item = card?.files?.getOrNull(selected)
    val file = item?.file
    val photo = if (card == null) selected in 0 until DemoPhotoCount else file?.isPhoto == true
    val canChange = !actionPending && (card != null || claim.editable)
    val count = card?.files?.count { it.file.isPhoto } ?: DemoPhotoCount
    StaffBody {
        OperatorCaseHeader(
            claim, card, if (photo) CaseTab.Analysis else CaseTab.Files,
            onQueue, onBack, onSelect, onHistory, onRequestMaterials, onComplete, actionPending,
        )
        when {
            card.materialCount == 0 -> OperatorNotice("Материалы пока не загружены")
            selected !in 0 until card.materialCount -> FilesTable(card, count, correctionFor, onSelect)
            else -> Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                FilePicker(card, selected, onSelect)
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    if (photo) {
                        val number = card?.files?.take(selected + 1)?.count { it.file.isPhoto } ?: selected + 1
                        key(claim.number, selected, file?.id) {
                            OperatorPhotoPreview(item, selected, "Фото $number из $count", loadPhoto) { onDownload(selected) }
                        }
                        if (card == null) OperatorNotice(
                            if (selected == 2) "Фото тёмное. Для проверки нужен снимок при дневном свете."
                            else "Фото 3 недоступно для автоматического анализа. Файл сохранён, его можно проверить вручную.",
                        )
                    } else {
                        DocumentPreview(file, onOpenPdf) { onDownload(selected) }
                    }
                    file?.hint?.let { OperatorNotice(it, warning = true) }
                }
                StaffCard(Modifier.width(304.dp), spacing = 14.dp) {
                    if (photo) {
                        OperatorTitle("Результат анализа")
                        if (item == null) DemoAnalysis(selected, correction) else OperatorFileAnalysis(item)
                        if (onQualityReview != null && item?.canReviewQuality == true) StaffButton(
                            "Оценить качество фото", onQualityReview, Modifier.fillMaxWidth(), enabled = canChange,
                        )
                        if (onCorrect != null) StaffButton(
                            "Проверить результат", onCorrect, Modifier.fillMaxWidth(),
                            primary = true, enabled = canChange, icon = Res.drawable.ic_pen,
                        )
                        if (onRequest != null) StaffButton(
                            "Запросить другое фото", onRequest, Modifier.fillMaxWidth(), enabled = canChange,
                        )
                    } else {
                        OperatorTitle("Документ")
                        FileStatusPill(item, selected, null)
                        Label(file?.documentTypeName ?: "Извещение о ДТП")
                        Caption(file?.uploadedAt?.operatorDate() ?: "17 октября, 09:41")
                        if (onRequestMaterials != null) StaffButton(
                            "Запросить документ", onRequestMaterials, Modifier.fillMaxWidth(),
                            primary = true, enabled = canChange,
                        )
                    }
                    item?.foundInOtherClaim?.let { OperatorNotice("${it.matchTitle} в обращении ${it.claimNumber}", warning = true) }
                    if (card == null && !claim.editable) Caption(
                        if (claim.colleague) "Только просмотр · ${claim.operator}" else "Только просмотр",
                    )
                }
            }
        }
    }
}

@Composable
private fun FilesTable(
    card: ClaimCard?,
    photoCount: Int,
    correctionFor: (Int) -> PhotoCorrection?,
    onSelect: (Int) -> Unit,
) {
    StaffCard(padding = 0.dp, spacing = 0.dp) {
        Row(
            Modifier.fillMaxWidth().padding(20.dp), verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            OperatorTitle("Материалы дела")
            MaterialCount(card.materialCount)
            Spacer(Modifier.weight(1f))
            Caption("Фотографии · $photoCount      Документы · ${card.materialCount - photoCount}")
        }
        Row(Modifier.fillMaxWidth().background(ClientColors.Field).padding(horizontal = 20.dp, vertical = 13.dp)) {
            Caption("Файл", Modifier.weight(28f))
            Caption("Категория", Modifier.weight(24f))
            Caption("Загружен", Modifier.weight(18f))
            Caption("Результат проверки", Modifier.weight(22f))
            Spacer(Modifier.width(100.dp))
        }
        repeat(card.materialCount) { index ->
            val item = card?.files?.get(index)
            OperatorRule()
            Row(
                Modifier.fillMaxWidth().heightIn(min = 82.dp)
                    .clickable(role = Role.Button, onClickLabel = "Открыть файл") { onSelect(index) }
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                FileLabel(item?.file, index, Modifier.weight(28f).padding(end = 14.dp))
                Text(
                    item?.file?.documentTypeName ?: demoCategories[index],
                    Modifier.weight(24f).padding(end = 12.dp), style = MaterialTheme.typography.bodyMedium,
                )
                Text(
                    item?.file?.uploadedAt?.operatorDate() ?: "17 октября, 09:41",
                    Modifier.weight(18f), style = MaterialTheme.typography.bodyMedium,
                )
                Box(Modifier.weight(22f)) { FileStatusPill(item, index, correctionFor(index)) }
                Row(Modifier.width(100.dp), horizontalArrangement = Arrangement.End, verticalAlignment = Alignment.CenterVertically) {
                    Text("Открыть", color = ClientColors.Blue, style = MaterialTheme.typography.labelMedium)
                    StaffIcon(Res.drawable.ic_chev, 17.dp, ClientColors.Blue)
                }
            }
        }
    }
    if (card == null && correctionFor(2) == null) OperatorNotice(
        "Автоматическая проверка фото 3 не завершена. Вы можете оценить снимок вручную.",
    )
}

@Composable
private fun FilePicker(card: ClaimCard?, selected: Int, onSelect: (Int) -> Unit) {
    StaffCard(Modifier.width(205.dp), padding = 10.dp, spacing = 0.dp) {
        Row(
            Modifier.padding(start = 8.dp, top = 8.dp, bottom = 12.dp),
            verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            OperatorTitle("Файлы")
            MaterialCount(card.materialCount)
        }
        Column(Modifier.selectableGroup()) {
            repeat(card.materialCount) { index ->
                val active = selected == index
                val shape = RoundedCornerShape(12.dp)
                val highlight = if (active) Modifier.background(Color(0xFFFFF8D7)).border(1.dp, Color(0xFFF6D451), shape)
                    else Modifier
                FileLabel(
                    card?.files?.get(index)?.file, index,
                    Modifier.fillMaxWidth().heightIn(min = 74.dp).clip(shape).then(highlight)
                        .selectable(active, role = Role.Tab) { onSelect(index) }.padding(9.dp),
                )
            }
        }
    }
}

private val demoCategories = listOf(
    "Общий вид автомобиля", "Передняя левая дверь", "Повреждение крупно", "Дверь под углом", "Извещение о ДТП",
)
private val demoSizes = listOf("JPG · 2,1 МБ", "JPG · 1,8 МБ", "JPG · 2,4 МБ", "JPG · 1,6 МБ", "PDF · 1,2 МБ")

@Composable
private fun FileLabel(file: ClaimFileDto?, index: Int, modifier: Modifier) {
    val photo = file?.isPhoto ?: (index < DemoPhotoCount)
    val name = file?.fileLabel ?: if (photo) "Фото ${index + 1}" else "Извещение.pdf"
    Row(modifier, verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        if (file == null && photo) DemoThumbnail(index, Modifier.size(52.dp, 48.dp).clip(RoundedCornerShape(8.dp)))
        else StaffIconBox(if (photo) Res.drawable.ic_image else Res.drawable.ic_file, if (photo) "blue" else "red", 46.dp)
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(name, style = MaterialTheme.typography.labelMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
            Caption(if (file == null) demoSizes[index] else "${file.mimeType.substringAfter('/').uppercase()} · ${file.fileSize}")
        }
    }
}

@Composable
private fun FileStatusPill(item: OperatorFileDto?, index: Int, correction: PhotoCorrection?) {
    if (item == null) {
        when {
            index == DemoPhotoCount -> StaffPill("Загружен", "blue")
            correction != null -> StaffPill("Исправлено", "green")
            index == 2 -> StaffPill("Анализ недоступен")
            else -> StaffPill("Нужна проверка", "amber")
        }
        return
    }
    val file = item.file
    when {
        file.status == FileStatus.REJECTED -> StaffPill(file.statusLabel, "red")
        file.status != FileStatus.ACCEPTED -> StaffPill(file.statusLabel)
        file.isPhoto && item.analysisStatus != AnalysisStatus.NOT_REQUIRED -> AnalysisPill(item)
        else -> StaffPill(file.statusLabel, "green")
    }
}

@Composable
private fun DocumentPreview(file: ClaimFileDto?, onOpenPdf: ((Long) -> Unit)?, onDownload: () -> Unit) {
    val pdf = file == null || file.mimeType == "application/pdf"
    StaffCard {
        Column(
            Modifier.fillMaxWidth().heightIn(min = 340.dp).background(ClientColors.Field, RoundedCornerShape(12.dp)).padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        ) {
            StaffIcon(Res.drawable.ic_file, 48.dp, ClientColors.Red)
            OperatorTitle(file?.fileLabel ?: "Извещение.pdf")
            Caption(file?.fileSize ?: "PDF · 3 страницы · 1,2 МБ")
            if (file?.canRead != false) {
                if (pdf && file != null && onOpenPdf != null) StaffButton("Открыть PDF", { onOpenPdf(file.id) })
                StaffButton(if (pdf) "Скачать PDF" else "Скачать файл", onDownload, primary = true, icon = Res.drawable.ic_download)
            }
        }
    }
}

@Composable
private fun AnalysisPill(item: OperatorFileDto) {
    val tone = when (item.analysisStatus) {
        AnalysisStatus.DONE -> if (item.analysis?.qualityOk == false) "amber" else "green"
        AnalysisStatus.FAILED -> "amber"
        AnalysisStatus.PENDING -> "blue"
        AnalysisStatus.NOT_REQUIRED -> "neutral"
    }
    StaffPill(item.analysisStatus.operatorTitle, tone)
}

@Composable
private fun OperatorFileAnalysis(item: OperatorFileDto) {
    AnalysisPill(item)
    item.analysis?.let { analysis ->
        OperatorValue("Вероятное повреждение", if (analysis.damageDetected == false) "Не выявлено" else damageTitle(analysis.damageType))
        analysis.damageConfidence?.takeIf { it.isFinite() }?.let { ConfidenceBar((it * 100).roundToInt().coerceIn(0, 100)) }
        analysis.carPart?.let { OperatorValue("Деталь", it) }
        OperatorRule()
        OperatorValue("Автоматическая проверка качества", analysis.qualityOk.qualityLabel())
    }
    item.qualityReview?.let { review ->
        OperatorValue("Оценка сотрудника", review.acceptable.qualityLabel())
        Caption(listOfNotNull(review.actorName, review.at.operatorDate()).joinToString(" · "))
        Caption(review.reason)
    }
}

@Composable
private fun DemoAnalysis(selected: Int, correction: PhotoCorrection?) {
    when {
        correction != null -> StaffPill("Исправлено вручную", "green")
        selected == 2 -> StaffPill("Анализ недоступен")
        else -> StaffPill("Нужна ручная проверка", "amber")
    }
    if (correction != null) OperatorValue("Решение специалиста", correction.result)
    if (selected == 2) {
        Caption("Недостаточно света, чтобы определить повреждение.")
        return
    }
    if (correction == null) OperatorValue("Вероятное повреждение", "Царапина")
    ConfidenceBar(64, threshold = 75)
    OperatorValue("Деталь", "Передняя левая дверь · 87%")
    OperatorRule()
    Label("Качество фото")
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        for (text in listOf("Резкость", "Освещение", "Разрешение")) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StaffIcon(Res.drawable.ic_ok, 17.dp, ClientColors.Green)
                Caption(text, Modifier.weight(1f), ClientColors.Ink)
                Caption("Подходит", color = ClientColors.Green)
            }
        }
    }
}

@Composable
private fun ConfidenceBar(value: Int, threshold: Int? = null) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Caption("Уверенность модели", Modifier.weight(1f))
            Label("$value%")
        }
        val tone = when {
            threshold == null -> ClientColors.Blue
            value < threshold -> Color(0xFFFFC526)
            else -> ClientColors.Green
        }
        Box(Modifier.fillMaxWidth().height(13.dp), contentAlignment = Alignment.CenterStart) {
            Box(Modifier.fillMaxWidth().height(7.dp).background(ClientColors.Field, RoundedCornerShape(4.dp)))
            Box(Modifier.fillMaxWidth(value / 100f).height(7.dp).background(tone, RoundedCornerShape(4.dp)))
            if (threshold != null) Box(Modifier.fillMaxWidth(threshold / 100f), contentAlignment = Alignment.CenterEnd) {
                Box(Modifier.width(2.dp).height(13.dp).background(ClientColors.Muted))
            }
        }
        if (threshold != null) Caption("Порог уверенности · $threshold%")
    }
}
