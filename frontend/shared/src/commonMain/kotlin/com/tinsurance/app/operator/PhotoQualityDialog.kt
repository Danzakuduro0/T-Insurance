package com.tinsurance.app.operator

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.unit.dp
import com.tinsurance.app.ui.Caption
import com.tinsurance.app.ui.InsuranceField
import com.tinsurance.app.ui.SegmentedTabs
import ru.tinsurance.api.operator.OperatorFileDto
import ru.tinsurance.api.operator.PhotoQualityReviewRequest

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
    AlertDialog(
        onDismissRequest = { if (!submitting) onDismiss() },
        title = { Text("Оценить качество фото") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Caption(file.file.fileLabel)
                file.analysis?.let { Caption("Автоматическая проверка · ${it.qualityOk.qualityLabel()}") }
                SegmentedTabs(listOf("Подходит", "Непригодно"), if (acceptable) 0 else 1) {
                    if (!submitting) acceptable = it == 0
                }
                InsuranceField("Причина оценки", reason, { reason = it }, multiline = true, readOnly = submitting)
                error?.let { OperatorNotice(it, warning = true) }
            }
        },
        confirmButton = {
            TextButton(onClick = { onSave(PhotoQualityReviewRequest(acceptable, reason.trim())) }, enabled = valid) {
                Text(if (submitting) "Сохраняем…" else "Сохранить оценку")
            }
        },
        dismissButton = { TextButton(onClick = onDismiss, enabled = !submitting) { Text("Отмена") } },
    )
}

internal fun Boolean.qualityLabel(): String = if (this) "Подходит" else "Непригодно"
