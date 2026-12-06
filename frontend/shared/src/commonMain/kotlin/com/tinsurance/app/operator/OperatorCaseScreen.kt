package com.tinsurance.app.operator

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.tinsurance.app.client.productName
import com.tinsurance.app.ui.*
import ru.tinsurance.api.operator.ClaimCard
import tinsurance.shared.generated.resources.*

@Composable
fun OperatorCaseScreen(
    claim: OperatorClaim,
    onMaterials: (Int) -> Unit,
    onHistory: () -> Unit,
    onCorrect: (() -> Unit)?,
    onRequest: (() -> Unit)?,
    onComplete: (() -> Unit)?,
    onTake: (() -> Unit)?,
    onDownload: (Int) -> Unit,
    card: ClaimCard? = null,
    onQueue: (() -> Unit)? = null,
    onStart: (() -> Unit)? = null,
    onRelease: (() -> Unit)? = null,
    onCancel: (() -> Unit)? = null,
    actionPending: Boolean = false,
    staffActions: (@Composable () -> Unit)? = null,
) {
    val canChange = !actionPending && (card != null || claim.editable)
    OperatorBody {
        val eventType = if (card == null) "ДТП" else card.eventTypeName ?: "Обращение"
        val title = if (claim.car == "—") eventType else "$eventType · ${claim.car.substringBefore(" 2019")}"
        OperatorHeading(title, "№ ${claim.number} · ${claim.status} · ${claim.priority} приоритет") {
            if (onQueue != null) TextButton(onClick = onQueue) { Text("К очереди") }
            if (onRequest != null) Box(Modifier.width(216.dp)) {
                InsuranceButton("Запросить материалы", onRequest, secondary = true, enabled = canChange)
            }
            if (onComplete != null) Box(Modifier.width(230.dp)) {
                InsuranceButton("Завершить обработку", onComplete, enabled = canChange)
            }
        }
        staffActions?.invoke()
        if (card?.isOverdue == true) OperatorNotice("Срок рассмотрения истёк", warning = true)
        if (card == null && !claim.editable && onTake != null) {
            when {
                claim.colleague -> OperatorNotice("Обращение ведёт ${claim.operator}. Доступен только просмотр.")
                claim.completed -> OperatorNotice("Обработка завершена. Материалы и история доступны для просмотра.")
                else -> Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.weight(1f)) { OperatorNotice("Чтобы изменить обращение, возьмите его в работу.") }
                    Spacer(Modifier.width(12.dp))
                    Box(Modifier.width(180.dp)) { InsuranceButton("Взять в работу", onTake) }
                }
            }
        }
        if (card != null) {
            if (onTake != null) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Box(Modifier.weight(1f)) { OperatorNotice("Чтобы изменить обращение, возьмите его в работу.") }
                    Box(Modifier.width(180.dp)) { InsuranceButton("Взять в работу", onTake, enabled = canChange) }
                }
            }
            if (onStart != null) {
                Box(Modifier.width(240.dp)) { InsuranceButton("Начать рассмотрение", onStart, enabled = canChange) }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
            InsuranceCard(Modifier.weight(1f), padding = 16.dp, spacing = 8.dp) {
                OperatorTitle("Событие")
                if (card == null) {
                    Label("16 октября 2026, 18:35")
                    Caption("Томск, проспект Ленина")
                    Text("2 автомобиля · без пострадавших", style = MaterialTheme.typography.bodyMedium)
                    Text("Другой автомобиль задел левую сторону. Повреждена передняя левая дверь.",
                        style = MaterialTheme.typography.bodyMedium)
                } else {
                    Label(card.eventAt.operatorDate())
                    card.eventLocation?.let { Caption(it) }
                    card.description?.let { Text(it, style = MaterialTheme.typography.bodyMedium) }
                    card.circumstances?.takeUnless { it == card.description }?.let { OperatorValue("Обстоятельства", it) }
                    card.participants.forEach { OperatorValue(it.operatorRoleTitle, it.fullName) }
                }
            }
            InsuranceCard(Modifier.weight(1f), padding = 16.dp, spacing = 8.dp) {
                OperatorTitle("Полис")
                val policy = card?.policy
                Label(when {
                    card == null -> "КАСКО ${claim.policy}"
                    policy != null -> "${productName(policy.product)} ${policy.policyNumber}"
                    else -> "Полис не указан"
                })
                if (card == null) Caption("Действует до 31.12.2026")
                else policy?.let { Caption("Действует до ${it.validTo.operatorDate()}") }
                OperatorValue("Автомобиль", claim.car.replace(" 2019", ", 2019 год"))
                OperatorValue("Страхователь", claim.client)
            }
            InsuranceCard(Modifier.weight(1f), padding = 16.dp, spacing = 8.dp) {
                OperatorTitle("Клиент")
                Label(claim.client)
                if (card == null) {
                    Caption("Тестовый клиент")
                    OperatorValue("Контакт для уведомлений", "anna@example.test")
                    OperatorValue("Предпочтительный канал", "Внутри приложения")
                } else {
                    OperatorValue("Телефон", card.contactPhone ?: card.client.phone ?: "—")
                    card.client.email?.let { OperatorValue("Email", it) }
                }
            }
        }
        val fileCount = card?.files?.size ?: 5
        val photoIndex = card?.files?.indexOfFirst { it.file.isPhoto } ?: 0
        val tabs = listOfNotNull("Обзор", "Материалы $fileCount", "Анализ фото".takeIf { photoIndex >= 0 }, "История")
        SegmentedTabs(tabs, 0) { tab ->
            when (tab) {
                1 -> onMaterials(0)
                tabs.lastIndex -> onHistory()
                2 -> onMaterials(photoIndex)
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
            InsuranceCard(Modifier.weight(760f), padding = 16.dp, spacing = 10.dp) {
                OperatorTitle("Проверка материалов")
                val materials = card?.files?.groupingBy { it.file.documentTypeName to it.file.statusLabel }?.eachCount()
                val rows = materials?.map { (key, count) -> "${key.first} · $count" to key.second }
                    ?: listOf("Фото общего вида · 1 файл", "Фото повреждения · 3 файла", "Извещение о ДТП · 1 файл")
                        .map { it to "Принят" }
                if (rows.isEmpty()) Caption("Материалы пока не загружены")
                rows.forEach { (title, status) ->
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        val accepted = status == "Принят"
                        InsuranceIcon(if (accepted) Res.drawable.operator_check_green else Res.drawable.operator_file, 22.dp)
                        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Label(title, color = if (accepted) InsuranceColors.Green else InsuranceColors.Ink)
                            Caption(if (card == null) "Принято" else status)
                        }
                    }
                }
                if (card == null) {
                    OperatorNotice("Модель не уверена. Требуется ручная проверка.", warning = true)
                } else if (card.requiresManualReview) {
                    OperatorNotice("Требуется ручная проверка.", warning = true)
                }
            }
            InsuranceCard(Modifier.weight(408f), padding = 16.dp, spacing = 8.dp) {
                OperatorTitle("Рабочий процесс")
                OperatorValue("Направление", claim.direction)
                OperatorValue("Приоритет", claim.priority)
                OperatorValue("Исполнитель", claim.operator ?: "Не назначен")
                if (canChange && onCorrect != null) TextLink("Изменить с причиной", onCorrect, Res.drawable.operator_edit)
                if (onRelease != null) TextButton(onClick = onRelease, enabled = canChange) { Text("Вернуть в очередь") }
                if (onCancel != null) TextButton(onClick = onCancel, enabled = canChange) { Text("Закрыть без обработки") }
            }
        }
        InsuranceCard(padding = 12.dp, spacing = 8.dp) {
            Label(if (card == null) "Материалы дела · 5 файлов" else "Материалы дела · $fileCount")
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
                if (card != null) {
                    card.files.take(5).forEachIndexed { index, item ->
                        InsuranceCard(Modifier.weight(1f), background = InsuranceColors.Field, border = null,
                            padding = 12.dp, onClick = { onMaterials(index) }) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                InsuranceIcon(if (item.file.isPhoto) Res.drawable.operator_file else Res.drawable.operator_pdf, 22.dp)
                                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Label(item.file.fileLabel)
                                    Caption(item.file.statusLabel)
                                    item.foundInOtherClaim?.let { Caption(it.matchTitle, color = InsuranceColors.Amber) }
                                }
                                if (!item.file.isPhoto && item.file.canRead) {
                                    OperatorIconButton(
                                        Res.drawable.operator_download_muted,
                                        "Скачать ${item.file.fileLabel}",
                                        { onDownload(index) },
                                        18.dp,
                                    )
                                }
                            }
                        }
                    }
                } else {
                    repeat(4) { index ->
                        OperatorPhoto(Modifier.weight(188f).height(76.dp)
                            .clickable(role = Role.Button, onClickLabel = "Открыть фото ${index + 1}") { onMaterials(index) },
                            image = if (index == 2) Res.drawable.operator_photo_dark else Res.drawable.operator_photo_preview)
                    }
                    InsuranceCard(Modifier.weight(344f), background = InsuranceColors.Field, border = null, padding = 12.dp,
                        onClick = { onDownload(4) }) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            InsuranceIcon(Res.drawable.operator_file, 22.dp)
                            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Label("Извещение.pdf")
                                Caption("PDF · 3 страницы")
                            }
                            OperatorIconButton(Res.drawable.operator_download_muted, "Скачать извещение", { onDownload(4) }, 18.dp)
                        }
                    }
                }
            }
        }
    }
}
