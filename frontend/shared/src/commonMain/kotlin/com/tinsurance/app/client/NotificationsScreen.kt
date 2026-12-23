package com.tinsurance.app.client

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tinsurance.app.ui.*
import ru.tinsurance.api.mobile.NotificationDto
import tinsurance.shared.generated.resources.*

/** Тип уведомления с backend: запрос материалов — отдельный цвет и иконка. */
private const val DocumentsRequired = "DOCUMENTS_REQUIRED"

@Composable
fun NotificationsScreen(
    state: NotificationsState,
    claimNumbers: Map<Long, String>,
    onReadAll: () -> Unit,
    onOpen: (NotificationDto) -> Unit,
    onMore: () -> Unit,
    onRetry: () -> Unit,
) {
    ScreenBody {
        Column {
            ClientTitle("Уведомления")
            if (state.items.any { it.readAt == null }) {
                ReadAllButton(onReadAll)
            } else if (state.items.isNotEmpty()) {
                Caption("Все уведомления прочитаны", Modifier.padding(top = 12.dp))
            }
        }
        if (state.items.isEmpty()) {
            when {
                state.error != null -> {
                    Notice(state.error)
                    TextLink("Повторить", onRetry)
                }
                state.loading -> Caption("Загружаем уведомления…")
                else -> Caption("Уведомлений пока нет. Здесь появятся новости по вашим обращениям.")
            }
            return@ScreenBody
        }
        // Сервер отдаёт страницы по id. Группируем загруженные уведомления по местной дате.
        val days = remember(state.items) {
            state.items.sortedByDescending { it.createdAt }.groupBy { formatDate(it.createdAt) }
        }
        for ((day, items) in days) {
            Text(
                text = day,
                modifier = Modifier.padding(top = 12.dp).semantics { heading() },
                style = MaterialTheme.typography.labelLarge,
                fontSize = 17.sp,
                lineHeight = 22.sp,
                letterSpacing = (-0.4).sp,
            )
            for (item in items) {
                key(item.id) {
                    NotificationCard(item, item.claimId?.let(claimNumbers::get)) { onOpen(item) }
                }
            }
        }
        if (state.error != null) Notice(state.error)
        when {
            state.loadingMore -> Caption("Загружаем ещё…")
            state.nextBeforeId != null -> TextLink("Показать ещё", onMore, centered = true)
        }
    }
}

@Composable
private fun ReadAllButton(onClick: () -> Unit) {
    Row(
        Modifier.padding(top = 6.dp)
            .fillMaxWidth()
            .heightIn(min = MinTouchTarget)
            .clip(RoundedCornerShape(8.dp))
            .clickable(role = Role.Button, onClick = onClick),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        ClientIcon(Res.drawable.ic_read, 21.dp, ClientColors.Blue)
        Text(
            "Прочитать все",
            style = MaterialTheme.typography.labelLarge,
            fontSize = 14.sp,
            color = ClientColors.Blue,
        )
    }
}

private enum class NotificationColors(val background: Color, val accent: Color, val iconBackground: Color) {
    Read(Color.White, ClientColors.Muted, ClientColors.Field),
    Request(Color(0xFFFFF6E5), ClientColors.Amber, Color(0xFFFFEBC3)),
    Update(Color(0xFFEDF4FF), ClientColors.Blue, Color(0xFFD8E9FF)),
}

@Composable
private fun NotificationCard(item: NotificationDto, claimNumber: String?, onClick: () -> Unit) {
    val request = item.type == DocumentsRequired
    val unread = item.readAt == null
    val body = item.body.takeIf { it.isNotBlank() && it != item.title }
    val colors =
        when {
            !unread -> NotificationColors.Read
            request -> NotificationColors.Request
            else -> NotificationColors.Update
        }
    ClientCard(
        modifier = Modifier.semantics { stateDescription = if (unread) "Не прочитано" else "Прочитано" },
        background = colors.background,
        border = if (unread) null else ClientColors.Line,
        padding = 15.dp,
        onClick = onClick,
    ) {
        Row(
            Modifier.fillMaxWidth().heightIn(min = if (body == null) 66.dp else 89.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Box(
                Modifier.size(42.dp).background(colors.iconBackground, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                ClientIcon(if (request) Res.drawable.ic_alert else Res.drawable.ic_file, 21.dp, colors.accent)
            }
            Column(Modifier.weight(1f).padding(top = 4.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Label(item.title, Modifier.weight(1f))
                    Text(
                        text = formatDateTime(item.createdAt).substringAfter(", "),
                        style = MaterialTheme.typography.bodySmall,
                        fontSize = 12.sp,
                        color = ClientColors.Muted,
                    )
                }
                if (claimNumber != null || unread) {
                    Row(
                        Modifier.fillMaxWidth().padding(top = 4.dp).heightIn(min = 18.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        if (claimNumber != null) Caption(claimNumber, Modifier.weight(1f))
                        else Spacer(Modifier.weight(1f))
                        if (unread) Box(Modifier.size(7.dp).background(colors.accent, CircleShape))
                    }
                }
                if (body != null) {
                    Text(body, Modifier.padding(top = 10.dp), style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}
