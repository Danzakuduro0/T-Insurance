package com.tinsurance.app.admin

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.tinsurance.app.staff.StaffBrand
import com.tinsurance.app.ui.Caption
import com.tinsurance.app.ui.ClientColors

@Composable
internal fun AdminBrand() = StaffBrand()

@Composable
internal fun AdminTableRow(
    values: List<String>,
    widths: List<Float>,
    modifier: Modifier = Modifier,
    header: Boolean = false,
    height: Dp = if (header) 32.dp else 64.dp,
) {
    Row(modifier.fillMaxWidth().heightIn(min = height), verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        values.zip(widths).forEach { (value, width) ->
            Caption(value, Modifier.weight(width), if (header) ClientColors.Muted else ClientColors.Ink)
        }
    }
}
