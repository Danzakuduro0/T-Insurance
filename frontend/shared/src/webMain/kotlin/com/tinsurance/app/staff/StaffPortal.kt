package com.tinsurance.app.staff

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tinsurance.app.admin.AdminRoute
import com.tinsurance.app.admin.LiveAdminApp
import com.tinsurance.app.auth.WebLoginScreen
import com.tinsurance.app.data.StaffApiClient
import com.tinsurance.app.operator.OperatorApp
import com.tinsurance.app.ui.Caption
import ru.tinsurance.api.Role

@Composable
internal fun StaffPortal(
    route: AdminRoute,
    onAdminNavigate: (AdminRoute) -> Unit,
    onClient: () -> Unit,
    onDemo: () -> Unit,
    online: Boolean,
) {
    val auth = viewModel { StaffAuthViewModel(StaffApiClient(StaffBrowserStore)) }
    val state by auth.state.collectAsStateWithLifecycle()

    StaffTheme {
        when (val current = state) {
            StaffAuthState.Restoring -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    CircularProgressIndicator(Modifier.size(20.dp))
                    Caption("Восстанавливаем сессию…")
                }
            }
            is StaffAuthState.SignedOut -> WebLoginScreen(
                staff = true,
                loading = current.signingIn,
                error = current.error,
                online = online,
                onLogin = auth::login,
                onSwitch = onClient,
                onDemo = onDemo,
                onRetry = if (current.canRetryRestore) auth::retryRestore else null,
            )
            is StaffAuthState.SignedIn -> StaffCabinet(current, auth, route, onAdminNavigate, onClient)
        }
    }
}

@Composable
private fun StaffCabinet(
    state: StaffAuthState.SignedIn,
    auth: StaffAuthViewModel,
    route: AdminRoute,
    onAdminNavigate: (AdminRoute) -> Unit,
    onClient: () -> Unit,
) {
    if (state.signingOut) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Выходим…") }
        return
    }
    when (state.user.role) {
        Role.OPERATOR -> OperatorApp(auth.operatorApi, state.user, onClient, auth::sessionExpired, auth::logout)
        Role.ADMIN -> LiveAdminApp(
            auth.adminApi, state.user, route, onAdminNavigate, onClient, auth::sessionExpired, auth::logout,
        )
        Role.CLIENT -> Unit
    }
}
