package com.tinsurance.app.operator

import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import com.tinsurance.app.ui.SegmentedTabs
import ru.tinsurance.api.operator.OperatorFileDto
import ru.tinsurance.api.operator.PhotoQualityReviewRequest
import tinsurance.shared.generated.resources.*

@Composable
internal fun PhotoQualityDialog(
    file: OperatorFileDto,
    submitting: Boolean,
    error: String?,
    onDismiss: () -> Unit,
    allowed: Boolean = true,
    onSave: (PhotoQualityReviewRequest) -> Unit,
) {
    var acceptable by rememberSaveable(file.file.id) {
        mutableStateOf(file.qualityReview?.acceptable ?: file.analysis?.qualityOk ?: true)
    }
    var reason by rememberSaveable(file.file.id) { mutableStateOf("") }
    val valid = allowed && !submitting && reason.trim().length in 1..4000 && file.qualityReview?.acceptable != acceptable
    OperatorForm(
        title = "Оценить качество фото",
        context = file.file.fileLabel,
        submitLabel = if (submitting) "Сохраняем…" else "Сохранить оценку",
        onSubmit = { onSave(PhotoQualityReviewRequest(acceptable, reason.trim())) },
        onDismiss = onDismiss,
        canSubmit = valid,
        submitting = submitting,
    ) {
        file.analysis?.let { FormHint("Автоматическая проверка · ${it.qualityOk.qualityLabel()}", icon = Res.drawable.ic_image) }
        SegmentedTabs(listOf("Подходит", "Непригодно"), if (acceptable) 0 else 1) {
            if (allowed && !submitting) acceptable = it == 0
        }
        OperatorTextArea(
            "Причина оценки", reason, { reason = it }, allowed && !submitting,
            error = "Не более 4000 символов".takeIf { reason.trim().length > 4000 },
        )
        error?.let { OperatorNotice(it, warning = true) }
    }
}

internal fun Boolean.qualityLabel(): String = if (this) "Подходит" else "Непригодно"
