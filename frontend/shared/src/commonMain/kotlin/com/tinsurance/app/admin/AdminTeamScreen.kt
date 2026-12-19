package com.tinsurance.app.admin

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tinsurance.app.operator.OperatorLoad
import com.tinsurance.app.operator.OperatorRule
import com.tinsurance.app.operator.OperatorSelect
import com.tinsurance.app.operator.OperatorTitle
import com.tinsurance.app.ui.*
import tinsurance.shared.generated.resources.*
import ru.tinsurance.api.OperatorAvailability
import ru.tinsurance.api.Page
import ru.tinsurance.api.operator.OperatorDto
import ru.tinsurance.api.operator.QueueItem

@Composable
fun AdminTeamScreen(state: AdminState, initialSelection: List<String>, onAssigned: () -> Unit) {
    var selected by rememberSaveable(initialSelection) { mutableStateOf(initialSelection) }
    var operatorName by rememberSaveable { mutableStateOf("Мария Орлова") }
    var priority by rememberSaveable { mutableStateOf(KeepPriority) }
    var reason by rememberSaveable { mutableStateOf("Перераспределение очереди при высокой нагрузке.") }
    var error by remember { mutableStateOf<String?>(null) }
    val candidates = state.claims.filter { claim -> !claim.completed && (claim.operator == null || claim.number in selected) }
    val target = state.operators.find { it.name == operatorName }
    val widths = listOf(180f, 100f, 158f, 80f, 52f)

    AdminTeamLayout(team = {
        val headers = listOf("Оператор", "Статус", "Специализация", "В работе", "Очередь")
        TeamTable(headers, widths, state.operators.map { operator ->
            listOf(operator.name, operator.status, operator.specialization,
                "${operator.active} / ${operator.capacity}", if (operator.queued == 0) "—" else "${operator.queued}")
        })
    }, assignment = {
        InsuranceCard(padding = 16.dp, spacing = 12.dp) {
            OperatorTitle(if (candidates.any { it.operator != null }) "Выбранные обращения" else "Нераспределённые обращения")
            if (candidates.isEmpty()) Caption("Все обращения уже распределены")
            candidates.forEach { claim ->
                InsuranceCheckbox("${claim.number} · ${claim.client}", claim.number in selected, Res.drawable.operator_check) { checked ->
                    selected = if (checked) (selected + claim.number).distinct() else selected - claim.number
                    error = null
                }
            }
            Caption("Выбрано ${selected.size} ${claimWord(selected.size)} · ${if (priority == KeepPriority) "приоритеты сохранятся" else "приоритет: $priority"}")
        }
        InsuranceCard(padding = 16.dp, spacing = 16.dp) {
            OperatorTitle("Переназначить ${selected.size} ${claimWord(selected.size)}")
            OperatorSelect(target?.label.orEmpty(), "Выберите исполнителя", state.operators.map { it.label },
                { label -> operatorName = state.operators.first { it.label == label }.name; error = null },
                allowAll = false, label = "Новый исполнитель")
            OperatorSelect(priority, KeepPriority, listOf(KeepPriority, "Обычный", "Повышенный", "Высокий"),
                { priority = it; error = null }, allowAll = false, label = "Приоритет обращений")
            InsuranceField("Причина переназначения *", reason, { reason = it; error = null },
                multiline = true, inputMinHeight = 90.dp)
            AdminNotice("Автор и причина попадут в журнал.")
            if (error != null) Caption(error!!, color = InsuranceColors.Red)
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Box(Modifier.weight(152f)) {
                    InsuranceButton("Отмена", {
                        selected = emptyList()
                        operatorName = "Мария Орлова"
                        priority = KeepPriority
                        reason = ""
                        error = null
                    }, secondary = true)
                }
                Box(Modifier.weight(322f)) {
                    InsuranceButton("Переназначить", {
                        error = state.reassign(selected, operatorName, priority, reason)
                        if (error == null) {
                            selected = emptyList()
                            onAssigned()
                        }
                    }, enabled = selected.isNotEmpty())
                }
            }
        }
    })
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
    val operators = (state.operators as? OperatorLoad.Ready)?.value.orEmpty()
    val directionNames = state.directionNames
    AdminTeamLayout(team = {
        AdminOperators(state.operators, directionNames, onRefreshOperators)
    }, assignment = {
        AdminTeamCandidates(state.candidatePage, state.selected, state.assigning, onSelect,
            onRefreshCandidates, onCandidatesPage, onQueue)
        AdminAssignmentForm(state, operators, directionNames, onClear, onAssign)
    })
}

@Composable
private fun AdminOperators(
    team: OperatorLoad<List<OperatorDto>>,
    directionNames: Map<String, String>,
    onRefresh: () -> Unit,
) {
    when (team) {
        is OperatorLoad.Ready -> {
            val headers = listOf("Оператор", "Статус", "Специализация", "В работе")
            val widths = listOf(170f, 90f, 150f, 65f)
            TeamTable(headers, widths, team.value.map { operator ->
                listOf(operator.fullName, operator.availability.adminTitle(),
                    operator.specializations(directionNames), "${operator.activeClaims} / ${operator.maxActiveClaims}")
            })
            if (team.value.isEmpty()) Caption("Активных операторов пока нет")
            InsuranceButton("Обновить список", onRefresh, secondary = true, compact = true)
        }
        else -> AdminLoadMessage(team, "Загружаем список операторов…", onRefresh)
    }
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
    val candidates = (selection + page?.items.orEmpty()).distinctBy { it.id }.filter { it.canAssign }
    val selectedIds = selection.map { it.id }.toSet()

    InsuranceCard(padding = 16.dp, spacing = 12.dp) {
        OperatorTitle("Обращения для назначения")
        candidates.forEach { claim ->
            val assignee = claim.assignedOperatorName ?: "Без исполнителя"
            InsuranceCheckbox("${claim.claimNumber} · ${claim.clientName} · $assignee", claim.id in selectedIds,
                Res.drawable.operator_check, enabled = !assigning) { checked -> onSelect(claim, checked) }
        }
        if (page == null) {
            AdminLoadMessage(result, "Загружаем нераспределённые обращения…", onRefresh)
        } else {
            if (page.items.isEmpty() && candidates.isEmpty()) Caption("В очереди пока нет нераспределённых обращений")
            if (page.total > page.limit) {
                AdminQueuePagination(page, { onPage((page.offset - page.limit).coerceAtLeast(0)) },
                    { onPage(page.offset + page.limit) })
            }
        }
        Caption("Выбрано ${selectedIds.size} ${claimWord(selectedIds.size)}")
        TextLink("Открыть очередь", onQueue)
    }
}

@Composable
private fun AdminAssignmentForm(
    state: AdminViewState,
    operators: List<OperatorDto>,
    directionNames: Map<String, String>,
    onClear: () -> Unit,
    onAssign: (Long, String) -> Unit,
) {
    var operatorId by rememberSaveable { mutableStateOf<Long?>(null) }
    var reason by rememberSaveable { mutableStateOf("") }
    val choices = operators.associateBy {
        "${it.fullName} · №${it.id} · ${it.availability.adminTitle()} · " +
            "${it.activeClaims}/${it.maxActiveClaims} в работе · ${it.specializations(directionNames)}"
    }
    val target = choices.entries.firstOrNull { it.value.id == operatorId }
    val sameAssignee = target != null && state.selected.any { it.assignedOperatorId == target.value.id }
    val canAssign = target != null && state.selected.isNotEmpty() && reason.isNotBlank() && !sameAssignee
    val completed = !state.assigning && state.assignedCount > 0 && state.assignmentError == null

    LaunchedEffect(completed) {
        if (completed) {
            operatorId = null
            reason = ""
        }
    }

    InsuranceCard(padding = 16.dp, spacing = 16.dp) {
        OperatorTitle("Назначение исполнителя")
        OperatorSelect(target?.key.orEmpty(), "Выберите исполнителя", choices.keys.toList(),
            { operatorId = choices[it]?.id }, allowAll = false, label = "Исполнитель",
            enabled = operators.isNotEmpty() && !state.assigning)
        InsuranceField("Причина назначения *", reason, { reason = it },
            multiline = true, inputMinHeight = 90.dp, readOnly = state.assigning)
        AdminNotice("Автор и причина попадут в журнал.")
        if (sameAssignee) Caption("У одного из выбранных обращений уже указан этот исполнитель.", color = InsuranceColors.Red)
        if (!state.assigning) {
            val progress = state.assignedCount.takeIf { it > 0 }?.let { "Назначено $it ${claimWord(it)}" }
            val feedback = listOfNotNull(progress, state.assignmentError).joinToString(". ")
            if (feedback.isNotEmpty()) {
                Caption(feedback, color = if (state.assignmentError == null) InsuranceColors.Ink else InsuranceColors.Red)
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(Modifier.weight(152f)) {
                InsuranceButton("Отмена", {
                    onClear()
                    operatorId = null
                    reason = ""
                }, secondary = true, enabled = !state.assigning)
            }
            Box(Modifier.weight(322f)) {
                val action = when {
                    state.assigning -> "Сохраняем…"
                    state.selected.any { it.assignedOperatorId != null } -> "Переназначить"
                    else -> "Назначить"
                }
                InsuranceButton(action, { target?.value?.let { onAssign(it.id, reason) } },
                    enabled = canAssign && !state.assigning)
            }
        }
    }
}

@Composable
private fun AdminTeamLayout(
    team: @Composable ColumnScope.() -> Unit,
    assignment: @Composable ColumnScope.() -> Unit,
) {
    AdminBody {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            PageTitle("Команда и распределение")
            Caption("Сотрудники, загрузка и распределение обращений")
        }
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            InsuranceCard(Modifier.weight(650f), padding = 16.dp, spacing = 12.dp) {
                OperatorTitle("Список операторов")
                team()
            }
            Column(Modifier.weight(518f), verticalArrangement = Arrangement.spacedBy(16.dp), content = assignment)
        }
    }
}

@Composable
private fun TeamTable(headers: List<String>, widths: List<Float>, rows: List<List<String>>) {
    AdminTableRow(headers, widths, header = true)
    rows.forEach { row ->
        AdminTableRow(row, widths)
        OperatorRule()
    }
}

private fun OperatorDto.specializations(directionNames: Map<String, String>): String =
    directions.joinToString(", ") { directionNames[it] ?: it }.ifBlank { "Без специализации" }

internal fun OperatorAvailability?.adminTitle(): String = when (this) {
    OperatorAvailability.ONLINE -> "На смене"
    OperatorAvailability.BREAK -> "Перерыв"
    OperatorAvailability.OFFLINE -> "Не на смене"
    null -> "Смена не указана"
}

private fun claimWord(count: Int) = when {
    count % 100 in 11..14 -> "обращений"
    count % 10 == 1 -> "обращение"
    count % 10 in 2..4 -> "обращения"
    else -> "обращений"
}
