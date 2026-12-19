package com.tinsurance.app.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.hideFromAccessibility
import androidx.compose.ui.unit.dp

@Composable
internal fun <Screen> ScreenTransition(
    screen: Screen,
    modifier: Modifier = Modifier,
    exit: ExitTransition = fadeOut(tween(150)),
    content: @Composable (Screen) -> Unit,
) {
    val offset = with(LocalDensity.current) { 8.dp.roundToPx() }
    AnimatedContent(
        targetState = screen,
        modifier = modifier.clipToBounds(),
        transitionSpec = {
            val enter = fadeIn(tween(230)) + slideInVertically(tween(230)) { offset }
            (enter togetherWith exit).using(null)
        },
        label = "Screen",
    ) { displayedScreen ->
        val interaction = if (displayedScreen == screen) {
            Modifier
        } else {
            Modifier.clearAndSetSemantics { hideFromAccessibility() }
                .pointerInput(Unit) {
                    awaitPointerEventScope {
                        while (true) {
                            awaitPointerEvent(PointerEventPass.Initial).changes.forEach { it.consume() }
                        }
                    }
                }
        }
        Box(Modifier.fillMaxSize().then(interaction)) {
            content(displayedScreen)
        }
    }
}
