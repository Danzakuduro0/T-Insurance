package com.tinsurance.app

import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import com.tinsurance.app.client.LoginState
import com.tinsurance.app.demo.DemoRole

/** Платформа может заменить только точки входа, сохранив общую логику сессий и деморежима. */
internal class EntryScreens(
    val login: @Composable (LoginState, (String, String) -> Unit) -> Unit,
    val demo: @Composable (onBack: () -> Unit, onOpen: (DemoRole) -> Unit) -> Unit,
    val clientHeader: @Composable () -> Unit,
    val exitDemo: (() -> Unit)?,
)

internal val LocalEntryScreens = staticCompositionLocalOf<EntryScreens?> { null }
