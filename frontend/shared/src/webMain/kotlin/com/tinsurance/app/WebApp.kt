package com.tinsurance.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.tinsurance.app.admin.AdminRoute
import com.tinsurance.app.admin.AdminScreen
import com.tinsurance.app.client.ClientScreen
import com.tinsurance.app.operator.OperatorScreen
import com.tinsurance.app.staff.StaffPortal
import com.tinsurance.app.ui.InsuranceTheme
import web.events.addHandler
import web.navigator.navigator
import web.window.offlineEvent
import web.window.onlineEvent
import web.window.window

@Composable
fun WebApp(fragment: String, navigate: (String) -> Unit) {
    val staffRoute = AdminRoute.fromFragment(fragment)
    if (staffRoute != null) {
        StaffPortal(staffRoute, onAdminNavigate = { navigate(it.fragment) }, onClient = { navigate("") })
        return
    }

    key(fragment) { WebPublicContent(fragment, navigate) }
}

@Composable
private fun WebPublicContent(fragment: String, navigate: (String) -> Unit) {
    var online by remember { mutableStateOf(navigator.onLine) }
    DisposableEffect(Unit) {
        val removeOnline = window.onlineEvent.addHandler { online = true }
        val removeOffline = window.offlineEvent.addHandler { online = false }
        onDispose {
            removeOnline()
            removeOffline()
        }
    }
    val clientScreen = ClientScreen.entries.firstOrNull { it.name.equals(fragment, ignoreCase = true) }
    val operatorScreen = OperatorScreen.entries.firstOrNull { "Operator${it.name}".equals(fragment, ignoreCase = true) }
    val adminScreen = AdminScreen.entries.firstOrNull { "Admin${it.name}".equals(fragment, ignoreCase = true) }
    val showDemo = fragment.equals("Demo", ignoreCase = true)
    if (clientScreen != null || operatorScreen != null || adminScreen != null || showDemo) {
        App(
            showStatusBar = clientScreen != null,
            initialDemoClient = clientScreen != null,
            initialScreen = clientScreen ?: ClientScreen.Claims,
            initialOperatorScreen = operatorScreen,
            initialAdminScreen = adminScreen,
            showDemo = showDemo,
            networkAvailable = online,
        )
        return
    }

    InsuranceTheme {
        Column(Modifier.fillMaxSize()) {
            Row(
                Modifier.fillMaxWidth().background(Color.White).padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.End,
            ) {
                TextButton(onClick = { navigate("staff") }) { Text("Вход для сотрудников") }
            }
            Box(Modifier.weight(1f).fillMaxWidth()) { App(networkAvailable = online) }
        }
    }
}
