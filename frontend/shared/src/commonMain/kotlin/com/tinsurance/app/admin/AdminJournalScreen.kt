package com.tinsurance.app.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tinsurance.app.operator.OperatorHeading
import com.tinsurance.app.staff.*
import com.tinsurance.app.ui.*
import tinsurance.shared.generated.resources.*

private const val EventsPerPage = 7

private enum class EventFilter(val label: String) {
    All("Все действия"), Assignment("Назначения"), Rules("Правила"), Priority("Приоритеты"),
}

private val AdminEvent.category: EventFilter
    get() = when {
        action.contains("назнач", ignoreCase = true) -> EventFilter.Assignment
        action.contains("правил", ignoreCase = true) -> EventFilter.Rules
        action.contains("приоритет", ignoreCase = true) -> EventFilter.Priority
        else -> EventFilter.All
    }

@Composable
fun AdminJournalScreen(events: List<AdminEvent>, onRules: (() -> Unit)? = null) {
    var tab by rememberSaveable { mutableIntStateOf(0) }
    var page by rememberSaveable(events.size, tab) { mutableIntStateOf(0) }
    var selected by rememberSaveable(events.size, tab, page) { mutableIntStateOf(0) }
    val groups = EventFilter.entries
    val indexed = remember(events) { events.withIndex().toList() }
    val grouped = remember(indexed) { indexed.groupBy { it.value.category } }
    val filtered = if (tab == 0) indexed else grouped[groups[tab]].orEmpty()
    val offset = page * EventsPerPage
    val items = filtered.drop(offset).take(EventsPerPage)
    val current = items.getOrNull(selected)

    StaffBody {
        OperatorHeading("Журнал действий") {
            if (onRules != null) StaffButton("Правила для ДТП", onRules, icon = Res.drawable.ic_settings)
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            StaffCard(Modifier.weight(1.83f), padding = 0.dp, spacing = 0.dp) {
                Row(
                    Modifier.fillMaxWidth().padding(start = 22.dp, end = 22.dp, top = 21.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text("Действия за сеанс", Modifier.weight(1f), style = MaterialTheme.typography.titleMedium)
                    StaffIcon(Res.drawable.ic_lock, 15.dp, ClientColors.Muted)
                    Caption("Записи нельзя изменить")
                }
                AdminFilterTabs(
                    titles = groups.map { it.label },
                    selected = tab,
                    counts = groups.map { if (it == EventFilter.All) events.size else grouped[it].orEmpty().size },
                    onSelect = { tab = it },
                )
                JournalHeader()
                if (items.isEmpty()) {
                    Column(Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Label(if (events.isEmpty()) "Действий пока нет" else "В этой категории пока нет действий")
                        Caption("Здесь появятся назначения обращений и изменения правил с автором и причиной.")
                    }
                } else {
                    Column(Modifier.selectableGroup()) {
                        items.forEachIndexed { i, entry ->
                            JournalRow(
                                event = entry.value, number = events.size - entry.index, selected = i == selected,
                                onClick = { selected = i },
                            )
                            HorizontalDivider(color = ClientColors.Line)
                        }
                    }
                    Row(
                        Modifier.fillMaxWidth().heightIn(min = 56.dp).padding(horizontal = 22.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Caption("Показано ${offset + 1}–${offset + items.size} из ${filtered.size}", Modifier.weight(1f))
                        if (page > 0) StaffButton("Назад", { page-- }, icon = Res.drawable.ic_back)
                        if (offset + items.size < filtered.size) StaffButton("Вперёд", { page++ }, icon = Res.drawable.ic_chev)
                    }
                }
            }
            StaffCard(Modifier.weight(1f), padding = 22.dp, spacing = 20.dp) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text("Детали действия", Modifier.weight(1f), style = MaterialTheme.typography.titleMedium)
                    if (current != null) Caption("№ ${events.size - current.index}")
                }
                if (current == null) {
                    Caption("Выберите запись из журнала, чтобы увидеть изменения.")
                } else {
                    JournalDetails(current.value)
                }
            }
        }
    }
}

@Composable
private fun JournalHeader() {
    Row(
        Modifier.fillMaxWidth().background(Color(0xFFF7F9FB)).heightIn(min = 44.dp)
            .padding(horizontal = 22.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Caption("№", Modifier.width(46.dp))
        Caption("Действие", Modifier.weight(2.2f))
        Caption("Объект", Modifier.weight(1f))
        Caption("Автор", Modifier.weight(1.45f))
        Spacer(Modifier.width(16.dp))
    }
    HorizontalDivider(color = ClientColors.Line)
}

@Composable
private fun JournalRow(event: AdminEvent, number: Int, selected: Boolean, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().height(IntrinsicSize.Min)
            .background(if (selected) Color(0xFFF3F8FF) else Color.Transparent)
            .selectable(selected, role = Role.RadioButton, onClick = onClick),
    ) {
        Spacer(Modifier.width(3.dp).fillMaxHeight().background(if (selected) ClientColors.Blue else Color.Transparent))
        Row(
            Modifier.weight(1f).heightIn(min = 65.dp).padding(start = 19.dp, end = 22.dp, top = 8.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Caption(number.toString(), Modifier.width(46.dp))
            Row(
                Modifier.weight(2.2f),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                JournalIcon(event, compact = true)
                Text(event.action, Modifier.weight(1f), style = MaterialTheme.typography.labelMedium)
            }
            Text(event.subject, Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
            Text(event.author, Modifier.weight(1.45f), style = MaterialTheme.typography.bodySmall)
            StaffIcon(Res.drawable.ic_chev, 16.dp, if (selected) ClientColors.Blue else ClientColors.Muted)
        }
    }
}

@Composable
private fun JournalIcon(event: AdminEvent, compact: Boolean = false) {
    val (icon, tone) = when (event.category) {
        EventFilter.Assignment -> Res.drawable.ic_team to "blue"
        EventFilter.Rules -> Res.drawable.ic_settings to "violet"
        EventFilter.Priority -> Res.drawable.ic_sort to "amber"
        EventFilter.All -> Res.drawable.ic_history to "neutral"
    }
    StaffIconBox(icon, tone, if (compact) 33.dp else 40.dp)
}

@Composable
private fun JournalDetails(event: AdminEvent) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        JournalIcon(event)
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(event.action, style = MaterialTheme.typography.labelLarge, fontSize = 15.sp)
            Caption(event.subject)
        }
    }
    HorizontalDivider(color = ClientColors.Line)
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Caption("Автор")
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            StaffAvatar(event.author)
            Label(event.author)
        }
    }
    Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
        JournalValue("Было", event.before, ClientColors.Field, ClientColors.Muted, ClientColors.Ink)
        JournalValue("Стало", event.after, ClientColors.GreenSoft, ClientColors.Green, ClientColors.Green)
    }
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Caption("Причина")
        Text(event.reason, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun JournalValue(title: String, value: String, background: Color, caption: Color, color: Color) {
    Column(
        Modifier.fillMaxWidth().background(background, RoundedCornerShape(12.dp)).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Caption(title, color = caption)
        Label(value, color = color)
    }
}
