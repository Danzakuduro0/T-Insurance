package com.tinsurance.app.admin

import androidx.compose.foundation.layout.*
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.unit.dp
import com.tinsurance.app.PlatformBackHandler
import com.tinsurance.app.staff.*
import com.tinsurance.app.ui.*
import tinsurance.shared.generated.resources.*

@Composable
fun AdminApp(
    initialScreen: AdminScreen = AdminScreen.Overview,
    onClient: () -> Unit = {},
    onDemo: (() -> Unit)? = null,
    state: AdminState = remember { AdminState() },
    onSwitchDemoRole: (() -> Unit)? = null,
) {
    var screenName by rememberSaveable { mutableStateOf(initialScreen.name) }
    var selected by rememberSaveable { mutableStateOf(state.unassigned.map { it.number }) }
    var search by rememberSaveable { mutableStateOf("") }
    var queueStatus by rememberSaveable { mutableStateOf("") }
    var info by remember { mutableStateOf<String?>(null) }
    var seenEvents by remember { mutableIntStateOf(0) }
    val screen = AdminScreen.valueOf(screenName)

    fun open(next: AdminScreen) {
        if (next == AdminScreen.Team) selected = state.unassigned.map { it.number }
        if (next == AdminScreen.Queue) queueStatus = ""
        screenName = next.name
    }

    fun distribute(numbers: List<String>) {
        selected = numbers
        screenName = AdminScreen.Team.name
    }

    if (!LocalInspectionMode.current) PlatformBackHandler(screen != AdminScreen.Overview) { open(AdminScreen.Overview) }
    StaffTheme {
        AdminLayout(
            screen, ::open, search,
            onSearch = { search = it; open(AdminScreen.Queue) },
            onProfile = { info = "profile" },
            onNotifications = { seenEvents = state.events.size; info = "notifications" },
            unread = state.events.size - seenEvents,
            queueCount = state.claims.size.toLong(),
            onSwitchDemoRole = onSwitchDemoRole,
        ) {
            ScreenTransition(screen, Modifier.fillMaxSize()) { displayedScreen ->
                when (displayedScreen) {
                    AdminScreen.Overview -> AdminOverviewScreen(state,
                        onQueue = { open(AdminScreen.Queue) },
                        onDistribute = { distribute(state.unassigned.map { it.number }) },
                        onOpen = { distribute(listOf(it)) }, onTasks = {
                            open(AdminScreen.Queue)
                            queueStatus = "Проверка материалов"
                        })
                    AdminScreen.Team -> AdminTeamScreen(state, selected,
                        onQueue = { open(AdminScreen.Queue) },
                        onAssigned = { info = "Обращения переназначены. Изменения записаны в журнал." })
                    AdminScreen.Rules -> AdminRulesScreen(state.rules, state::saveRules,
                        onJournal = { open(AdminScreen.Journal) },
                        onSaved = { info = "Правила сохранены для новых обращений." })
                    AdminScreen.Queue -> AdminQueueScreen(state.claims, search, { search = it }, queueStatus,
                        onDistribute = { distribute(state.unassigned.map { it.number }) },
                        onAssign = { distribute(listOf(it)) })
                    AdminScreen.Journal -> AdminJournalScreen(state.events, onRules = { open(AdminScreen.Rules) })
                }
            }
        }
        if (info != null) AlertDialog(
            onDismissRequest = { info = null },
            title = { Text(when (info) { "profile" -> "Профиль администратора"; "notifications" -> "Уведомления"; else -> "Готово" }) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    when (info) {
                        "profile" -> {
                            Label(AdminName)
                            Caption("Администратор")
                            if (onDemo != null) TextLink("Выбор роли", onDemo)
                            TextLink("К клиентскому приложению", onClient)
                        }
                        "notifications" -> {
                            if (state.events.isEmpty()) Caption("Новых уведомлений пока нет")
                            else state.events.take(5).forEach { Caption("${it.action} · ${it.subject}", color = InsuranceColors.Ink) }
                            TextLink("Открыть журнал", { info = null; open(AdminScreen.Journal) })
                        }
                        else -> Text(info.orEmpty())
                    }
                }
            },
            confirmButton = { TextButton(onClick = { info = null }) { Text("Закрыть") } },
        )
    }
}

@Composable
internal fun AdminLayout(
    screen: AdminScreen,
    onOpen: (AdminScreen) -> Unit,
    search: String,
    onSearch: (String) -> Unit,
    onProfile: () -> Unit,
    onNotifications: (() -> Unit)? = null,
    profileName: String = AdminName,
    screens: List<AdminScreen> = AdminScreen.entries,
    queueCount: Long? = null,
    unread: Int = 0,
    onLogout: (() -> Unit)? = null,
    onSwitchDemoRole: (() -> Unit)? = null,
    content: @Composable () -> Unit,
) {
    var help by remember { mutableStateOf(false) }
    val menu = screens.map { next ->
        val (title, icon) = when (next) {
            AdminScreen.Overview -> "Обзор" to Res.drawable.ic_chart
            AdminScreen.Queue -> "Очередь" to Res.drawable.ic_queue
            AdminScreen.Team -> "Команда" to Res.drawable.ic_team
            AdminScreen.Rules -> "Правила" to Res.drawable.ic_settings
            AdminScreen.Journal -> "Журнал" to Res.drawable.ic_history
        }
        StaffNavItem(title, icon, next == screen, queueCount.takeIf { next == AdminScreen.Queue }) { onOpen(next) }
    }
    StaffShell(
        account = StaffAccount(profileName, StaffRole.Admin, onProfile,
            onLogout = onLogout, onSwitchDemoRole = onSwitchDemoRole),
        menu = menu,
        search = search,
        onSearch = onSearch,
        onHelp = { help = true },
        onNotifications = onNotifications,
        unread = unread,
        content = content,
    )
    if (help) {
        AlertDialog(
            onDismissRequest = { help = false },
            title = { Text("Помощь") },
            text = { Text("Найдите обращение в очереди и выберите исполнителя. В разделе «Команда» можно проверить нагрузку и распределить обращения между операторами.") },
            confirmButton = { TextButton(onClick = { help = false }) { Text("Закрыть") } },
        )
    }
}
