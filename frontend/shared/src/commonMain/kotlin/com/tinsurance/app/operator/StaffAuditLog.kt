package com.tinsurance.app.operator

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tinsurance.app.ui.Caption
import com.tinsurance.app.ui.InsuranceCard
import kotlinx.serialization.json.*
import ru.tinsurance.api.ActorType
import ru.tinsurance.api.ClaimStatus
import ru.tinsurance.api.Page
import ru.tinsurance.api.operator.ClaimAuditEvent

@Composable
internal fun StaffAuditLog(
    claimId: Long,
    load: suspend (Int, Long) -> OperatorLoad<Page<ClaimAuditEvent>>,
) {
    var offset by rememberSaveable(claimId) { mutableLongStateOf(0) }
    var attempt by remember { mutableIntStateOf(0) }
    val result by produceState<OperatorLoad<Page<ClaimAuditEvent>>>(OperatorLoad.Loading, claimId, offset, attempt) {
        value = OperatorLoad.Loading
        value = load(AuditPageSize, offset)
    }
    InsuranceCard(padding = 16.dp, spacing = 8.dp) {
        when (val state = result) {
            OperatorLoad.Loading -> Caption("Загружаем журнал…")
            is OperatorLoad.Failed -> {
                OperatorNotice(state.message, warning = true)
                TextButton(onClick = { attempt++ }) { Text("Повторить") }
            }
            is OperatorLoad.Ready -> StaffAuditPage(state.value) { offset = it }
        }
    }
}

@Composable
private fun StaffAuditPage(page: Page<ClaimAuditEvent>, onPage: (Long) -> Unit) {
    HistoryRow(listOf("Время", "Операция", "Было → Стало", "Автор", "Причина"), header = true)
    if (page.items.isEmpty()) Caption("Записей пока нет")
    page.items.forEach { event ->
        val objectName = if (event.entityType == "FILE") event.entityId?.let { " · файл №$it" }.orEmpty() else ""
        HistoryRow(listOf(
            event.at.operatorDate(),
            event.action.auditTitle() + objectName,
            "${event.oldValue.auditText()} → ${event.newValue.auditText()}",
            event.actorName ?: event.actorType.auditTitle(),
            event.comment ?: "—",
        ))
        OperatorRule()
    }
    if (page.total > page.limit) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Caption("Записей ${page.total}", Modifier.weight(1f))
            TextButton(onClick = { onPage((page.offset - page.limit).coerceAtLeast(0)) }, enabled = page.offset > 0) {
                Text("Назад")
            }
            TextButton(onClick = { onPage(page.offset + page.limit) }, enabled = page.offset + page.limit < page.total) {
                Text("Вперёд")
            }
        }
    }
}

private fun String.auditTitle(): String = when (this) {
    "CREATE" -> "Создано обращение"
    "STATUS_CHANGE" -> "Статус"
    "ASSIGN" -> "Назначение"
    "REASSIGN" -> "Переназначение"
    "RELEASE" -> "Возврат в очередь"
    "FILE_ADD" -> "Загружен файл"
    "FILE_REPLACE" -> "Заменён файл"
    "FILE_DELETE" -> "Удалён файл"
    "FILE_REJECTED" -> "Отклонён файл"
    "ANALYSIS_FAILED" -> "Ошибка анализа"
    "DECISION_OVERRIDE" -> "Исправлено решение"
    "DECISION_CONFIRM" -> "Подтверждено решение"
    "REVIEW_RESULT" -> "Сохранён итог"
    "REQUEST_MATERIALS" -> "Запрошены материалы"
    "PHOTO_QUALITY_REVIEW" -> "Оценка качества"
    "NOTIFICATION_SENT" -> "Отправлено уведомление"
    else -> this
}

private fun ActorType.auditTitle(): String = when (this) {
    ActorType.SYSTEM -> "Система"
    ActorType.CLIENT -> "Клиент"
    ActorType.OPERATOR -> "Оператор"
    ActorType.ADMIN -> "Администратор"
}

private fun JsonElement?.auditText(): String = when (this) {
    null, JsonNull -> "—"
    is JsonPrimitive -> ClaimStatus.entries.firstOrNull { it.name == content }?.operatorTitle ?: content
    is JsonArray, is JsonObject -> toString()
}

private const val AuditPageSize = 25
