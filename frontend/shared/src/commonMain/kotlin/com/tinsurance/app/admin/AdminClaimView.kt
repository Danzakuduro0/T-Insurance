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
import com.tinsurance.app.data.ApiException
import com.tinsurance.app.operator.OperatorCaseScreen
import com.tinsurance.app.operator.OperatorHistoryScreen
import com.tinsurance.app.operator.OperatorLoad
import com.tinsurance.app.operator.OperatorMaterialsScreen
import com.tinsurance.app.operator.OperatorScreen
import com.tinsurance.app.operator.canRead
import com.tinsurance.app.operator.fileLabel
import com.tinsurance.app.operator.operatorHistory
import com.tinsurance.app.operator.toOperatorClaim
import com.tinsurance.app.rememberFileDownload
import com.tinsurance.app.rememberPdfPreview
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
    var attempt by remember { mutableIntStateOf(0) }
    val result by produceState<OperatorLoad<ClaimCard>>(OperatorLoad.Loading, claimId, attempt) {
        value = OperatorLoad.Loading
        value = model.claim(claimId)
    }
    when (val card = result) {
        is OperatorLoad.Ready -> AdminClaimContent(card.value, directions, model, onQueue)
        else -> AdminBody {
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
) {
    val claim = card.toOperatorClaim(directions)
    var screen by remember { mutableStateOf(OperatorScreen.Case) }
    var fileIndex by remember { mutableIntStateOf(0) }
    var downloading by remember { mutableStateOf(false) }
    var fileError by remember { mutableStateOf<String?>(null) }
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

    when (screen) {
        OperatorScreen.Materials -> OperatorMaterialsScreen(
            claim, fileIndex, correction = null, onSelect = { fileIndex = it }, onCorrect = null, onRequest = null,
            onDownload = ::download, card = card, loadPhoto = { model.attachment(card.id, it) },
            onBack = { screen = OperatorScreen.Case },
            onOpenPdf = previewPdf?.let { open -> { fileId -> open { model.attachment(card.id, fileId) } } },
        )
        OperatorScreen.History -> OperatorHistoryScreen(
            claim, remember(card, directions) { card.operatorHistory(directions) },
            eventType = card.eventTypeName ?: "Обращение", onBack = { screen = OperatorScreen.Case },
            showClientEvents = true,
        )
        else -> OperatorCaseScreen(
            claim, onMaterials = {
                fileIndex = it
                screen = OperatorScreen.Materials
            }, onHistory = { screen = OperatorScreen.History },
            onCorrect = null, onRequest = null, onComplete = null, onTake = null,
            onDownload = ::download, card = card, onQueue = onQueue,
        )
    }

    fileError?.let { message ->
        AlertDialog(
            onDismissRequest = { fileError = null },
            text = { Text(message) },
            confirmButton = { TextButton(onClick = { fileError = null }) { Text("Закрыть") } },
        )
    }
}
