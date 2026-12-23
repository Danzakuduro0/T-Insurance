package com.tinsurance.app.operator

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.tinsurance.app.client.filesCount
import com.tinsurance.app.client.formatDate
import com.tinsurance.app.client.productName
import com.tinsurance.app.staff.*
import com.tinsurance.app.ui.Caption
import com.tinsurance.app.ui.ClientColors
import com.tinsurance.app.ui.Label
import org.jetbrains.compose.resources.DrawableResource
import ru.tinsurance.api.FileStatus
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
    correctionFor: (Int) -> PhotoCorrection? = { null },
    staffActions: (@Composable () -> Unit)? = null,
) {
    val canChange = !actionPending && (card != null || claim.editable)
    StaffBody {
        OperatorCaseHeader(
            claim, card, CaseTab.Overview, onQueue = onQueue, onMaterials = onMaterials, onHistory = onHistory,
            onRequest = onRequest, onComplete = onComplete, actionPending = actionPending,
        )
        staffActions?.invoke()
        if (card?.isOverdue == true) OperatorNotice("Срок рассмотрения истёк", warning = true)
        if (onTake != null && (card != null || !claim.editable)) {
            when {
                card == null && claim.completed -> OperatorNotice("Обработка завершена. Доступен только просмотр.")
                card == null && claim.colleague -> OperatorNotice("Обращение ведёт ${claim.operator}. Доступен только просмотр.")
                else -> Row(
                    verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Box(Modifier.weight(1f)) { OperatorNotice("Чтобы изменить обращение, возьмите его в работу.") }
                    StaffButton("Взять в работу", onTake, primary = true, enabled = !actionPending)
                }
            }
        }
        if (onStart != null) StaffButton("Начать рассмотрение", onStart, primary = true, enabled = canChange)
        CaseFacts(claim, card)
        Row(
            Modifier.fillMaxWidth().height(IntrinsicSize.Min),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            StaffCard(Modifier.weight(1.42f).fillMaxHeight(), padding = 16.dp, spacing = 8.dp) {
                MaterialCheck(card, if (card == null) correctionFor(0) else null, onMaterials)
            }
            StaffCard(Modifier.weight(1f).fillMaxHeight(), padding = 16.dp, spacing = 8.dp) {
                OperatorTitle("Рабочий процесс")
                Column {
                    WorkflowLine("Направление") { Label(claim.direction) }
                    WorkflowLine("Приоритет") { StaffPriority(claim.priority) }
                    WorkflowLine("Исполнитель") {
                        claim.operator?.let { StaffAvatar(it) }
                        Text(claim.operator ?: "Не назначен", style = MaterialTheme.typography.bodyMedium)
                    }
                }
                OperatorRule()
                Row(
                    Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    CaseLink("Посмотреть историю", onHistory, leading = Res.drawable.ic_history, trailing = Res.drawable.ic_chev)
                    if (canChange && onCorrect != null) CaseLink("Изменить с причиной", onCorrect, leading = Res.drawable.ic_pen)
                }
                if (onRelease != null) StaffButton("Вернуть в очередь", onRelease, enabled = canChange)
                if (onCancel != null) StaffButton("Закрыть без обработки", onCancel, enabled = canChange)
            }
        }
        StaffCard(padding = 16.dp, spacing = 10.dp) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                OperatorTitle("Материалы дела")
                CaseLink("Все материалы", { onMaterials(NoFileSelected) }, trailing = Res.drawable.ic_arrow)
            }
            val description = if (card == null) {
                "Другой автомобиль задел левую сторону. Повреждена передняя левая дверь."
            } else card.description
            if (!description.isNullOrBlank()) Text(description, style = MaterialTheme.typography.bodyMedium)
            card?.circumstances?.takeUnless { it == description }?.let { OperatorValue("Обстоятельства", it) }
            CaseFilesStrip(card, onMaterials, onDownload)
        }
    }
}

@Composable
private fun CaseFacts(claim: OperatorClaim, card: ClaimCard?) {
    Row(
        Modifier.fillMaxWidth().height(IntrinsicSize.Min), horizontalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        FactCard("Событие", Res.drawable.ic_calendar, "blue") {
            if (card == null) {
                Label("16 октября 2026, 18:35")
                Caption("Томск, проспект Ленина", color = ClientColors.Ink)
                Caption("2 автомобиля, без пострадавших")
            } else {
                Label(card.eventAt.operatorDate())
                card.eventLocation?.let { Caption(it, color = ClientColors.Ink) }
                Caption("Регистрация · ${card.createdAt.operatorDate()}")
                card.participants.forEach { OperatorValue(it.operatorRoleTitle, it.fullName) }
            }
        }
        FactCard("Полис", Res.drawable.ic_shield, "amber") {
            val policy = card?.policy
            Label(when {
                card == null -> "КАСКО ${claim.policy}"
                policy != null -> "${productName(policy.product)} ${policy.policyNumber}"
                else -> "Полис не указан"
            })
            if (claim.car != "—") Caption(
                if (card == null) claim.car.replace(" 2019", ", 2019 год") else claim.car,
                color = ClientColors.Ink,
            )
            if (card == null) Caption("Действует до 31 декабря 2026")
            else if (policy != null) Caption("Действует до ${formatDate(policy.validTo, withYear = true)}")
        }
        FactCard("Клиент", Res.drawable.ic_profile, "violet") {
            Label(claim.client)
            if (card == null) {
                if (claim.client == "Анна Смирнова") Caption("anna@example.test", color = ClientColors.Ink)
                Caption("Уведомления в приложении")
            } else {
                Caption(card.contactPhone ?: card.client.phone ?: "Телефон не указан", color = ClientColors.Ink)
                card.client.email?.let { Caption(it) }
            }
        }
    }
}

@Composable
private fun RowScope.FactCard(title: String, icon: DrawableResource, tone: String, content: @Composable ColumnScope.() -> Unit) {
    StaffCard(Modifier.weight(1f).fillMaxHeight(), padding = 16.dp, spacing = 6.dp) {
        Row(
            Modifier.padding(bottom = 6.dp), verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            StaffIconBox(icon, tone)
            OperatorTitle(title)
        }
        content()
    }
}

@Composable
private fun WorkflowLine(label: String, content: @Composable RowScope.() -> Unit) {
    Row(
        Modifier.fillMaxWidth().heightIn(min = 37.dp), verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Caption(label, Modifier.width(116.dp))
        Row(
            Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.End),
            verticalAlignment = Alignment.CenterVertically, content = content,
        )
    }
}

private data class FileGroup(val title: String, val status: String? = null)

@Composable
private fun MaterialCheck(card: ClaimCard?, correction: PhotoCorrection?, onMaterials: (Int) -> Unit) {
    val groups = card?.files?.groupingBy { item ->
        val file = item.file
        FileGroup(file.documentTypeName, if (file.status == FileStatus.ACCEPTED) null else file.statusLabel)
    }?.eachCount()
        ?: mapOf(
            FileGroup("Фото общего вида") to 1,
            FileGroup("Фото повреждения") to 3,
            FileGroup("Извещение о ДТП") to 1,
        )
    val allAccepted = groups.isNotEmpty() && groups.keys.all { it.status == null }
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        OperatorTitle("Проверка материалов")
        StaffPill(filesCount(card.materialCount), if (allAccepted) "green" else "neutral")
    }
    Column {
        if (groups.isEmpty()) Caption("Материалы пока не загружены")
        groups.forEach { (group, count) ->
            Row(
                Modifier.fillMaxWidth().heightIn(min = 35.dp), verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                val accepted = group.status == null
                StaffIcon(if (accepted) Res.drawable.ic_ok else Res.drawable.ic_file, 18.dp, if (accepted) ClientColors.Green else ClientColors.Muted)
                Text(group.title, Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
                group.status?.let { Caption(it) }
                Caption(filesCount(count))
            }
        }
    }
    if (card == null || card.requiresManualReview) {
        val message = when {
            correction != null -> "Исправление сохранено · ${correction.result}"
            card == null -> "Уверенность модели ниже порога 75%"
            else -> "Требуется ручная проверка"
        }
        val foreground = if (correction != null) ClientColors.Green else ClientColors.Amber
        val background = if (correction != null) ClientColors.GreenSoft else ClientColors.AmberSoft
        Row(
            Modifier.fillMaxWidth().background(background, RoundedCornerShape(12.dp))
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            StaffIcon(if (correction != null) Res.drawable.ic_ok else Res.drawable.ic_alert, 18.dp, foreground)
            Caption(message, Modifier.weight(1f), foreground)
            if (card.firstPhoto >= 0) CaseLink("Проверить фото", { onMaterials(card.firstPhoto) }, trailing = Res.drawable.ic_arrow)
        }
    }
}

@Composable
private fun CaseFilesStrip(card: ClaimCard?, onMaterials: (Int) -> Unit, onDownload: (Int) -> Unit) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        repeat(minOf(card.materialCount, 5)) { index ->
            val item = card?.files?.get(index)
            val file = item?.file
            val photo = file?.isPhoto ?: (index < DemoPhotoCount)
            val name = file?.fileLabel ?: if (photo) "Фото ${index + 1}" else "Извещение.pdf"
            val tile = Modifier.weight(if (card == null && !photo) 1.65f else 1f)
                .heightIn(min = 72.dp).clip(RoundedCornerShape(11.dp)).background(ClientColors.Field)
                .clickable(role = Role.Button, onClickLabel = "Открыть $name") { onMaterials(index) }
            if (file == null && photo) {
                DemoThumbnail(index, tile.height(72.dp))
            } else {
                Row(
                    tile.padding(10.dp), verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    StaffIconBox(if (photo) Res.drawable.ic_image else Res.drawable.ic_file, if (photo) "blue" else "red", 36.dp)
                    Column(Modifier.weight(1f)) {
                        Text(name, maxLines = 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.labelLarge)
                        Caption(file?.statusLabel ?: "PDF · 3 страницы")
                        item?.foundInOtherClaim?.let { Caption(it.matchTitle, color = ClientColors.Amber) }
                    }
                    if (!photo && file?.canRead != false) {
                        FileAction(Res.drawable.ic_download, "Скачать $name") { onDownload(index) }
                    }
                }
            }
        }
    }
}
