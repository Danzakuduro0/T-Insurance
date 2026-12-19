package com.tinsurance.app.admin

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tinsurance.app.data.ApiException
import com.tinsurance.app.data.OperatorClaimCommand
import com.tinsurance.app.operator.OperatorCaseScreen
import com.tinsurance.app.operator.OperatorHistoryScreen
import com.tinsurance.app.operator.OperatorLoad
import com.tinsurance.app.operator.OperatorMaterialsScreen
import com.tinsurance.app.operator.OperatorScreen
import com.tinsurance.app.operator.PhotoQualityDialog
import com.tinsurance.app.operator.StaffAuditLog
import com.tinsurance.app.operator.canRead
import com.tinsurance.app.operator.fileLabel
import com.tinsurance.app.operator.operatorHistory
import com.tinsurance.app.operator.toOperatorClaim
import com.tinsurance.app.rememberFileDownload
import com.tinsurance.app.rememberPdfPreview
import com.tinsurance.app.staff.StaffBody
import com.tinsurance.app.ui.PageTitle
import kotlinx.coroutines.launch
import ru.tinsurance.api.operator.ClaimCard
import ru.tinsurance.api.operator.DirectionDto

@Composable
internal fun AdminClaimView(
    claimId: Long,
    directions: List<DirectionDto>,
    model: AdminViewModel,
    onQueue: () -> Unit,
) {
    var attempt by remember(claimId) { mutableIntStateOf(0) }
    var updatedCard by remember(claimId) { mutableStateOf<ClaimCard?>(null) }
    val result by produceState<OperatorLoad<ClaimCard>>(OperatorLoad.Loading, claimId, attempt) {
        value = OperatorLoad.Loading
        value = model.claim(claimId)
    }
    when (val card = result) {
        is OperatorLoad.Ready -> AdminClaimContent(
            updatedCard ?: card.value, directions, model, onQueue, onUpdated = { updatedCard = it },
        )
        else -> StaffBody {
            PageTitle("Карточка обращения")
            TextButton(onClick = onQueue) { Text("К очереди") }
            AdminLoadMessage(card, "Загружаем карточку…") { attempt++ }
        }
    }
}

@Composable
private fun AdminClaimContent(
    card: ClaimCard,
    directions: List<DirectionDto>,
    model: AdminViewModel,
    onQueue: () -> Unit,
    onUpdated: (ClaimCard) -> Unit,
) {
    val claim = card.toOperatorClaim(directions)
    var screen by remember { mutableStateOf(OperatorScreen.Case) }
    var fileIndex by remember { mutableIntStateOf(0) }
    var downloading by remember { mutableStateOf(false) }
    var fileError by remember { mutableStateOf<String?>(null) }
    var action by remember { mutableStateOf<AdminClaimAction?>(null) }
    var qualityFileId by remember { mutableStateOf<Long?>(null) }
    var submitting by remember { mutableStateOf(false) }
    var actionError by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()
    val save = rememberFileDownload { fileError = it }
    val previewPdf = rememberPdfPreview { fileError = it }

    fun download(index: Int) {
        val file = card.files.getOrNull(index)?.file ?: return
        if (downloading || !file.canRead) return
        downloading = true
        scope.launch {
            try {
                save(file.fileLabel, file.mimeType, model.attachment(card.id, file.id))
            } catch (error: ApiException) {
                fileError = error.message ?: "Не удалось скачать файл"
            } finally {
                downloading = false
            }
        }
    }

    fun execute(command: OperatorClaimCommand) {
        if (submitting) return
        submitting = true
        actionError = null
        scope.launch {
            try {
                onUpdated(model.execute(card.id, command))
                action = null
                qualityFileId = null
            } catch (error: ApiException) {
                if (error.status == 409 || error.status == 403) {
                    (model.claim(card.id) as? OperatorLoad.Ready)?.let { onUpdated(it.value) }
                }
                actionError = error.message ?: "Не удалось обновить обращение"
            } finally {
                submitting = false
            }
        }
    }

    when (screen) {
        OperatorScreen.Materials -> OperatorMaterialsScreen(
            claim, fileIndex, correction = null, onSelect = { fileIndex = it }, onCorrect = null, onRequest = null,
            onDownload = ::download, card = card, loadPhoto = { model.attachment(card.id, it) },
            onBack = { screen = OperatorScreen.Case },
            onQueue = onQueue, onHistory = { screen = OperatorScreen.History },
            actionPending = submitting,
            onQualityReview = {
                actionError = null
                qualityFileId = card.files.getOrNull(fileIndex)?.file?.id
            }.takeIf { card.status.adminCanEdit },
            onOpenPdf = previewPdf?.let { open -> { fileId -> open { model.attachment(card.id, fileId) } } },
        )
        OperatorScreen.History -> OperatorHistoryScreen(
            claim, remember(card, directions) { card.operatorHistory(directions) },
            eventType = card.eventTypeName ?: "Обращение", onBack = { screen = OperatorScreen.Case },
            card = card, onQueue = onQueue, onMaterials = { fileIndex = it; screen = OperatorScreen.Materials },
            showClientEvents = true,
            audit = { StaffAuditLog(card.id) { limit, offset -> model.audit(card.id, limit, offset) } },
        )
        else -> OperatorCaseScreen(
            claim, onMaterials = {
                fileIndex = it
                screen = OperatorScreen.Materials
            }, onHistory = { screen = OperatorScreen.History },
            onCorrect = null, onRequest = null, onComplete = null, onTake = null,
            onDownload = ::download, card = card, onQueue = onQueue,
            staffActions = {
                AdminClaimActionButtons(card.status, submitting) {
                    actionError = null
                    action = it
                    if (it == AdminClaimAction.REOPEN) model.refreshOperators()
                }
            },
        )
    }

    action?.let {
        val state by model.state.collectAsStateWithLifecycle()
        AdminClaimActionDialog(
            it, card, state.operators, submitting, actionError, model::refreshOperators,
            onDismiss = { action = null }, onSave = ::execute,
        )
    }
    card.files.firstOrNull { it.file.id == qualityFileId }?.let { item ->
        PhotoQualityDialog(
            item, submitting, actionError, onDismiss = { qualityFileId = null },
            allowed = card.status.adminCanEdit && item.canReviewQuality,
        ) { execute(OperatorClaimCommand.ReviewPhoto(item.file.id, it)) }
    }

    fileError?.let { message ->
        AlertDialog(
            onDismissRequest = { fileError = null },
            text = { Text(message) },
            confirmButton = { TextButton(onClick = { fileError = null }) { Text("Закрыть") } },
        )
    }
}
