package com.tinsurance.app

import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.*
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tinsurance.app.admin.AdminApp
import com.tinsurance.app.admin.AdminScreen
import com.tinsurance.app.admin.AdminState
import com.tinsurance.app.client.*
import com.tinsurance.app.demo.DemoLoginScreen
import com.tinsurance.app.demo.DemoRole
import com.tinsurance.app.operator.OperatorApp
import com.tinsurance.app.operator.OperatorScreen
import com.tinsurance.app.operator.OperatorState
import com.tinsurance.app.ui.*
import io.github.vinceglb.filekit.PlatformFile
import io.github.vinceglb.filekit.dialogs.FileKitMode
import io.github.vinceglb.filekit.dialogs.FileKitType
import io.github.vinceglb.filekit.dialogs.compose.rememberFilePickerLauncher
import io.github.vinceglb.filekit.name
import io.github.vinceglb.filekit.readBytes
import io.github.vinceglb.filekit.size
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.decodeToImageBitmap
import ru.tinsurance.api.ClaimStatus
import ru.tinsurance.api.mobile.ClaimListItem
import tinsurance.shared.generated.resources.*

@OptIn(ExperimentalResourceApi::class)
@Composable
fun App(
    showStatusBar: Boolean = false,
    initialScreen: ClientScreen = ClientScreen.Claims,
    initialOperatorScreen: OperatorScreen? = null,
    initialAdminScreen: AdminScreen? = null,
    showDemo: Boolean = false,
    networkAvailable: Boolean? = null,
    initialDemoClient: Boolean = false,
) {
    var role by rememberSaveable { mutableStateOf(when {
        showDemo -> "Demo"
        initialAdminScreen != null -> DemoRole.Admin.name
        initialOperatorScreen != null -> DemoRole.Operator.name
        else -> DemoRole.Client.name
    }) }
    var demoClient by rememberSaveable { mutableStateOf(initialDemoClient) }
    // Состояния учебных кабинетов живут между переключениями ролей и не создаются для клиента.
    val adminDemo by remember { lazy { AdminState() } }
    val operatorDemo by remember(initialOperatorScreen) {
        lazy { OperatorState(historyPreview = initialOperatorScreen == OperatorScreen.History) }
    }
    var switched by rememberSaveable { mutableStateOf(false) }
    fun switchDemoRole(next: DemoRole) {
        switched = true
        role = next.name
    }
    fun client() {
        demoClient = false
        role = DemoRole.Client.name
    }
    val entries = LocalEntryScreens.current
    val returnToClient = entries?.exitDemo ?: ::client
    ScreenTransition(role, Modifier.fillMaxSize(), exit = ExitTransition.None) { displayedRole ->
        when (displayedRole) {
            "Demo" -> {
                val open: (DemoRole) -> Unit = { selected ->
                    demoClient = selected == DemoRole.Client
                    role = selected.name
                }
                if (entries == null) DemoLoginScreen(open) else entries.demo(returnToClient, open)
            }
            DemoRole.Admin.name ->
                AdminApp(
                    initialScreen = if (switched) AdminScreen.Overview else initialAdminScreen ?: AdminScreen.Overview,
                    state = adminDemo, onClient = returnToClient, onDemo = { role = "Demo" },
                    onSwitchDemoRole = { switchDemoRole(DemoRole.Operator) },
                )
            DemoRole.Operator.name ->
                OperatorApp(
                    initialScreen = if (switched) OperatorScreen.Queue else initialOperatorScreen ?: OperatorScreen.Queue,
                    state = operatorDemo, onClient = returnToClient, onDemo = { role = "Demo" },
                    onSwitchDemoRole = { switchDemoRole(DemoRole.Admin) },
                )
            else ->
                ClientApp(
                    showStatusBar, initialScreen, demoClient, networkAvailable,
                    onOperator = { role = DemoRole.Operator.name },
                    onAdmin = { role = DemoRole.Admin.name },
                    onDemo = { role = "Demo" },
                )
        }
    }
}

@OptIn(ExperimentalResourceApi::class)
@Composable
private fun ClientApp(
    showStatusBar: Boolean,
    initialScreen: ClientScreen,
    demo: Boolean,
    networkAvailable: Boolean?,
    onOperator: () -> Unit,
    onAdmin: () -> Unit,
    onDemo: () -> Unit,
) {
    InsuranceTheme(client = true) {
        val draft = rememberSaveable(saver = ClaimDraft.Saver) { ClaimDraft() }
        var screenName by rememberSaveable { mutableStateOf(initialScreen.name) }
        var history by rememberSaveable { mutableStateOf(emptyList<String>()) }
        val screen = ClientScreen.valueOf(screenName)
        var claimNumber by rememberSaveable { mutableStateOf("ТС-10428") }
        var claimsTab by rememberSaveable { mutableStateOf(0) }
        var materialTab by rememberSaveable { mutableStateOf(0) }
        var repliedClaim by rememberSaveable { mutableStateOf("") }
        val demoDraft = remember { ClaimDraft() }
        val shownDraft = if (claimNumber == "ТС-10429") draft else demoDraft
        val inspection = LocalInspectionMode.current
        val previewMode = inspection || demo
        // Демо и превью не восстанавливают сессию настоящего клиента.
        val client = viewModel(key = if (previewMode) "client-demo" else "client") {
            ClientViewModel(initialOnline = if (previewMode) false else networkAvailable)
        }
        LaunchedEffect(networkAvailable, previewMode) {
            if (!previewMode && networkAvailable != null) client.onConnectivityChanged(networkAvailable)
        }
        // В @Preview нет backend: показываем пример списка без входа.
        val claims = if (previewMode) PreviewClaims else client.claims
        val policies = if (previewMode) PreviewPolicies else client.policies
        val profile = if (previewMode) PreviewProfile else client.user
        var demoNotifications by remember { mutableStateOf(PreviewNotifications) }
        val notifications = if (previewMode) demoNotifications else client.notifications
        // Открыто настоящее обращение из списка; иначе экраны показывают сценарий макета.
        val realClaim = !previewMode && client.claim.id != null
        // Вошли под настоящим пользователем: форма нового обращения работает с API.
        val realForm = !previewMode && profile != null
        val claimPolicy = policies.items.find { it.id == client.claim.details?.policyId }
        // Опрос уведомлений раз в 5 секунд, пока пользователь вошёл и приложение на экране:
        // в свёрнутом приложении и фоновой вкладке не тратим сеть.
        val lifecycleOwner = LocalLifecycleOwner.current
        val currentScreen by rememberUpdatedState(screen)
        LaunchedEffect(client.user, lifecycleOwner, previewMode) {
            if (!realForm) return@LaunchedEffect
            lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                while (true) {
                    delay(NotificationPollMillis)
                    client.pollNotifications(
                        onNotifications = currentScreen == ClientScreen.Notifications,
                        onClaims = currentScreen == ClientScreen.Claims,
                    )
                }
            }
        }
        LaunchedEffect(lifecycleOwner, previewMode) {
            if (previewMode) return@LaunchedEffect
            lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                while (true) {
                    delay(30_000)
                    client.retryDraft()
                }
            }
        }
        LaunchedEffect(screen, client.user, previewMode, networkAvailable) {
            if (!realForm || networkAvailable == false) return@LaunchedEffect
            when (screen) {
                ClientScreen.Claims -> {
                    client.loadClaims()
                    client.loadPolicies()
                    client.refreshUnreadCount()
                }
                ClientScreen.Policies -> {
                    client.loadPolicies()
                    client.refreshUnreadCount()
                }
                ClientScreen.Profile -> client.refreshUnreadCount()
                ClientScreen.Contract -> if (policies.items.isEmpty() && policies.error == null) client.loadPolicies()
                ClientScreen.Notifications -> client.loadNotifications()
                // Шаг 4 формы: при каждом открытии — свежая проверка полноты.
                ClientScreen.Review -> if (client.claim.details?.status == ClaimStatus.DRAFT) client.loadReview()
                else -> Unit
            }
        }
        var errors by remember { mutableStateOf(emptyMap<String, String>()) }
        var attachments by remember { mutableStateOf(emptyList<Attachment>()) }
        var photoReplaced by remember { mutableStateOf(false) }
        var formatError by remember { mutableStateOf(true) }
        var message by remember { mutableStateOf<String?>(null) }
        var dialog by remember { mutableStateOf<String?>(null) }
        var editingReview by remember { mutableStateOf(false) }
        // Куда загрузить файлы, выбранные в системном окне или снятые камерой.
        var uploadTarget by remember { mutableStateOf<UploadTarget?>(null) }
        // Ответы на запрошенные поля: fieldName → текст.
        var replyFields by remember { mutableStateOf(emptyMap<String, String>()) }
        // Флажок «Сведения верны» на шаге 4 настоящего черновика.
        var reviewConfirmed by remember { mutableStateOf(false) }
        var loadingFiles by remember { mutableStateOf(false) }
        val scope = rememberCoroutineScope()

        fun open(next: ClientScreen) {
            if (next.name == screenName) return
            history = history + screenName
            screenName = next.name
        }

        fun selectTab(tab: ClientScreen) {
            if (tab.name == screenName) return
            history = if (tab == ClientScreen.Claims) emptyList() else listOf(ClientScreen.Claims.name)
            screenName = tab.name
            editingReview = false
        }

        fun home() = selectTab(ClientScreen.Claims)

        fun openDraftForm(step: ClientScreen) {
            home()
            open(ClientScreen.Contract)
            if (step == ClientScreen.Event) {
                history = history + ClientScreen.Contract.name
                screenName = ClientScreen.Event.name
            }
        }

        val recovered = client.recoveredDraftScreen
        LaunchedEffect(recovered, realForm) {
            if (realForm && recovered != null) {
                if (screen == ClientScreen.Claims) openDraftForm(recovered)
                client.acknowledgeDraftRecovery()
            }
        }

        fun back() {
            if (history.isEmpty()) home()
            else {
                screenName = history.last()
                history = history.dropLast(1)
            }
        }

        fun logout() {
            home()
            client.logout()
        }

        fun edit(next: ClientScreen) {
            editingReview = true
            open(next)
        }

        // Экраны обращения — из API; черновик открывается в форме для продолжения.
        // В демо-режиме обращения из примера, поэтому экраны показывают сценарий макета.
        fun openListedClaim(claim: ClaimListItem) {
            claimNumber = claim.claimNumber
            when {
                previewMode -> client.openClaim(null)
                claim.status == ClaimStatus.DRAFT -> client.openDraft(claim.id)
                else -> client.openClaim(claim.id)
            }
            open(
                when {
                    claim.status == ClaimStatus.DRAFT -> ClientScreen.Contract
                    claim.actionRequired -> ClientScreen.Request
                    claim.isFinal -> ClientScreen.Completed
                    else -> ClientScreen.Progress
                }
            )
        }

        fun readDemoNotification(id: Long? = null) {
            val items = demoNotifications.items.map {
                if (id == null || it.id == id) it.copy(readAt = "2026-10-17T12:00:00+07:00") else it
            }
            demoNotifications = demoNotifications.copy(items = items, unreadCount = items.count { it.readAt == null })
        }

        fun continueForm(next: ClientScreen) {
            if (editingReview) {
                editingReview = false
                open(ClientScreen.Review)
            } else open(next)
        }

        // Черновик и ответ на запрос: файлы сразу уходят на сервер с выбранным типом документа.
        fun uploadToServer(files: List<PlatformFile>, target: UploadTarget) {
            scope.launch {
                try {
                    val read =
                        files.mapNotNull { file ->
                            val error = fileError(file.name, file.size(), 0, 0)
                            if (error != null) {
                                message = "${file.name}: $error"
                                null
                            } else file.name to file.readBytes()
                        }
                    client.uploadFiles(read, target.documentType, target.name, target.replacesFileId)
                } catch (cancelled: CancellationException) {
                    throw cancelled
                } catch (_: Throwable) {
                    message = "Не удалось прочитать файл. Попробуйте выбрать его ещё раз."
                }
            }
        }

        // Keep the picker at the root: on iOS it must outlive the screen that opens it.
        // The launcher keeps the first addFiles, so read state here, not vals like screen/realClaim.
        fun addFiles(files: List<PlatformFile>?) {
            if (files.isNullOrEmpty()) return
            val target = uploadTarget
            val onServerScreen =
                screenName in listOf(ClientScreen.Reply, ClientScreen.Materials, ClientScreen.PhotoQuality).map { it.name }
            if (!previewMode && client.claim.id != null && onServerScreen && target != null) {
                uploadToServer(files, target)
                return
            }
            scope.launch {
                loadingFiles = true
                try {
                    for (file in files) {
                        val totalSize = attachments.sumOf { it.bytes.size.toLong() } + 2_500_000L
                        val error =
                            fileError(file.name, file.size(), attachments.size + 2, totalSize)
                        if (error != null) {
                            message = "${file.name}: $error"
                            continue
                        }
                        val bytes = file.readBytes()
                        if (attachments.any { it.bytes.contentEquals(bytes) }) {
                            message = "Этот файл уже добавлен"
                            continue
                        }
                        val isPhoto = !file.name.endsWith(".pdf", ignoreCase = true)
                        val preview =
                            if (isPhoto) runCatching { bytes.decodeToImageBitmap() }.getOrNull()
                            else null
                        if (isPhoto && preview == null) {
                            message = "Не удалось прочитать ${file.name}. Выберите JPEG или PNG."
                            continue
                        }
                        attachments = attachments + Attachment(file.name, bytes, preview)
                        if (isPhoto) photoReplaced = true
                        formatError = false
                    }
                    if (screenName == ClientScreen.PhotoQuality.name && photoReplaced) back()
                } catch (cancelled: CancellationException) {
                    throw cancelled
                } catch (_: Throwable) {
                    message = "Не удалось прочитать файл. Попробуйте выбрать его ещё раз."
                } finally {
                    loadingFiles = false
                }
            }
        }

        val pickFiles: () -> Unit =
            if (inspection) ({})
            else {
                val picker =
                    rememberFilePickerLauncher(
                        type = FileKitType.File(extensions = listOf("jpg", "jpeg", "png", "pdf")),
                        mode = FileKitMode.Multiple(maxItems = 10),
                        onError = { message = "Не удалось открыть выбор файлов" },
                        onResult = ::addFiles,
                    )
                val launchPicker: () -> Unit = { picker.launch() }
                launchPicker
            }
        val takePhoto: () -> Unit =
            if (inspection) ({})
            else
                rememberPhotoCapture(
                    onResult = { file -> if (file != null) addFiles(listOf(file)) },
                    onError = { message = it },
                )
        val download: (String, ByteArray) -> Unit =
            if (inspection) ({ _, _ -> }) else rememberPdfDownload { message = it }

        fun saveDocument(summary: Boolean) {
            scope.launch {
                try {
                    val file = if (summary) "claim_summary.pdf" else "accident_notice.pdf"
                    val name = if (summary) "Сводка обращения.pdf" else "Извещение_ДТП.pdf"
                    download(name, Res.readBytes("files/$file"))
                } catch (cancelled: CancellationException) {
                    throw cancelled
                } catch (_: Throwable) {
                    message = "Не удалось открыть документ"
                }
            }
        }

        if (!inspection) {
            PlatformBackHandler(profile != null && history.isNotEmpty(), ::back)
        }
        val selectedTab = when (screen) {
            ClientScreen.Policies, ClientScreen.Profile -> screen
            ClientScreen.Notifications -> when (history.lastOrNull()) {
                ClientScreen.Policies.name -> ClientScreen.Policies
                ClientScreen.Profile.name -> ClientScreen.Profile
                else -> ClientScreen.Claims
            }
            else -> ClientScreen.Claims
        }
        val entries = LocalEntryScreens.current
        // Форма входа в браузере занимает всё окно, а кабинет ограничен шириной ClientFrame.
        if (entries != null && profile == null && !client.restoring) {
            entries.login(client.login, client::login)
            return@InsuranceTheme
        }
        ClientFrame(
            header = entries?.clientHeader?.takeIf { realForm },
            showStatusBar = showStatusBar,
            offline = !previewMode && client.offline,
            screen = screen.takeIf { profile != null },
            selectedTab = selectedTab,
            onSelectTab = ::selectTab,
            signedOut = {
                ScreenTransition(client.restoring, Modifier.fillMaxSize()) { restoring ->
                    if (restoring) ScreenBody { Caption("Входим…") }
                    else LoginScreen(client.login, client::login, onOperator, onAdmin, onDemo)
                }
            },
        ) { displayedScreen ->
            if (profile == null) return@ClientFrame
            when (displayedScreen) {
                ClientScreen.Claims,
                ClientScreen.Policies,
                ClientScreen.Profile ->
                    BrandHeader(
                        profileName = profile.fullName,
                        onNotifications = { open(ClientScreen.Notifications) },
                        onProfile = { selectTab(ClientScreen.Profile) },
                        unread = notifications.unreadCount,
                    )
                ClientScreen.Notifications -> BackHeader("Страхование", ::back)
                ClientScreen.Contract -> BackHeader("", ::back, step = 1)
                ClientScreen.Event -> BackHeader("", ::back, step = 2)
                ClientScreen.Materials -> BackHeader("", ::back, step = 3)
                ClientScreen.Review -> BackHeader("", ::back, step = 4)
                ClientScreen.PhotoQuality -> BackHeader("Проверка качества фото", ::back)
                ClientScreen.Sent -> BackHeader("Отправка обращения", ::home)
                ClientScreen.Reply -> BackHeader("Дополните обращение", ::back)
                // У настоящего обращения номер с сервера: новое обращение в списке ещё не открывали.
                else ->
                    BackHeader(
                        "Обращение № ${client.claim.details?.claimNumber?.takeIf { realClaim } ?: claimNumber}",
                        ::back,
                    )
            }
            Box(Modifier.weight(1f).fillMaxWidth()) {
                when (displayedScreen) {
                    ClientScreen.Claims ->
                        ClaimsScreen(
                            state = claims,
                            policy = policies.items.firstOrNull(),
                            tab = claimsTab,
                            onTab = { claimsTab = it },
                            onNew = {
                                if (realForm) client.startNewClaim()
                                open(ClientScreen.Contract)
                            },
                            onOpen = ::openListedClaim,
                            onPolicies = { selectTab(ClientScreen.Policies) },
                            onRetry = { if (!previewMode) client.loadClaims() },
                            onResumeLocal = client.localDraftScreen?.takeIf { realForm }?.let { step ->
                                { client.resumeLocalDraft(); openDraftForm(step) }
                            },
                        )
                    ClientScreen.Policies ->
                        PoliciesScreen(policies, client::loadPolicies)
                    ClientScreen.Profile ->
                        ProfileScreen(
                            user = profile,
                            notificationsEnabled = draft.notifications,
                            onNotificationsChange = { draft.notifications = it },
                            onLogout = if (realForm) ::logout else null,
                            onDemo = onDemo,
                        )
                    ClientScreen.Contract ->
                        if (realForm)
                            DraftContractScreen(
                                client.draft,
                                policies,
                                client.claim.details?.claimNumber,
                                client::updateForm,
                                client::loadPolicies,
                            )
                        else ContractScreen(draft) { dialog = "policy" }
                    ClientScreen.Event ->
                        if (realForm) DraftEventScreen(client.draft, client::updateForm)
                        else EventScreen(draft, errors) { dialog = "participants" }
                    ClientScreen.Materials -> {
                        val details = client.claim.details
                        if (realForm && details != null)
                            DraftMaterialsScreen(
                                details,
                                client.draft.selectedType?.documents.orEmpty(),
                                client.reply,
                                onPickFiles = { doc ->
                                    uploadTarget = UploadTarget(doc.documentType, doc.name)
                                    pickFiles()
                                },
                                onTakePhoto = { doc ->
                                    uploadTarget = UploadTarget(doc.documentType, doc.name)
                                    takePhoto()
                                },
                                onDelete = { file -> client.deleteDraftFile(file.id) },
                            )
                        else if (realForm)
                            ScreenBody { LoadingOrError(client.claim, client::reloadClaim) }
                        else
                            MaterialsScreen(
                                tab = materialTab,
                                onTab = { materialTab = it },
                                attachments = attachments,
                                photoReplaced = photoReplaced,
                                formatError = formatError,
                                onUpload = pickFiles,
                                onPhoto = { dark ->
                                    if (dark) open(ClientScreen.PhotoQuality)
                                    else dialog = "photo"
                                },
                                onRemove = { file ->
                                    attachments = attachments.filterNot { it === file }
                                    photoReplaced = attachments.any { it.isPhoto }
                                },
                                onDocument = { saveDocument(false) },
                            )
                    }
                    ClientScreen.PhotoQuality -> {
                        val details = client.claim.details
                        if (realForm && details != null)
                            DraftPhotoQualityScreen(
                                details,
                                client.draft.selectedType?.documents.orEmpty(),
                                client.reply,
                                onPickFiles = { doc ->
                                    uploadTarget = UploadTarget(doc.documentType, doc.name)
                                    pickFiles()
                                },
                                onTakePhoto = { doc ->
                                    uploadTarget = UploadTarget(doc.documentType, doc.name)
                                    takePhoto()
                                },
                                onDelete = { file -> client.deleteDraftFile(file.id) },
                            )
                        else PhotoQualityScreen()
                    }
                    ClientScreen.Review -> {
                        val details = client.claim.details
                        if (realForm && details != null)
                            DraftReviewScreen(
                                details,
                                client.draft.selectedType,
                                claimPolicy,
                                client.review,
                                confirmed = reviewConfirmed,
                                onConfirm = { reviewConfirmed = it },
                                onEdit = ::edit,
                            )
                        else
                            ReviewScreen(
                                draft,
                                if (photoReplaced) 1 + attachments.count { it.isPhoto } else 4,
                                1 + attachments.count { !it.isPhoto },
                                ::edit,
                            )
                    }
                    ClientScreen.Sent ->
                        if (realClaim) DraftSentScreen(client.claim, client::reloadClaim)
                        else SentScreen(claimNumber)
                    ClientScreen.Progress ->
                        if (realClaim)
                            ClaimProgressScreen(
                                client.claim,
                                claimPolicy,
                                onMaterials = { dialog = "materials" },
                                onDetails = { dialog = "details" },
                                onRetry = client::reloadClaim,
                            )
                        else
                            ProgressScreen(
                                shownDraft,
                                repliedClaim == claimNumber,
                                onMaterials = { dialog = "materials" },
                                onDetails = { dialog = "details" },
                                onReply = { open(ClientScreen.Reply) },
                            )
                    ClientScreen.Request ->
                        if (realClaim) ClaimRequestScreen(client.claim, client::reloadClaim)
                        else RequestScreen()
                    ClientScreen.Reply ->
                        if (realClaim)
                            ClaimReplyScreen(
                                client.claim,
                                client.reply,
                                replyFields,
                                onField = { name, value ->
                                    replyFields = replyFields + (name to value)
                                },
                                onPickFiles = { item ->
                                    uploadTarget = UploadTarget.of(item)
                                    pickFiles()
                                },
                                onTakePhoto = { item ->
                                    uploadTarget = UploadTarget.of(item)
                                    takePhoto()
                                },
                                onRequest = ::back,
                                onRetry = client::reloadClaim,
                            )
                        else
                            ReplyScreen(
                                draft,
                                claimNumber,
                                attachments.lastOrNull { it.isPhoto },
                                onRequest = { open(ClientScreen.Request) },
                                onUpload = pickFiles,
                                onDocument = { saveDocument(false) },
                            )
                    ClientScreen.Completed ->
                        if (realClaim)
                            ClaimCompletedScreen(client.claim, client::reloadClaim)
                        else CompletedScreen { saveDocument(true) }
                    ClientScreen.Notifications ->
                        NotificationsScreen(
                            notifications,
                            claims.claims.associate { it.id to it.claimNumber },
                            onReadAll = { if (previewMode) readDemoNotification() else client.markAllRead() },
                            onOpen = { item ->
                                if (previewMode) readDemoNotification(item.id) else client.markRead(item.id)
                                val claimId = item.claimId ?: return@NotificationsScreen
                                val listed = claims.claims.find { it.id == claimId }
                                if (listed != null) openListedClaim(listed)
                                else if (!previewMode) { client.openClaim(claimId); open(ClientScreen.Progress) }
                            },
                            onMore = { if (!previewMode) client.loadMoreNotifications() },
                            onRetry = { if (!previewMode) client.loadNotifications() },
                        )
                }
            }
            when (displayedScreen) {
                ClientScreen.Claims,
                ClientScreen.Policies,
                ClientScreen.Profile,
                ClientScreen.Progress,
                ClientScreen.Notifications -> Unit
                ClientScreen.Contract ->
                    if (realForm)
                        ActionFooter(
                            if (client.draft.saving) "Сохраняем…" else "Продолжить",
                            { client.saveContract { continueForm(ClientScreen.Event) } },
                            enabled = !client.draft.saving && !client.draft.loading,
                        )
                    else ActionFooter("Продолжить", { continueForm(ClientScreen.Event) })
                ClientScreen.Event ->
                    if (realForm)
                        ActionFooter(
                            if (client.draft.saving) "Сохраняем…" else "К материалам",
                            { client.saveEvent { continueForm(ClientScreen.Materials) } },
                            enabled = !client.draft.saving,
                        )
                    else
                        ActionFooter(
                            "К материалам",
                            {
                                errors = validateEvent(draft)
                                if (errors.isEmpty()) continueForm(ClientScreen.Materials)
                            },
                        )
                ClientScreen.Materials ->
                    if (realForm)
                        ActionFooter(
                            if (client.reply.uploading) "Загружаем файлы…" else "Проверить материалы",
                            {
                                // Есть отклонённые или ещё проверяемые фото — сначала экран 05.
                                val docs = client.draft.selectedType?.documents.orEmpty()
                                val toReview = client.claim.details?.photosToReview(docs).orEmpty()
                                if (toReview.isNotEmpty()) open(ClientScreen.PhotoQuality)
                                else continueForm(ClientScreen.Review)
                            },
                            enabled = !client.reply.uploading,
                        )
                    else
                        ActionFooter(
                            if (loadingFiles) "Добавляем файлы…" else "Проверить материалы",
                            {
                                if (photoReplaced) continueForm(ClientScreen.Review)
                                else open(ClientScreen.PhotoQuality)
                            },
                            enabled = !loadingFiles,
                        )
                ClientScreen.PhotoQuality ->
                    if (realForm)
                        ActionFooter(
                            if (client.reply.uploading) "Загружаем файлы…" else "Продолжить",
                            { continueForm(ClientScreen.Review) },
                            enabled = !client.reply.uploading,
                        )
                    else
                        ActionFooter(
                            "Сделать новое фото",
                            takePhoto,
                            enabled = !loadingFiles,
                            link = "Выбрать из файлов",
                            onLink = pickFiles,
                        )
                ClientScreen.Review ->
                    if (realForm) {
                        val review = client.review
                        ActionFooter(
                            if (review.sending) "Отправляем…" else "Отправить обращение",
                            {
                                client.submitDraft {
                                    reviewConfirmed = false
                                    home()
                                    open(ClientScreen.Sent)
                                }
                            },
                            enabled = reviewConfirmed && !review.blocked && !review.loading && !review.sending,
                        )
                    } else
                        ActionFooter(
                            "Отправить обращение",
                            {
                                claimNumber = "ТС-10429"
                                open(ClientScreen.Sent)
                            },
                            enabled = draft.confirmed,
                        )
                ClientScreen.Sent ->
                    if (realClaim) {
                        val needsInfo = client.claim.details?.status == ClaimStatus.NEEDS_INFO
                        ActionFooter(
                            if (needsInfo) "Добавить материалы" else "Следить за обращением",
                            { open(if (needsInfo) ClientScreen.Request else ClientScreen.Progress) },
                            link = "К списку обращений",
                            onLink = ::home,
                        )
                    } else
                        ActionFooter(
                            "Следить за обращением",
                            {
                                // Отправка пока локальная: показываем демо-ход обработки.
                                client.openClaim(null)
                                open(ClientScreen.Progress)
                            },
                            link = "К списку обращений",
                            onLink = ::home,
                        )
                ClientScreen.Request ->
                    ActionFooter(
                        "Добавить материалы",
                        {
                            val details = client.claim.details
                            if (realClaim && details != null) {
                                client.resetReply()
                                // Подставляем текущие значения: сервер принимает и подтверждение прежнего.
                                replyFields =
                                    details.openInfoRequest?.items.orEmpty()
                                        .mapNotNull { it.fieldName }
                                        .filter(::isTextField)
                                        .associateWith { currentFieldValue(details, it) }
                            }
                            open(ClientScreen.Reply)
                        },
                        enabled = !realClaim || client.claim.details?.openInfoRequest != null,
                        link = "Открыть исходное обращение",
                        onLink = { open(ClientScreen.Progress) },
                    )
                ClientScreen.Reply ->
                    if (realClaim) {
                        val reply = client.reply
                        ActionFooter(
                            if (reply.sending) "Отправляем…" else "Отправить дополнение",
                            {
                                val requested =
                                    client.claim.details?.openInfoRequest?.items.orEmpty()
                                        .filter { !it.isFulfilled }
                                        .mapNotNull { it.fieldName }
                                client.sendReply(replyFields.filterKeys { it in requested }) {
                                    home()
                                    open(ClientScreen.Progress)
                                }
                            },
                            enabled = !reply.uploading && !reply.sending,
                        )
                    } else
                        ActionFooter(
                            "Отправить дополнение",
                            {
                                repliedClaim = claimNumber
                                open(ClientScreen.Progress)
                            },
                            enabled = !loadingFiles,
                        )
                ClientScreen.Completed -> ActionFooter("К обращениям", ::home, secondary = true)
            }
        }
        if (dialog != null)
            ClientDialog(
                dialog!!,
                if (dialog == "details") shownDraft else draft,
                policies = policies.items,
                claim = client.claim.details.takeIf { realClaim },
            ) {
                dialog = null
            }
        if (message != null) {
            AlertDialog(
                onDismissRequest = { message = null },
                title = { Text("Материалы обращения") },
                text = { Text(message!!) },
                confirmButton = { TextButton(onClick = { message = null }) { Text("Понятно") } },
            )
        }
    }
}
