package com.tinsurance.app.operator

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.tinsurance.app.data.OperatorClaimCommand
import ru.tinsurance.api.operator.CancelClaimRequest
import ru.tinsurance.api.operator.ClaimCard
import ru.tinsurance.api.operator.DirectionDto
import ru.tinsurance.api.operator.ReleaseClaimRequest
import ru.tinsurance.api.operator.ReviewResultRequest

internal enum class OperatorWorkDialog { DECISION, PHOTO_QUALITY, MATERIALS, REPLACE_PHOTO, COMPLETE, RELEASE, CANCEL }

@Composable
internal fun OperatorActionDialog(
    type: OperatorWorkDialog,
    card: ClaimCard,
    claim: OperatorClaim,
    access: OperatorWorkAccess,
    directions: List<DirectionDto>,
    photo: Int,
    action: OperatorLoad<Unit>?,
    onDismiss: () -> Unit,
    onCommands: (List<OperatorClaimCommand>) -> Unit,
    onComplete: (ReviewResultRequest) -> Unit,
) {
    val submitting = action == OperatorLoad.Loading
    val error = (action as? OperatorLoad.Failed)?.message
    val dismiss = { if (!submitting) onDismiss() }
    when (type) {
        OperatorWorkDialog.PHOTO_QUALITY -> {
            val item = card.files.getOrNull(photo)?.takeIf { access.canEdit && it.canReviewQuality } ?: return
            PhotoQualityDialog(item, submitting, error, dismiss) {
                onCommands(listOf(OperatorClaimCommand.ReviewPhoto(item.file.id, it)))
            }
        }
        OperatorWorkDialog.DECISION -> {
            val options = OperatorDecisionOptions(card, directions)
            OperatorCorrectionDialog(
                claim, photo, options.current, dismiss,
                onSave = { onCommands(options.overrides(it)) },
                live = options, submitting = submitting, error = error, allowed = access.canEdit,
                onConfirm = options.confirmations.takeIf { it.isNotEmpty() }?.let { commands ->
                    { onCommands(commands) }
                },
            )
        }
        OperatorWorkDialog.MATERIALS, OperatorWorkDialog.REPLACE_PHOTO -> {
            val replacePhoto = type == OperatorWorkDialog.REPLACE_PHOTO
            val file = if (replacePhoto) card.files.getOrNull(photo)?.file else null
            val choices = if (replacePhoto && file == null) emptyList() else card.materialChoices(file)
            LiveOperatorRequestDialog(
                claim = claim, claimId = card.id, replacementId = file?.id, choices = choices, onDismiss = dismiss,
                onSend = { onCommands(listOf(OperatorClaimCommand.RequestMaterials(it))) },
                submitting = submitting, error = error,
                allowed = access.inReview && (!replacePhoto || file?.canRequestReplacement == true),
            )
        }
        OperatorWorkDialog.COMPLETE -> {
            val saved = card.reviewResult()
            OperatorStatusDialog(
                key = card.id to type, claimNumber = claim.number, title = "Завершить обработку", field = "Результат проверки",
                submitLabel = "Завершить", allowed = access.inReview, submitting = submitting, error = error,
                withClientComment = true, initialText = saved?.summary.orEmpty(),
                initialComment = saved?.clientComment.orEmpty(), onDismiss = dismiss,
                onSubmit = { summary, comment -> onComplete(ReviewResultRequest(summary, comment)) },
            )
        }
        OperatorWorkDialog.RELEASE -> OperatorStatusDialog(
            key = card.id to type, claimNumber = claim.number, title = "Вернуть обращение в очередь", field = "Причина возврата",
            submitLabel = "Вернуть в очередь", allowed = access.canEdit, submitting = submitting, error = error,
            withClientComment = false, onDismiss = dismiss,
            onSubmit = { reason, _ -> onCommands(listOf(OperatorClaimCommand.Release(ReleaseClaimRequest(reason)))) },
        )
        OperatorWorkDialog.CANCEL -> OperatorStatusDialog(
            key = card.id to type, claimNumber = claim.number, title = "Закрыть без обработки", field = "Внутренняя причина",
            submitLabel = "Закрыть обращение", allowed = access.canCancel, submitting = submitting, error = error,
            withClientComment = true, onDismiss = dismiss,
            onSubmit = { reason, comment ->
                onCommands(listOf(OperatorClaimCommand.Cancel(CancelClaimRequest(reason, comment))))
            },
        )
    }
}

@Composable
private fun OperatorStatusDialog(
    key: Pair<Long, OperatorWorkDialog>,
    claimNumber: String,
    title: String,
    field: String,
    submitLabel: String,
    allowed: Boolean,
    submitting: Boolean,
    error: String?,
    withClientComment: Boolean,
    initialText: String = "",
    initialComment: String = "",
    onDismiss: () -> Unit,
    onSubmit: (String, String) -> Unit,
) {
    var text by rememberSaveable(key.first, key.second) { mutableStateOf(initialText) }
    var comment by rememberSaveable(key.first, key.second) { mutableStateOf(initialComment) }
    val valid = text.isNotBlank() && (!withClientComment ||
        (text.trim().length <= 4000 && comment.trim().length in 1..4000))

    OperatorForm(
        title = title,
        context = "Обращение № $claimNumber",
        submitLabel = if (submitting) "Сохраняем…" else submitLabel,
        onSubmit = { onSubmit(text.trim(), comment.trim()) },
        onDismiss = onDismiss,
        canSubmit = allowed && valid,
        submitting = submitting,
    ) {
        val editable = allowed && !submitting
        OperatorTextArea(
            field, text, { text = it }, editable,
            error = "Не более 4000 символов".takeIf { withClientComment && text.trim().length > 4000 },
        )
        if (withClientComment) {
            OperatorTextArea(
                "Комментарий для клиента", comment, { comment = it }, editable,
                error = "Не более 4000 символов".takeIf { comment.trim().length > 4000 },
            )
        }
        error?.let { OperatorNotice(it, warning = true) }
    }
}
