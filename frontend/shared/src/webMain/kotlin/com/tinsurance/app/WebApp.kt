package com.tinsurance.app

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tinsurance.app.admin.AdminRoute
import com.tinsurance.app.admin.AdminScreen
import com.tinsurance.app.auth.WebDemoPicker
import com.tinsurance.app.auth.WebLoginScreen
import com.tinsurance.app.client.ClientScreen
import com.tinsurance.app.demo.DemoRole
import com.tinsurance.app.operator.OperatorScreen
import com.tinsurance.app.staff.StaffPortal
import web.events.addHandler
import web.navigator.navigator
import web.window.offlineEvent
import web.window.onlineEvent
import web.window.window

@Composable
fun WebApp(fragment: String, navigate: (String) -> Unit) {
    var online by remember { mutableStateOf(navigator.onLine) }
    DisposableEffect(Unit) {
        val removeOnline = window.onlineEvent.addHandler { online = true }
        val removeOffline = window.offlineEvent.addHandler { online = false }
        onDispose {
            removeOnline()
            removeOffline()
        }
    }
    var demoOrigin by remember { mutableStateOf("") }
    fun openDemo() {
        demoOrigin = AdminRoute.fromFragment(fragment)?.fragment.orEmpty()
        navigate("Demo")
    }

    val staffRoute = AdminRoute.fromFragment(fragment)
    if (staffRoute != null) {
        StaffPortal(
            staffRoute, onAdminNavigate = { navigate(it.fragment) }, onClient = { navigate("") },
            onDemo = ::openDemo, online = online,
        )
        return
    }

    val showDemo = fragment.equals("Demo", ignoreCase = true)
    val entries = EntryScreens(
        login = { state, submit ->
            WebLoginScreen(
                staff = false, loading = state.loading, error = state.error, online = online,
                onLogin = submit, onSwitch = { navigate("staff") }, onDemo = ::openDemo,
            )
        },
        demo = { back, open ->
            WebDemoPicker(
                initialRole = if (showDemo && demoOrigin.isNotEmpty()) DemoRole.Operator else DemoRole.Client,
                onBack = { if (showDemo) navigate(demoOrigin) else back() },
                onOpen = open,
            )
        },
        exitDemo = if (fragment.isEmpty()) null else ({ navigate("") }),
        clientHeader = {
            Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp), horizontalArrangement = Arrangement.End) {
                TextButton(onClick = { navigate("staff") }) { Text("Вход для сотрудников") }
            }
        },
    )
    key(fragment) {
        CompositionLocalProvider(LocalEntryScreens provides entries) {
            val clientScreen = ClientScreen.entries.firstOrNull { it.name.equals(fragment, ignoreCase = true) }
            App(
                showStatusBar = clientScreen != null,
                initialDemoClient = clientScreen != null,
                initialScreen = clientScreen ?: ClientScreen.Claims,
                initialOperatorScreen = OperatorScreen.entries.firstOrNull { "Operator${it.name}".equals(fragment, true) },
                initialAdminScreen = AdminScreen.entries.firstOrNull { "Admin${it.name}".equals(fragment, true) },
                showDemo = showDemo,
                networkAvailable = online,
            )
        }
    }
}
