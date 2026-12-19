package com.tinsurance.app.client

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tinsurance.app.ui.*
import kotlin.time.ExperimentalTime
import kotlin.time.Instant
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.contentOrNull
import org.jetbrains.compose.resources.DrawableResource
import ru.tinsurance.api.ClaimStatus
import ru.tinsurance.api.PolicyDto
import ru.tinsurance.api.mobile.ClaimListItem
import tinsurance.shared.generated.resources.*

@Composable
fun ClaimsScreen(
    state: ClaimsState,
    policy: PolicyDto?,
    tab: Int,
    onTab: (Int) -> Unit,
    onNew: () -> Unit,
    onOpen: (ClaimListItem) -> Unit,
    onPolicies: () -> Unit,
    onRetry: () -> Unit,
    onResumeLocal: (() -> Unit)? = null,
) {
    ScreenBody {
        ClientTitle("Обращения")
        ClientButton("Сообщить о случае", onNew, icon = Res.drawable.ic_plus)
        if (onResumeLocal != null) TextLink("Продолжить черновик с этого устройства", onResumeLocal)
        if (policy != null) {
            ClaimShortcut(
                icon = Res.drawable.ic_car,
                title = "${policy.carName} · ${productName(policy.product)}",
                subtitle = "${policy.policyNumber} · до ${formatDate(policy.validTo, withYear = true)}",
                onClick = onPolicies,
            )
        }

        val active = state.active
        val drafts = state.drafts
        Box(Modifier.padding(top = 8.dp, bottom = 4.dp)) {
            SegmentedTabs(
                listOf("Активные ${active.size}", "Черновики ${drafts.size}", "Завершённые"),
                tab,
                onSelect = onTab,
            )
        }
        val shown =
            when (tab) {
                0 -> active
                1 -> drafts
                else -> state.completed
            }
        when {
            state.error != null -> {
                Notice(state.error)
                TextLink("Повторить", onRetry)
            }
            state.loading && state.claims.isEmpty() -> Caption("Загружаем обращения…")
            shown.isEmpty() ->
                Caption(
                    when (tab) {
                        0 -> "Активных обращений нет"
                        1 -> "Черновиков нет"
                        else -> "Завершённых обращений пока нет"
                    }
                )
        }
        for (claim in shown) {
            key(claim.id) {
                if (claim.status == ClaimStatus.DRAFT) {
                    ClaimShortcut(
                        icon = Res.drawable.ic_file,
                        title = "Черновик № ${claim.claimNumber}",
                        subtitle = "Продолжить заполнение",
                        onClick = { onOpen(claim) },
                    )
                } else {
                    ClaimCard(claim) { onOpen(claim) }
                }
            }
        }
    }
}

@Composable
private fun ClaimShortcut(icon: DrawableResource, title: String, subtitle: String, onClick: () -> Unit) {
    ClientCard(background = ClientColors.Field, border = null, padding = 14.dp, onClick = onClick) {
        Row(
            Modifier.fillMaxWidth().heightIn(min = 50.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                Modifier.size(44.dp).background(Color.White, RoundedCornerShape(13.dp)),
                contentAlignment = Alignment.Center,
            ) {
                ClientIcon(icon, 26.dp)
            }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Label(title)
                Caption(subtitle)
            }
            ClientIcon(Res.drawable.ic_chev, 18.dp, ClientColors.Muted)
        }
    }
}

@Composable
private fun ClaimCard(claim: ClaimListItem, onClick: () -> Unit) {
    ClientCard(padding = 0.dp, spacing = 0.dp, onClick = onClick) {
        Column(Modifier.fillMaxWidth().padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Caption(
                    "№ ${claim.claimNumber}  ·  ${formatDate(claim.eventAt ?: claim.createdAt)}",
                    Modifier.weight(1f),
                )
                ClientIcon(Res.drawable.ic_chev, 18.dp, ClientColors.Muted)
            }
            Text(
                text = claim.eventTypeName ?: "Тип события не указан",
                modifier = Modifier.padding(top = 6.dp, bottom = 10.dp),
                style = MaterialTheme.typography.labelLarge,
                fontSize = 17.sp,
                lineHeight = 22.sp,
                letterSpacing = (-0.4).sp,
            )
            ClaimStatusPill(claim)
            if (!claim.actionRequired && !claim.isFinal) {
                claim.actionMessage?.let { Caption(it, Modifier.padding(top = 8.dp)) }
            }
        }
        if (claim.actionRequired || claim.isFinal) {
            HorizontalDivider(Modifier.padding(horizontal = 16.dp), color = ClientColors.Line)
            Row(
                Modifier.fillMaxWidth().heightIn(min = 50.dp).padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                val icon = if (claim.actionRequired) Res.drawable.ic_clip else Res.drawable.ic_file
                ClientIcon(icon, 19.dp, ClientColors.Blue)
                Text(
                    text = if (claim.actionRequired) claim.actionMessage ?: "Добавить материалы" else "Открыть сводку",
                    style = MaterialTheme.typography.labelLarge,
                    fontSize = 14.sp,
                    color = ClientColors.Blue,
                )
            }
        }
    }
}

@Composable
private fun ClaimStatusPill(claim: ClaimListItem) {
    val (background, color) = statusColors(claim.status)
    Row(
        Modifier.background(background, RoundedCornerShape(16.dp))
            .heightIn(min = 31.dp)
            .padding(horizontal = 11.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        ClientIcon(statusIcon(claim.status), 16.dp, color)
        Text(
            claim.statusTitle,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.SemiBold,
            color = color,
        )
    }
}

internal fun statusIcon(status: ClaimStatus): DrawableResource =
    when (status) {
        ClaimStatus.NEEDS_INFO, ClaimStatus.CANCELLED -> Res.drawable.ic_alert
        ClaimStatus.COMPLETED -> Res.drawable.ic_check
        else -> Res.drawable.ic_clock
    }

fun statusColors(status: ClaimStatus): Pair<Color, Color> =
    when (status) {
        ClaimStatus.NEEDS_INFO -> ClientColors.AmberSoft to ClientColors.Amber
        ClaimStatus.COMPLETED -> ClientColors.GreenSoft to ClientColors.Green
        ClaimStatus.CANCELLED -> ClientColors.RedSoft to ClientColors.Red
        ClaimStatus.DRAFT -> ClientColors.Field to ClientColors.Muted
        else -> ClientColors.BlueSoft to ClientColors.Blue
    }

fun productName(code: String) =
    when (code) {
        "KASKO" -> "КАСКО"
        "OSAGO" -> "ОСАГО"
        else -> code
    }

val PolicyDto.carName: String
    get() {
        fun field(key: String) = (insuredObject[key] as? JsonPrimitive)?.contentOrNull
        return listOfNotNull(field("make"), field("model")).joinToString(" ").ifBlank { "Автомобиль" }
    }

private val monthsGenitive =
    listOf(
        "января", "февраля", "марта", "апреля", "мая", "июня",
        "июля", "августа", "сентября", "октября", "ноября", "декабря",
    )

/**
 * Момент времени с сервера в поясе устройства. Сервер присылает ISO в своём поясе (часто UTC:
 * «…T07:20Z»), а клиенту нужно его местное время. Только дата («2026-12-31») — null.
 */
@OptIn(ExperimentalTime::class)
fun localDateTimeOf(iso: String, zone: TimeZone = TimeZone.currentSystemDefault()): LocalDateTime? =
    if (iso.length <= 10) null
    else runCatching { Instant.parse(iso).toLocalDateTime(zone) }.getOrNull()

/** "2026-10-17T11:35:00Z" или "2026-12-31" → "17 октября" / "31 декабря 2026" (в поясе устройства). */
fun formatDate(
    iso: String,
    withYear: Boolean = false,
    zone: TimeZone = TimeZone.currentSystemDefault(),
): String {
    val local = localDateTimeOf(iso, zone)
    val parts = iso.take(10).split('-')
    val year = local?.year ?: parts.getOrNull(0)?.toIntOrNull()
    val month = local?.let { it.month.ordinal + 1 } ?: parts.getOrNull(1)?.toIntOrNull()
    val day = local?.day ?: parts.getOrNull(2)?.toIntOrNull()
    if (year == null || month == null || month !in 1..12 || day == null) return iso
    val text = "$day ${monthsGenitive[month - 1]}"
    return if (withYear) "$text $year" else text
}

/** "2026-10-17T11:35:00Z" → "17 октября, 18:35" для устройства в UTC+7. */
fun formatDateTime(iso: String, zone: TimeZone = TimeZone.currentSystemDefault()): String {
    val local = localDateTimeOf(iso, zone) ?: return formatDate(iso, zone = zone)
    val time = "${local.hour.toString().padStart(2, '0')}:${local.minute.toString().padStart(2, '0')}"
    return "${formatDate(iso, zone = zone)}, $time"
}
