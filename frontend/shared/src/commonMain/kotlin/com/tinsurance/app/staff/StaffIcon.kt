package com.tinsurance.app.staff

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.tinsurance.app.ui.ClientColors
import com.tinsurance.app.ui.ClientIcon
import org.jetbrains.compose.resources.DrawableResource

@Composable
internal fun StaffIcon(
    image: DrawableResource,
    size: Dp = 20.dp,
    color: Color = ClientColors.Ink,
    description: String? = null,
) {
    ClientIcon(image, size, color, description = description)
}
