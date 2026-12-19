package com.tinsurance.app.client

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tinsurance.app.ui.*
import org.jetbrains.compose.resources.DrawableResource
import tinsurance.shared.generated.resources.*

@Composable
internal fun ContractStep(draftNotice: String?, content: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.fillMaxSize()) {
        ScreenBody(Modifier.weight(1f), spacing = 13.dp) {
            ClientTitle("Что случилось?")
            content()
        }
        if (draftNotice != null) {
            Row(
                Modifier.align(Alignment.CenterHorizontally).padding(horizontal = 20.dp, vertical = 2.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                ClientIcon(Res.drawable.ic_check, 17.dp, ClientColors.Green)
                Caption(draftNotice)
            }
        }
    }
}

@Composable
internal fun ContractHeading() {
    Text(
        "Выберите договор",
        modifier = Modifier.padding(top = 12.dp),
        style = MaterialTheme.typography.titleMedium,
        fontSize = 20.sp,
    )
}

@Composable
internal fun ContractOption(
    image: DrawableResource,
    title: String,
    subtitle: String,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
    onSelect: (() -> Unit)? = null,
) {
    val option =
        if (onSelect == null) Modifier.semantics { selected = isSelected }
        else Modifier.selectable(isSelected, role = Role.RadioButton, onClick = onSelect)
    val narrow = LocalWindowWidth.current == WindowWidth.Medium
    ClientCard(
        modifier = modifier,
        border = if (isSelected) Color(0xFFF0C91D) else ClientColors.Line,
        borderWidth = if (isSelected) 1.7.dp else 1.dp,
        padding = 0.dp,
    ) {
        Row(
            Modifier.fillMaxSize().heightIn(min = 87.dp).then(option).padding(if (narrow) 10.dp else 15.dp),
            horizontalArrangement = Arrangement.spacedBy(if (narrow) 8.dp else 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            val tile = if (isSelected) Color(0xFFFFF5C9) else ClientColors.Field
            Box(
                Modifier.size(if (narrow) 32.dp else 44.dp).background(tile, RoundedCornerShape(13.dp)),
                contentAlignment = Alignment.Center,
            ) {
                ClientIcon(image, if (narrow) 20.dp else 23.dp)
            }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(title, style = MaterialTheme.typography.labelLarge, fontSize = 16.sp)
                if (subtitle.isNotBlank()) Caption(subtitle)
            }
            if (isSelected) {
                Box(
                    Modifier.size(22.dp).background(ClientColors.Yellow, CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    ClientIcon(Res.drawable.ic_check, 16.dp)
                }
            } else {
                ClientIcon(Res.drawable.ic_chev, 19.dp, ClientColors.Muted)
            }
        }
    }
}
