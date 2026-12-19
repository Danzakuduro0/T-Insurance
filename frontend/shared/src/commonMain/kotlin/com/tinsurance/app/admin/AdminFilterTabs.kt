package com.tinsurance.app.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tinsurance.app.staff.StaffIcon
import com.tinsurance.app.ui.ClientColors
import org.jetbrains.compose.resources.DrawableResource

@Composable
internal fun AdminFilterTabs(
    titles: List<String>,
    selected: Int,
    onSelect: (Int) -> Unit,
    icons: List<DrawableResource> = emptyList(),
    counts: List<Int> = emptyList(),
) {
    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.BottomStart) {
        HorizontalDivider(color = ClientColors.Line)
        Row(
            Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())
                .selectableGroup().padding(horizontal = 22.dp),
            horizontalArrangement = Arrangement.spacedBy(if (counts.isEmpty()) 28.dp else 18.dp),
        ) {
            titles.forEachIndexed { index, title ->
                val active = index == selected
                val color = if (active) ClientColors.Blue else ClientColors.Muted
                Column(
                    Modifier.width(IntrinsicSize.Max).selectable(active, role = Role.Tab) { onSelect(index) }
                ) {
                    Row(
                        Modifier.heightIn(min = 54.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(7.dp),
                    ) {
                        icons.getOrNull(index)?.let { StaffIcon(it, 17.dp, color) }
                        Text(
                            title,
                            color = color,
                            style = MaterialTheme.typography.labelLarge,
                            fontSize = if (counts.isEmpty()) 14.sp else 13.sp,
                        )
                        counts.getOrNull(index)?.let { count ->
                            Text(
                                count.toString(),
                                Modifier.background(if (active) ClientColors.BlueSoft else ClientColors.Field, RoundedCornerShape(7.dp))
                                    .padding(horizontal = 7.dp, vertical = 3.dp),
                                color = color,
                                style = MaterialTheme.typography.labelLarge,
                                fontSize = 12.sp,
                                lineHeight = 16.sp,
                            )
                        }
                    }
                    Spacer(
                        Modifier.fillMaxWidth().height(3.dp)
                            .background(if (active) color else Color.Transparent, RoundedCornerShape(2.dp))
                    )
                }
            }
        }
    }
}
