package com.tinsurance.app.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.tinsurance.app.operator.*
import com.tinsurance.app.staff.*
import com.tinsurance.app.ui.Caption
import com.tinsurance.app.ui.ClientColors
import com.tinsurance.app.ui.InsuranceField
import ru.tinsurance.api.Page
import ru.tinsurance.api.operator.QueueItem
import tinsurance.shared.generated.resources.*

@Composable
fun AdminTeamScreen(
    state: AdminState,
    initialSelection: List<String>,
    onQueue: () -> Unit,
    onAssigned: () -> Unit,
) {
    var selected by rememberSaveable(initialSelection) { mutableStateOf(initialSelection) }
    var requested by rememberSaveable(initialSelection) { mutableStateOf(initialSelection) }
    var operatorName by rememberSaveable { mutableStateOf("Мария Орлова") }
    var priority by rememberSaveable { mutableStateOf(KeepPriority) }
    var reason by rememberSaveable { mutableStateOf("Перераспределение очереди при высокой нагрузке.") }
    var error by remember { mutableStateOf<String?>(null) }
    val candidates = state.claims.filter { !it.completed && (it.operator == null || it.number in requested) }
    val members = state.operators.map { it.workload() }
    val target = members.find { it.key == operatorName }
    val chosen = candidates.filter { it.number in selected }
    val warning = when {
        selected.isEmpty() -> "Выберите обращение."
        target == null -> "Выберите исполнителя."
        !target.onShift -> "Этот оператор сейчас недоступен."
        chosen.any { it.operator == operatorName } -> "Одно из обращений уже назначено этому оператору."
        chosen.size > target.free -> "Недостаточно свободных мест."
        else -> null
    }
    fun choose(name: String) {
        operatorName = name
        error = null
    }
    StaffBody {
        TeamHeading(members, onQueue)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            TeamTable(members, operatorName, ::choose, Modifier.weight(1.63f))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                StaffCard(spacing = 6.dp) {
                    SectionTitle(if (candidates.any { it.operator != null }) "К назначению" else "Без исполнителя") {
                        DashboardLink("Все в очереди", onQueue)
                    }
                    if (candidates.isEmpty()) Caption("Все обращения уже распределены")
                    candidates.forEach { claim ->
                        Candidate(claim.number, claim.client, claim.operator ?: claim.waiting, claim.number in selected) {
                            selected = if (it) selected + claim.number else selected - claim.number
                            error = null
                        }
                    }
                }
                StaffCard {
                    AssignmentHeading(selected.size)
                    Assignee(members, operatorName, ::choose)
                    OperatorSelect(priority, KeepPriority, listOf(KeepPriority, "Обычный", "Повышенный", "Высокий"),
                        { priority = it; error = null }, allowAll = false, label = "Приоритет", height = 42.dp)
                    AssignmentReason(reason, { reason = it; error = null }, warning)
                    error?.let { Caption(it, color = ClientColors.Red) }
                    AssignmentButtons(selected.size, chosen.any { it.operator != null }, enabled = warning == null && reason.isNotBlank(),
                        onCancel = {
                            selected = emptyList()
                            priority = KeepPriority
                            reason = ""
                            choose("Мария Орлова")
                        }, onSubmit = {
                            error = state.reassign(selected, operatorName, priority, reason)
                            if (error == null) {
                                selected = emptyList()
                                requested = emptyList()
                                onAssigned()
                            }
                        })
                }
            }
        }
    }
}

@Composable
internal fun AdminTeamScreen(
    state: AdminViewState,
    onRefreshOperators: () -> Unit,
    onRefreshCandidates: () -> Unit,
    onCandidatesPage: (Long) -> Unit,
    onSelect: (QueueItem, Boolean) -> Unit,
    onClear: () -> Unit,
    onAssign: (Long, String) -> Unit,
    onQueue: () -> Unit,
) {
    var operatorId by rememberSaveable { mutableStateOf<Long?>(null) }
    var reason by rememberSaveable { mutableStateOf("") }
    val operators = (state.operators as? OperatorLoad.Ready)?.value
    val directionNames = state.directionNames
    val members = operators.orEmpty().map { it.workload(directionNames) }
    val target = members.find { it.key == operatorId }
    val sameAssignee = target != null && state.selected.any { it.assignedOperatorId == target.key }
    val canAssign = target != null && state.selected.isNotEmpty() && reason.isNotBlank() && !sameAssignee
    // Администратор вправе назначать вручную сверх лимита автоматического распределения.
    val warning = when {
        sameAssignee -> "Одно из обращений уже назначено этому оператору."
        target == null || state.selected.isEmpty() -> null
        !target.onShift -> "Сейчас оператор не принимает обращения автоматически."
        target.free < state.selected.size -> "После назначения нагрузка превысит лимит оператора."
        else -> null
    }
    val completed = !state.assigning && state.assignedCount > 0 && state.assignmentError == null
    LaunchedEffect(completed) {
        if (completed) {
            operatorId = null
            reason = ""
        }
    }
    StaffBody {
        TeamHeading(members.takeIf { operators != null }, onQueue, onRefreshOperators,
            refreshEnabled = !state.assigning && state.operators != OperatorLoad.Loading)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            if (operators == null) {
                StaffCard(Modifier.weight(1.63f)) {
                    AdminLoadMessage(state.operators, "Загружаем список операторов…", onRefreshOperators)
                }
            } else {
                TeamTable(members, operatorId, { operatorId = it }, Modifier.weight(1.63f), enabled = !state.assigning)
            }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                AdminTeamCandidates(state.candidatePage, state.selected, state.assigning, onSelect,
                    onRefreshCandidates, onCandidatesPage, onQueue)
                StaffCard {
                    AssignmentHeading(state.selected.size)
                    Assignee(members, operatorId, { operatorId = it }, enabled = !state.assigning)
                    AssignmentReason(reason, { reason = it }, warning, readOnly = state.assigning)
                    if (!state.assigning) {
                        if (state.assignedCount > 0) Caption("Назначено · ${state.assignedCount}", color = ClientColors.Green)
                        state.assignmentError?.let { Caption(it, color = ClientColors.Red) }
                    }
                    AssignmentButtons(state.selected.size, state.selected.any { it.assignedOperatorId != null },
                        enabled = canAssign, assigning = state.assigning, onCancel = {
                            onClear()
                            operatorId = null
                            reason = ""
                        }, onSubmit = { target?.let { onAssign(it.key, reason) } })
                }
            }
        }
    }
}

@Composable
private fun TeamHeading(
    members: List<MemberLoad<*>>?,
    onQueue: () -> Unit,
    onRefresh: (() -> Unit)? = null,
    refreshEnabled: Boolean = true,
) {
    val summary = members?.let { team ->
        val noun = when {
            team.size % 100 in 11..14 -> "операторов"
            team.size % 10 == 1 -> "оператор"
            team.size % 10 in 2..4 -> "оператора"
            else -> "операторов"
        }
        "${team.size} $noun · ${team.count { it.onShift }} на смене"
    }
    OperatorHeading("Команда и распределение", summary) {
        if (onRefresh != null) StaffButton("Обновить список", onRefresh, icon = Res.drawable.ic_refresh, enabled = refreshEnabled)
        StaffButton("К очереди", onQueue, icon = Res.drawable.ic_queue)
    }
}

@Composable
private fun SectionTitle(title: String, action: @Composable () -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Box(Modifier.weight(1f)) { OperatorTitle(title) }
        action()
    }
}

@Composable
private fun <K> TeamTable(
    members: List<MemberLoad<K>>,
    selected: K?,
    onSelect: (K) -> Unit,
    modifier: Modifier,
    enabled: Boolean = true,
) {
    val hasQueue = members.any { it.queued != null }
    StaffCard(modifier, padding = 0.dp, spacing = 0.dp) {
        Box(Modifier.padding(20.dp)) {
            SectionTitle("Список операторов") { Caption("${members.sumOf { it.free }.places()} свободно") }
        }
        if (members.isEmpty()) {
            Caption("Активных операторов пока нет", Modifier.padding(start = 20.dp, bottom = 20.dp))
            return@StaffCard
        }
        val cells = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)
        val spacing = Arrangement.spacedBy(10.dp)
        Row(Modifier.background(Color(0xFFF7F9FB)).heightIn(min = 44.dp).then(cells),
            horizontalArrangement = spacing, verticalAlignment = Alignment.CenterVertically) {
            TeamHeader("Оператор", Modifier.weight(1.6f))
            TeamHeader("Статус", Modifier.width(110.dp))
            TeamHeader("Направление", Modifier.weight(1f))
            TeamHeader("В работе", Modifier.width(80.dp))
            if (hasQueue) TeamHeader("Очередь", Modifier.width(62.dp))
        }
        Column(Modifier.selectableGroup()) {
            members.forEach { member ->
                OperatorRule()
                val checked = member.key == selected
                Row(
                    Modifier.background(if (checked) Color(0xFFF0F6FF) else Color.Transparent)
                        .selectable(checked, enabled = enabled, role = Role.RadioButton, onClick = { onSelect(member.key) })
                        .heightIn(min = 82.dp).then(cells),
                    horizontalArrangement = spacing, verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(Modifier.weight(1.6f), horizontalArrangement = Arrangement.spacedBy(9.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        StaffAvatar(member.name)
                        Text(member.name, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                    }
                    Box(Modifier.width(110.dp)) { StaffPill(member.statusLabel, member.statusTone) }
                    Caption(member.directions, Modifier.weight(1f), ClientColors.Ink)
                    Column(Modifier.width(80.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("${member.active} / ${member.capacity}", style = MaterialTheme.typography.labelMedium)
                        WorkloadBar(member)
                    }
                    if (hasQueue) Box(Modifier.width(62.dp), contentAlignment = Alignment.Center) {
                        Caption(member.queued?.takeIf { it > 0 }?.toString() ?: "—", color = ClientColors.Ink)
                    }
                }
            }
        }
        OperatorRule()
        Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(9.dp)) {
            StaffIcon(Res.drawable.ic_info, 17.dp, ClientColors.Muted)
            Caption("Выберите сотрудника в таблице, чтобы назначить ему обращения.")
        }
    }
}

@Composable
private fun TeamHeader(label: String, modifier: Modifier) {
    Text(label, modifier, style = MaterialTheme.typography.labelSmall, color = ClientColors.Muted)
}

@Composable
private fun AdminTeamCandidates(
    result: OperatorLoad<Page<QueueItem>>,
    selection: List<QueueItem>,
    assigning: Boolean,
    onSelect: (QueueItem, Boolean) -> Unit,
    onRefresh: () -> Unit,
    onPage: (Long) -> Unit,
    onQueue: () -> Unit,
) {
    val page = (result as? OperatorLoad.Ready)?.value
    val items = page?.items.orEmpty()
    val pageIds = items.map { it.id }.toSet()
    val candidates = (selection.filterNot { it.id in pageIds } + items).filter { it.canAssign }
    val selectedIds = selection.map { it.id }.toSet()
    StaffCard(spacing = 8.dp) {
        SectionTitle("К назначению") { DashboardLink("Все в очереди", onQueue) }
        Column(Modifier.heightIn(max = 212.dp).verticalScroll(rememberScrollState())) {
            candidates.forEach { claim ->
                Candidate(claim.claimNumber, claim.clientName, claim.assignedOperatorName, claim.id in selectedIds,
                    enabled = !assigning) { checked -> onSelect(claim, checked) }
            }
        }
        if (page == null) {
            AdminLoadMessage(result, "Загружаем нераспределённые обращения…", onRefresh)
        } else {
            if (candidates.isEmpty()) Caption("В очереди пока нет нераспределённых обращений")
            if (page.total > page.limit) {
                AdminQueuePagination(page, { onPage((page.offset - page.limit).coerceAtLeast(0)) },
                    { onPage(page.offset + page.limit) })
            }
        }
    }
}

@Composable
private fun Candidate(
    number: String,
    client: String,
    detail: String?,
    checked: Boolean,
    enabled: Boolean = true,
    onCheck: (Boolean) -> Unit,
) {
    Row(Modifier.fillMaxWidth().toggleable(checked, enabled = enabled, role = Role.Checkbox, onValueChange = onCheck)
        .heightIn(min = 34.dp), horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically) {
        val shape = RoundedCornerShape(5.dp)
        Box(Modifier.size(18.dp).background(if (checked) ClientColors.Blue else Color.White, shape)
            .border(1.dp, if (checked) ClientColors.Blue else ClientColors.Line, shape),
            contentAlignment = Alignment.Center) {
            if (checked) StaffIcon(Res.drawable.ic_check, 14.dp, Color.White)
        }
        Text(number, style = MaterialTheme.typography.labelMedium)
        Caption(client, Modifier.weight(1.5f))
        if (detail != null) Box(Modifier.weight(1f), contentAlignment = Alignment.CenterEnd) { Caption(detail) }
    }
}

@Composable
private fun AssignmentHeading(count: Int) {
    SectionTitle("Назначение") { Caption("Выбрано · $count") }
}

@Composable
private fun <K> Assignee(members: List<MemberLoad<K>>, selected: K?, onSelect: (K) -> Unit, enabled: Boolean = true) {
    val choices = members.associateBy { member ->
        val id = if (member.key is Long) " · №${member.key}" else ""
        val availability = if (member.free == 0) member.statusLabel else member.free.places()
        "${member.name}$id · $availability"
    }
    val label = choices.entries.firstOrNull { it.value.key == selected }?.key.orEmpty()
    OperatorSelect(label, "Выберите исполнителя", choices.keys.toList(), { onSelect(choices.getValue(it).key) },
        allowAll = false, label = "Новый исполнитель", height = 42.dp, enabled = enabled && members.isNotEmpty())
}

@Composable
private fun AssignmentReason(
    reason: String,
    onChange: (String) -> Unit,
    warning: String?,
    readOnly: Boolean = false,
) {
    InsuranceField("Причина назначения *", reason, onChange, multiline = true, inputMinHeight = 76.dp, readOnly = readOnly)
    OperatorNotice(warning ?: "Автор и причина сохранятся в журнале.", warning = warning != null)
}

@Composable
private fun AssignmentButtons(
    count: Int,
    reassign: Boolean,
    enabled: Boolean,
    assigning: Boolean = false,
    onCancel: () -> Unit,
    onSubmit: () -> Unit,
) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        StaffButton("Отмена", onCancel, enabled = !assigning)
        val action = when {
            assigning -> "Сохраняем…"
            reassign -> "Переназначить"
            else -> "Назначить"
        }
        val suffix = if (count > 1) " · $count" else ""
        StaffButton(action + suffix, onSubmit, Modifier.weight(1f), primary = true, enabled = enabled && !assigning)
    }
}
