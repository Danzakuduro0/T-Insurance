package com.tinsurance.app

import android.graphics.Color
import android.net.ConnectivityManager
import android.net.Network
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.tinsurance.app.data.initSessionStorage

class MainActivity : ComponentActivity() {
    private val connectivity by lazy { getSystemService(ConnectivityManager::class.java)!! }
    private var networkAvailable by mutableStateOf(false)
    private val networkCallback = object : ConnectivityManager.NetworkCallback() {
        // При onLost синхронный запрос activeNetwork ещё может вернуть прежнюю сеть.
        override fun onLost(network: Network) = runOnUiThread { networkAvailable = false }
        override fun onAvailable(network: Network) = runOnUiThread { networkAvailable = true }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
        )
        super.onCreate(savedInstanceState)
        // До первого экрана: по сохранённой сессии приложение входит без формы.
        initSessionStorage(this)
        connectivity.registerDefaultNetworkCallback(networkCallback)
        networkAvailable = connectivity.activeNetwork != null

        setContent {
            App(networkAvailable = networkAvailable)
        }
    }

    override fun onDestroy() {
        connectivity.unregisterNetworkCallback(networkCallback)
        super.onDestroy()
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}
