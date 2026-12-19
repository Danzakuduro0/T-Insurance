package com.tinsurance.app.operator

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tinsurance.app.PlatformBackHandler
import com.tinsurance.app.data.ApiException
import com.tinsurance.app.data.OperatorClaimCommand
import com.tinsurance.app.data.OperatorQueueFilters
import com.tinsurance.app.data.OperatorWorkApi
import com.tinsurance.app.data.QueueAssignment
import com.tinsurance.app.rememberFileDownload
import com.tinsurance.app.rememberPdfPreview
import com.tinsurance.app.staff.*
import com.tinsurance.app.ui.*
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.ExperimentalResourceApi
import ru.tinsurance.api.OperatorAvailability
import ru.tinsurance.api.UserDto
import ru.tinsurance.api.operator.ClaimCard
import tinsurance.shared.generated.resources.*

@OptIn(ExperimentalResourceApi::class)
@Composable
fun OperatorApp(
    initialScreen: OperatorScreen = OperatorScreen.Queue,
    onClient: () -> Unit = {},
    onDemo: (() -> Unit)? = null,
    state: OperatorState = remember { OperatorState(historyPreview = initialScreen == OperatorScreen.History) },
    onSwitchDemoRole: (() -> Unit)? = null,
) {
    var screenName by rememberSaveable { mutableStateOf(when (initialScreen) {
        OperatorScreen.Correction -> OperatorScreen.Materials.name
        OperatorScreen.Request -> OperatorScreen.Case.name
        else -> initialScreen.name
    }) }
    var overlay by rememberSaveable { mutableStateOf(when (initialScreen) {
        OperatorScreen.Correction -> "correction"
        OperatorScreen.Request -> "request"
        else -> null
    }) }
    var number by rememberSaveable { mutableStateOf("ТС-10428") }
    var photo by rememberSaveable { mutableStateOf(0) }
    var mine by rememberSaveable { mutableStateOf(false) }
    var search by rememberSaveable { mutableStateOf("") }
    var info by remember { mutableStateOf<String?>(null) }
    var availability by remember { mutableStateOf(OperatorAvailability.ONLINE) }
    var seenEvents by remember { mutableIntStateOf(0) }
    val notifications = state.events.values.flatten().filter { it.notification }
    var completing by remember { mutableStateOf(false) }
    var completionComment by rememberSaveable(number) { mutableStateOf("") }
    val screen = OperatorScreen.valueOf(screenName)
    val claim = state.claim(number)
    val scope = rememberCoroutineScope()
    val inspection = LocalInspectionMode.current
    val download: (String, String, ByteArray) -> Unit = if (inspection) ({ _, _, _ -> }) else rememberFileDownload { info = it }

    fun open(next: OperatorScreen) {
        overlay = null
        screenName = next.name
    }
    fun materials(index: Int) {
        photo = index
        open(OperatorScreen.Materials)
    }
    fun back() {
        when {
            overlay != null -> overlay = null
            screen == OperatorScreen.Materials || screen == OperatorScreen.History -> open(OperatorScreen.Case)
            else -> open(OperatorScreen.Queue)
        }
    }
    fun take(claimNumber: String) {
        if (state.take(claimNumber)) {
            number = claimNumber
            photo = 0
            open(OperatorScreen.Case)
        }
    }
    fun saveFile(index: Int) {
        scope.launch {
            try {
                val name = "${claim.number}_Фото_${index + 1}"
                when (index) {
                    4 -> download("Извещение_ДТП.pdf", "application/pdf", Res.readBytes("files/accident_notice.pdf"))
                    2 -> download("$name.png", "image/png", Res.readBytes("drawable/operator_photo_dark.png"))
                    in 0..3 -> download("$name.jpg", "image/jpeg", Res.readBytes("drawable/operator_photo_door.png"))
                    else -> return@launch
                }
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) { info = "Не удалось скачать файл. Попробуйте ещё раз." }
        }
    }

    if (!inspection) PlatformBackHandler(overlay != null || screen != OperatorScreen.Queue, ::back)
    StaffTheme {
        OperatorLayout(
            account = StaffAccount(OperatorName, StaffRole.Operator, { info = "profile" },
                availability = availability, onSwitchDemoRole = onSwitchDemoRole),
            queueCount = state.claims.size.toLong(),
            mineCount = state.claims.count { it.editable }.toLong(),
            mine = mine,
            search = search,
            onSearch = {
                search = it
                if (it.isNotBlank()) open(OperatorScreen.Queue)
            },
            onQueue = { mine = false; open(OperatorScreen.Queue) },
            onMine = { mine = true; open(OperatorScreen.Queue) },
            onNotifications = { seenEvents = notifications.size; info = "notifications" },
            unread = notifications.size - seenEvents,
            onHelp = { info = "help" },
        ) {
            ScreenTransition(screen, Modifier.fillMaxSize()) { displayedScreen ->
                when (displayedScreen) {
                    OperatorScreen.Queue -> OperatorQueueScreen(
                        state.claims, search, mine,
                        onOpen = { number = it; photo = 0; open(OperatorScreen.Case) }, onTake = ::take,
                        onClearSearch = { search = "" }, onMineChange = { mine = it },
                    )
                    OperatorScreen.Case -> OperatorCaseScreen(
                        claim, onMaterials = ::materials,
                        onHistory = { open(OperatorScreen.History) },
                        onQueue = { open(OperatorScreen.Queue) },
                        onCorrect = { materials(0); overlay = "correction" },
                        onRequest = { overlay = "request" }, onComplete = { completing = true },
                        onTake = { take(number) }, onDownload = ::saveFile,
                        correctionFor = { state.correction(number, it) },
                    )
                    OperatorScreen.Materials -> OperatorMaterialsScreen(
                        claim, photo, state.correction(number, photo),
                        onSelect = { photo = it }, onCorrect = { overlay = "correction" },
                        onRequest = { overlay = "request" }, onDownload = ::saveFile,
                        onBack = { open(OperatorScreen.Case) }, onQueue = { open(OperatorScreen.Queue) },
                        onHistory = { open(OperatorScreen.History) },
                        onComplete = { completing = true }, onRequestMaterials = { overlay = "request" },
                        correctionFor = { state.correction(number, it) },
                    )
                    OperatorScreen.History -> OperatorHistoryScreen(
                        claim, state.history(number),
                        onBack = { open(OperatorScreen.Case) }, onQueue = { open(OperatorScreen.Queue) },
                        onMaterials = ::materials,
                        onRequest = { overlay = "request" }, onComplete = { completing = true },
                    )
                    OperatorScreen.Correction, OperatorScreen.Request -> Unit
                }
            }
        }
        if (overlay == "correction") OperatorCorrectionDialog(claim, photo, state.correction(number, photo),
            onDismiss = { overlay = null }, onSave = {
                if (state.saveCorrection(number, photo, it)) overlay = null
            })
        if (overlay == "request") OperatorRequestDialog(claim, onDismiss = { overlay = null }, onSend = {
            if (state.requestMaterials(number, it)) overlay = null
        })
        if (completing) AlertDialog(
            onDismissRequest = { completing = false }, title = { Text("Завершить обработку") },
            text = { InsuranceField("Результат проверки *", completionComment, { completionComment = it }, multiline = true) },
            confirmButton = { TextButton(enabled = completionComment.isNotBlank() && claim.editable, onClick = {
                if (state.complete(number, completionComment)) { completing = false; open(OperatorScreen.History) }
            }) { Text("Завершить") } },
            dismissButton = { TextButton(onClick = { completing = false }) { Text("Отмена") } },
        )
        if (info != null) AlertDialog(
            onDismissRequest = { info = null },
            title = { Text(when (info) { "profile" -> "Профиль оператора"; "notifications" -> "Уведомления"; "help" -> "Помощь"; else -> "Материалы" }) },
            text = {
                Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    when (info) {
                        "profile" -> {
                            Label(OperatorName)
                            Caption("Оператор")
                            OperatorAvailabilityOptions(availability, saving = false, error = null) { availability = it }
                            TextLink("К клиентскому приложению", onClient)
                            if (onDemo != null) TextLink("Выбор роли", onDemo)
                        }
                        "notifications" -> {
                            if (notifications.isEmpty()) Caption("Новых уведомлений пока нет")
                            else notifications.forEach { Caption(it.comment, color = InsuranceColors.Ink) }
                        }
                        "help" -> Text("Выберите обращение в очереди, проверьте материалы и результат анализа. Исправления и запросы сохраняются в истории обращения.")
                        else -> Text(info.orEmpty())
                    }
                }
            },
            confirmButton = { TextButton(onClick = { info = null }) { Text("Закрыть") } },
        )
    }
}

@Composable
internal fun OperatorApp(
    api: OperatorWorkApi,
    operator: UserDto,
    onClient: () -> Unit,
    onSessionExpired: suspend (String?) -> Unit,
    onLogout: () -> Unit,
) {
    val owner = remember(operator.id) {
        object : ViewModelStoreOwner {
            override val viewModelStore = ViewModelStore()
        }
    }
    DisposableEffect(owner) { onDispose(owner.viewModelStore::clear) }
    val model = viewModel(viewModelStoreOwner = owner) {
        OperatorViewModel(api, operator.availability, onSessionExpired)
    }
    val state by model.state.collectAsStateWithLifecycle()
    val selection = state.card
    var screen by remember(selection?.id) { mutableStateOf(OperatorScreen.Case) }
    var fileIndex by remember(selection?.id) { mutableStateOf(0) }
    var workDialog by remember(selection?.id) { mutableStateOf<OperatorWorkDialog?>(null) }
    var dialog by remember { mutableStateOf<String?>(null) }
    val submitting = state.action == OperatorLoad.Loading

    LaunchedEffect(state.action) {
        when (val action = state.action) {
            is OperatorLoad.Ready -> {
                workDialog = null
                model.clearActionFeedback()
            }
            is OperatorLoad.Failed -> if (workDialog == null) {
                dialog = action.message
                model.clearActionFeedback()
            }
            else -> Unit
        }
    }

    fun showDialog(type: OperatorWorkDialog) {
        model.clearActionFeedback()
        workDialog = type
    }
    var downloading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val save = rememberFileDownload { dialog = it }
    val previewPdf = rememberPdfPreview { dialog = it }

    fun download(card: ClaimCard, index: Int) {
        val file = card.files.getOrNull(index)?.file ?: return
        if (downloading || !file.canRead) return
        downloading = true
        scope.launch {
            try {
                val name = file.fileLabel.ifBlank { "file-${file.id}" }
                save(name, file.mimeType, model.attachment(card.id, file.id))
            } catch (error: ApiException) {
                dialog = error.message ?: "Не удалось скачать файл"
            } finally {
                downloading = false
            }
        }
    }

    fun queue(assignment: QueueAssignment) {
        model.closeCard()
        model.filter(state.filters.copy(assignment = assignment))
    }

    val page = (state.page as? OperatorLoad.Ready)?.value
    OperatorLayout(
        account = StaffAccount(operator.fullName, StaffRole.Operator, { dialog = "profile" },
            availability = state.availability, onLogout = onLogout),
        queueCount = page?.total?.takeIf { state.filters == OperatorQueueFilters() },
        mineCount = page?.total?.takeIf { state.filters == OperatorQueueFilters(assignment = QueueAssignment.MINE) },
        mine = state.filters.assignment == QueueAssignment.MINE,
        search = state.filters.search,
        onSearch = { model.closeCard(); model.filter(state.filters.copy(search = it)) },
        onQueue = { queue(QueueAssignment.ALL) },
        onMine = { queue(QueueAssignment.MINE) },
        onNotifications = null,
        onHelp = { dialog = "Выберите обращение в очереди. В карточке доступны материалы и история." },
    ) {
        when (val result = selection?.result) {
            null -> OperatorQueueScreen(
                state = state,
                operatorId = operator.id,
                onFilter = model::filter,
                onPrevious = model::previousPage,
                onNext = model::nextPage,
                onRefresh = model::refreshQueue,
                onOpen = model::openClaim,
                onTake = { if (it.canTake) model.perform(it.id, OperatorClaimCommand.Take) },
            )
            OperatorLoad.Loading, is OperatorLoad.Failed -> StaffBody {
                OperatorHeading(selection.number) {
                    TextButton(onClick = model::closeCard) { Text("К очереди") }
                }
                if (result is OperatorLoad.Failed) {
                    OperatorNotice(result.message, warning = true)
                    TextButton(onClick = model::refreshCard) { Text("Повторить") }
                } else Caption("Загружаем карточку…")
            }
            is OperatorLoad.Ready -> {
                val card = result.value
                val directions = (state.directions as? OperatorLoad.Ready)?.value.orEmpty()
                val claim = card.toOperatorClaim(directions)
                val access = card.workAccess(operator.id)
                val selectedFile = card.files.getOrNull(fileIndex)?.file
                val request = { showDialog(OperatorWorkDialog.MATERIALS) }.takeIf { access.inReview }
                val complete = { showDialog(OperatorWorkDialog.COMPLETE) }.takeIf { access.inReview }
                val materials: (Int) -> Unit = { fileIndex = it; screen = OperatorScreen.Materials }
                when (screen) {
                    OperatorScreen.Materials -> OperatorMaterialsScreen(
                        claim, fileIndex, correction = null, onSelect = { fileIndex = it },
                        onCorrect = { showDialog(OperatorWorkDialog.DECISION) }.takeIf { access.canEdit },
                        onRequest = { showDialog(OperatorWorkDialog.REPLACE_PHOTO) }
                            .takeIf { access.inReview && selectedFile?.canRequestReplacement == true },
                        onQualityReview = { showDialog(OperatorWorkDialog.PHOTO_QUALITY) }.takeIf { access.canEdit },
                        onDownload = { download(card, it) }, actionPending = submitting,
                        card = card, loadPhoto = { model.photoPreview(card.id, it) }, onBack = { screen = OperatorScreen.Case },
                        onQueue = model::closeCard, onHistory = { screen = OperatorScreen.History },
                        onRequestMaterials = request, onComplete = complete,
                        onOpenPdf = previewPdf?.let { open ->
                            { fileId -> open { model.attachment(card.id, fileId) } }
                        },
                    )
                    OperatorScreen.History -> OperatorHistoryScreen(
                        claim, remember(card, directions) { card.operatorHistory(directions) },
                        eventType = card.eventTypeName ?: "Обращение", onBack = { screen = OperatorScreen.Case },
                        showClientEvents = true, card = card, onQueue = model::closeCard,
                        onMaterials = materials, onRequest = request, onComplete = complete, actionPending = submitting,
                        audit = { StaffAuditLog(card.id) { limit, offset -> model.audit(card.id, limit, offset) } },
                    )
                    else -> OperatorCaseScreen(
                        claim, onMaterials = materials,
                        onHistory = { screen = OperatorScreen.History },
                        onCorrect = { showDialog(OperatorWorkDialog.DECISION) }.takeIf { access.canEdit },
                        onRequest = request, onComplete = complete,
                        onTake = { model.perform(card.id, OperatorClaimCommand.Take) }.takeIf { access.canTake },
                        onStart = { model.perform(card.id, OperatorClaimCommand.StartReview) }.takeIf { access.canStart },
                        onRelease = { showDialog(OperatorWorkDialog.RELEASE) }.takeIf { access.canEdit },
                        onCancel = { showDialog(OperatorWorkDialog.CANCEL) }.takeIf { access.canCancel },
                        onDownload = { download(card, it) }, actionPending = submitting,
                        card = card, onQueue = model::closeCard,
                    )
                }
                workDialog?.let { type ->
                    OperatorActionDialog(type, card, claim, access, directions, fileIndex, state.action,
                        onDismiss = { workDialog = null; model.clearActionFeedback() },
                        onCommands = { commands -> model.perform(card.id, commands) },
                        onComplete = { model.complete(card.id, it) },
                    )
                }
            }
        }
    }
    dialog?.let { message ->
        val profile = message == "profile"
        AlertDialog(
            onDismissRequest = { dialog = null },
            title = { Text(if (profile) "Профиль оператора" else "Информация") },
            text = {
                if (profile) Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Label(operator.fullName)
                    operator.email?.let { Caption(it) }
                    OperatorAvailabilityOptions(
                        availability = state.availability,
                        saving = state.savingAvailability,
                        error = state.availabilityError,
                        onChange = model::setAvailability,
                    )
                    TextLink("К клиентскому приложению", onClient)
                } else Text(message)
            },
            confirmButton = { TextButton(onClick = { dialog = null }) { Text("Закрыть") } },
        )
    }
}

@Composable
private fun OperatorAvailabilityOptions(
    availability: OperatorAvailability?,
    saving: Boolean,
    error: String?,
    onChange: (OperatorAvailability) -> Unit,
) {
    Column {
        Label("Статус смены")
        if (availability == null) Caption("Текущий статус не указан")
        Column(Modifier.selectableGroup()) {
            for (option in OperatorAvailability.entries) {
                val selected = option == availability
                Row(
                    Modifier.fillMaxWidth().heightIn(min = 48.dp).selectable(
                        selected = selected,
                        enabled = !saving,
                        role = Role.RadioButton,
                        onClick = { onChange(option) },
                    ),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    RadioButton(selected = selected, onClick = null, enabled = !saving)
                    Text(option.shiftTitle())
                }
            }
        }
        if (saving) Caption("Сохраняем статус…")
        error?.let { OperatorNotice(it, warning = true) }
    }
}

@Composable
private fun OperatorLayout(
    account: StaffAccount,
    mine: Boolean,
    search: String,
    onSearch: (String) -> Unit,
    onQueue: () -> Unit,
    onMine: () -> Unit,
    onNotifications: (() -> Unit)?,
    onHelp: () -> Unit,
    queueCount: Long?,
    mineCount: Long?,
    unread: Int = 0,
    content: @Composable () -> Unit,
) {
    val menu = buildList {
        add(StaffNavItem("Очередь", Res.drawable.ic_queue, !mine, queueCount, onQueue))
        add(StaffNavItem("Мои обращения", Res.drawable.ic_file, mine, mineCount, onMine))
        if (onNotifications != null) {
            add(StaffNavItem("Уведомления", Res.drawable.ic_bell, count = unread.toLong().takeIf { it > 0 }, onOpen = onNotifications))
        }
    }
    StaffShell(account, menu, search, onSearch, onHelp, onNotifications, unread, content)
}
