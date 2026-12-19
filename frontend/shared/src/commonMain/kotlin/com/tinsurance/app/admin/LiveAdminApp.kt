package com.tinsurance.app.admin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tinsurance.app.data.AdminApi
import com.tinsurance.app.data.OperatorQueueFilters
import com.tinsurance.app.data.QueueAssignment
import com.tinsurance.app.operator.OperatorLoad
import com.tinsurance.app.ui.Caption
import com.tinsurance.app.ui.InsuranceButton
import com.tinsurance.app.ui.Label
import com.tinsurance.app.ui.TextLink
import ru.tinsurance.api.ClaimStatus
import ru.tinsurance.api.UserDto

private val LiveAdminScreens = listOf(AdminScreen.Overview, AdminScreen.Queue, AdminScreen.Team)

@Composable
internal fun LiveAdminApp(
    api: AdminApi,
    administrator: UserDto,
    route: AdminRoute,
    onNavigate: (AdminRoute) -> Unit,
    onClient: () -> Unit,
    onSessionExpired: suspend (String?) -> Unit,
    onLogout: () -> Unit,
) {
    val owner = remember(api, administrator.id) {
        object : ViewModelStoreOwner {
            override val viewModelStore = ViewModelStore()
        }
    }
    DisposableEffect(owner) { onDispose(owner.viewModelStore::clear) }
    val model = viewModel(viewModelStoreOwner = owner) { AdminViewModel(api, onSessionExpired) }
    val state by model.state.collectAsStateWithLifecycle()
    var profileOpen by remember { mutableStateOf(false) }
    val directionNames = state.directionNames

    LaunchedEffect(route) {
        if (route == AdminRoute.Team) {
            model.refreshOperators()
            model.refreshCandidates()
        }
    }

    fun open(screen: AdminScreen) {
        when (screen) {
            AdminScreen.Overview -> onNavigate(AdminRoute.Overview)
            AdminScreen.Queue -> onNavigate(AdminRoute.Queue)
            AdminScreen.Team -> onNavigate(AdminRoute.Team)
            AdminScreen.Rules, AdminScreen.Journal -> Unit
        }
    }

    AdminLayout(
        route.screen, ::open, state.filters.search,
        onSearch = { query ->
            model.filter(OperatorQueueFilters(search = query))
            if (route != AdminRoute.Queue) onNavigate(AdminRoute.Queue)
        },
        onProfile = { profileOpen = true },
        profileName = administrator.fullName,
        screens = LiveAdminScreens,
        queueCount = (state.queue as? OperatorLoad.Ready)?.value?.total?.takeIf { state.filters == OperatorQueueFilters() },
        onLogout = onLogout,
    ) {
        when (route) {
            AdminRoute.Overview -> AdminOverviewScreen(
                state.dashboard, directionNames, model::refreshDashboard,
                onTeam = { onNavigate(AdminRoute.Team) },
            ) {
                model.filter(OperatorQueueFilters(status = ClaimStatus.QUEUED, assignment = QueueAssignment.UNASSIGNED))
                onNavigate(AdminRoute.Queue)
            }
            AdminRoute.Queue -> AdminQueueScreen(
                state.queue, state.filters, directionNames, model::filter, model::previousPage,
                model::nextPage, model::refreshQueue, onOpen = { onNavigate(AdminRoute.Claim(it.id)) },
                onDistribute = { onNavigate(AdminRoute.Team) },
                onAssign = { item ->
                    model.select(item)
                    onNavigate(AdminRoute.Team)
                },
            )
            AdminRoute.Team -> AdminTeamScreen(
                state, model::refreshOperators, model::refreshCandidates, model::loadCandidates, model::select,
                model::clearSelection, model::assign, onQueue = { onNavigate(AdminRoute.Queue) },
            )
            is AdminRoute.Claim -> key(route.id) {
                AdminClaimView(route.id, state.directions, model, onQueue = { onNavigate(AdminRoute.Queue) })
            }
        }
    }

    if (profileOpen) {
        AlertDialog(
            onDismissRequest = { profileOpen = false },
            title = { Text("Профиль администратора") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Label(administrator.fullName)
                    Caption("Администратор")
                    TextLink("К клиентскому приложению", onClient)
                }
            },
            confirmButton = { TextButton(onClick = { profileOpen = false }) { Text("Закрыть") } },
        )
    }
}

@Composable
internal fun AdminLoadMessage(state: OperatorLoad<*>, loading: String, onRetry: () -> Unit) {
    when (state) {
        OperatorLoad.Loading -> Caption(loading)
        is OperatorLoad.Failed -> {
            Caption(state.message)
            InsuranceButton("Повторить", onRetry, secondary = true, compact = true)
        }
        is OperatorLoad.Ready -> Unit
    }
}
