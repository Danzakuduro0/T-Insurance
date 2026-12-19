package com.tinsurance.app.operator

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.tinsurance.app.client.productName
import com.tinsurance.app.staff.StaffButton
import com.tinsurance.app.staff.StaffIcon
import com.tinsurance.app.ui.Caption
import com.tinsurance.app.ui.ClientColors
import org.jetbrains.compose.resources.DrawableResource
import ru.tinsurance.api.operator.ClaimCard
import tinsurance.shared.generated.resources.*

internal enum class CaseTab(val title: String) {
    Overview("Обзор"), Files("Материалы"), Analysis("Анализ фото"), History("История")
}

// При входе на вкладку «Материалы» ни один файл ещё не выбран.
internal const val NoFileSelected = -1
internal const val DemoPhotoCount = 4
internal val ClaimCard?.materialCount get() = this?.files?.size ?: DemoPhotoCount + 1
internal val ClaimCard?.firstPhoto get() = this?.files?.indexOfFirst { it.file.isPhoto } ?: 0

@Composable
internal fun OperatorCaseHeader(
    claim: OperatorClaim,
    card: ClaimCard?,
    tab: CaseTab,
    onQueue: (() -> Unit)? = null,
    onBack: (() -> Unit)? = null,
    onMaterials: ((Int) -> Unit)? = null,
    onHistory: (() -> Unit)? = null,
    onRequest: (() -> Unit)? = null,
    onComplete: (() -> Unit)? = null,
    actionPending: Boolean = false,
) {
    val type = if (card == null) "ДТП" else card.eventTypeName ?: "Обращение"
    val vehicle = if (card == null) claim.car.removeSuffix(" 2019") else claim.car
    val policy = if (card == null) "КАСКО ${claim.policy}"
        else card.policy?.let { "${productName(it.product)} ${it.policyNumber}" }
    val photo = card.firstPhoto
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        if (onQueue != null) CaseLink("Очередь обращений", onQueue, leading = Res.drawable.ic_left)
        else if (onBack != null) CaseLink("К карточке", onBack, leading = Res.drawable.ic_left)
        Row(
            Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text(
                        if (vehicle == "—") type else "$type · $vehicle",
                        Modifier.weight(1f, fill = false).semantics { heading() },
                        style = MaterialTheme.typography.headlineSmall,
                    )
                    OperatorBadge(claim.status, tone = statusTone(claim.status))
                }
                Caption(listOfNotNull("Обращение № ${claim.number}", policy).joinToString("   ·   "))
            }
            if (card != null || claim.editable) {
                if (onRequest != null) StaffButton(
                    "Запросить материалы", onRequest, enabled = !actionPending, icon = Res.drawable.ic_clip,
                )
                if (onComplete != null) StaffButton(
                    "Завершить обработку", onComplete, primary = true, enabled = !actionPending, icon = Res.drawable.ic_check,
                )
            }
        }
        Box(Modifier.fillMaxWidth()) {
            Box(Modifier.fillMaxWidth().height(1.dp).align(Alignment.BottomCenter).background(ClientColors.Line))
            Row(Modifier.selectableGroup(), horizontalArrangement = Arrangement.spacedBy(28.dp)) {
                for (page in CaseTab.entries) {
                    val open: (() -> Unit)? = when (page) {
                        CaseTab.Overview -> onBack
                        CaseTab.Files -> onMaterials?.let { show -> { show(NoFileSelected) } }
                        CaseTab.Analysis -> if (photo < 0) null else onMaterials?.let { show -> { show(photo) } }
                        CaseTab.History -> onHistory
                    }
                    val current = page == tab
                    if (open == null && !current) continue
                    val active = current && page != CaseTab.Files
                    Box(
                        Modifier.height(48.dp).selectable(
                            selected = current, role = Role.Tab, onClick = { if (!active) open?.invoke() },
                        ),
                        contentAlignment = Alignment.Center,
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                page.title, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold,
                                color = if (current) ClientColors.Blue else ClientColors.Muted,
                            )
                            if (page == CaseTab.Files) MaterialCount(card.materialCount, current)
                        }
                        if (current) Box(Modifier.matchParentSize().wrapContentHeight(Alignment.Bottom)) {
                            Box(Modifier.fillMaxWidth().height(3.dp).background(ClientColors.Blue, RoundedCornerShape(3.dp)))
                        }
                    }
                }
            }
        }
    }
}

@Composable
internal fun MaterialCount(count: Int, active: Boolean = false) {
    Caption(
        count.toString(),
        Modifier.background(if (active) ClientColors.BlueSoft else ClientColors.Field, RoundedCornerShape(7.dp))
            .padding(horizontal = 7.dp, vertical = 2.dp),
        if (active) ClientColors.Blue else ClientColors.Muted,
    )
}

@Composable
internal fun CaseLink(
    text: String,
    onClick: () -> Unit,
    leading: DrawableResource? = null,
    trailing: DrawableResource? = null,
) {
    Row(
        Modifier.heightIn(min = 24.dp).clip(RoundedCornerShape(5.dp)).clickable(role = Role.Button, onClick = onClick),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        if (leading != null) StaffIcon(leading, 17.dp, ClientColors.Blue)
        Text(text, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold, color = ClientColors.Blue)
        if (trailing != null) StaffIcon(trailing, 17.dp, ClientColors.Blue)
    }
}
