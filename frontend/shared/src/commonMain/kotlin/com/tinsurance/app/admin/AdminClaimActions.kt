package com.tinsurance.app.admin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.tinsurance.app.data.OperatorClaimCommand
import com.tinsurance.app.operator.OperatorLoad
import com.tinsurance.app.operator.OperatorNotice
import com.tinsurance.app.operator.OperatorSelect
import com.tinsurance.app.operator.priorityTitle
import com.tinsurance.app.ui.Caption
import com.tinsurance.app.ui.InsuranceField
import ru.tinsurance.api.ClaimStatus
import ru.tinsurance.api.DecisionKind
import ru.tinsurance.api.operator.CancelClaimRequest
import ru.tinsurance.api.operator.ClaimCard
import ru.tinsurance.api.operator.OperatorDto
import ru.tinsurance.api.operator.OverrideDecisionRequest
import ru.tinsurance.api.operator.ReleaseClaimRequest
import ru.tinsurance.api.operator.ReopenClaimRequest

internal enum class AdminClaimAction(val title: String, val submitLabel: String = title) {
    PRIORITY("Изменить приоритет", "Сохранить приоритет"),
    CANCEL("Закрыть без обработки", "Закрыть обращение"),
    REOPEN("Открыть повторно"),
    RETURN_TO_QUEUE("Вернуть в очередь"),
}

internal val ClaimStatus.adminCanEdit: Boolean
    get() = this == ClaimStatus.QUEUED || this == ClaimStatus.ASSIGNED || this == ClaimStatus.IN_REVIEW

internal fun ClaimStatus.adminActions(): List<AdminClaimAction> = when {
    adminCanEdit -> listOf(AdminClaimAction.PRIORITY, AdminClaimAction.CANCEL)
    this == ClaimStatus.IN_ANALYSIS -> listOf(AdminClaimAction.CANCEL)
    this == ClaimStatus.NEEDS_INFO -> listOf(AdminClaimAction.RETURN_TO_QUEUE, AdminClaimAction.CANCEL)
    this == ClaimStatus.COMPLETED -> listOf(AdminClaimAction.REOPEN)
    this == ClaimStatus.CANCELLED -> listOf(AdminClaimAction.RETURN_TO_QUEUE)
    else -> emptyList()
}

@Composable
internal fun AdminClaimActionButtons(
    status: ClaimStatus,
    submitting: Boolean,
    onSelect: (AdminClaimAction) -> Unit,
) {
    val actions = status.adminActions()
    if (actions.isEmpty()) return
    FlowRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        actions.forEach { action ->
            TextButton(onClick = { onSelect(action) }, enabled = !submitting) { Text(action.title) }
        }
    }
}

@Composable
internal fun AdminClaimActionDialog(
    action: AdminClaimAction,
    card: ClaimCard,
    operators: OperatorLoad<List<OperatorDto>>,
    submitting: Boolean,
    error: String?,
    onRetryOperators: () -> Unit,
    onDismiss: () -> Unit,
    onSave: (OperatorClaimCommand) -> Unit,
) {
    var reason by rememberSaveable(card.id, action.name) { mutableStateOf("") }
    var comment by rememberSaveable(card.id, action.name) { mutableStateOf("") }
    var priority by rememberSaveable(card.id, action.name) { mutableStateOf(card.priority) }
    var operatorId by rememberSaveable(card.id, action.name) { mutableStateOf(card.assignedOperator?.id) }
    val candidates = (operators as? OperatorLoad.Ready)?.value.orEmpty()
    val trimmedReason = reason.trim()
    val trimmedComment = comment.trim()
    val command = if (trimmedReason.length !in 1..4000 || action !in card.status.adminActions()) null else when (action) {
        AdminClaimAction.PRIORITY -> priority?.takeIf { it != card.priority }?.let {
            OperatorClaimCommand.Override(OverrideDecisionRequest(DecisionKind.PRIORITY, trimmedReason, priority = it))
        }
        AdminClaimAction.CANCEL -> trimmedComment.takeIf { it.length in 1..4000 }?.let {
            OperatorClaimCommand.Cancel(CancelClaimRequest(trimmedReason, it))
        }
        AdminClaimAction.REOPEN -> candidates.firstOrNull { it.id == operatorId }?.let {
            OperatorClaimCommand.Reopen(ReopenClaimRequest(trimmedReason, it.id))
        }
        AdminClaimAction.RETURN_TO_QUEUE -> OperatorClaimCommand.ReturnToQueue(ReleaseClaimRequest(trimmedReason))
    }
    AlertDialog(
        onDismissRequest = { if (!submitting) onDismiss() },
        title = { Text(action.title) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                if (action == AdminClaimAction.PRIORITY) {
                    val options = (1..3).associateBy(::priorityTitle)
                    OperatorSelect(
                        priority?.let(::priorityTitle).orEmpty(), "Приоритет", options.keys.toList(),
                        { priority = options[it] }, allowAll = false, enabled = !submitting,
                    )
                }
                if (action == AdminClaimAction.REOPEN) {
                    if (candidates.isNotEmpty()) {
                        val options = candidates.associateBy { "${it.fullName} · №${it.id}" }
                        OperatorSelect(
                            options.entries.firstOrNull { it.value.id == operatorId }?.key.orEmpty(),
                            "Назначенный оператор", options.keys.toList(), { operatorId = options[it]?.id },
                            allowAll = false, enabled = !submitting,
                        )
                    } else if (operators is OperatorLoad.Ready) {
                        Caption("Нет активных операторов")
                    } else {
                        AdminLoadMessage(operators, "Загружаем операторов…", onRetryOperators)
                    }
                }
                InsuranceField(
                    if (action == AdminClaimAction.CANCEL) "Внутренняя причина" else "Причина",
                    reason, { reason = it }, multiline = true, readOnly = submitting,
                    error = "Не более 4000 символов".takeIf { trimmedReason.length > 4000 },
                )
                if (action == AdminClaimAction.CANCEL) {
                    InsuranceField(
                        "Комментарий для клиента", comment, { comment = it }, multiline = true, readOnly = submitting,
                        error = "Не более 4000 символов".takeIf { trimmedComment.length > 4000 },
                    )
                }
                error?.let { OperatorNotice(it, warning = true) }
            }
        },
        confirmButton = {
            TextButton(onClick = { command?.let(onSave) }, enabled = command != null && !submitting) {
                Text(if (submitting) "Сохраняем…" else action.submitLabel)
            }
        },
        dismissButton = { TextButton(onClick = onDismiss, enabled = !submitting) { Text("Отмена") } },
    )
}
