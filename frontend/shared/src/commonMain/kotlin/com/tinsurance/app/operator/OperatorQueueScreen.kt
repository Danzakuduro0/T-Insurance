package com.tinsurance.app.operator

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.tinsurance.app.data.OperatorQueueFilters
import com.tinsurance.app.data.QueueAssignment
import com.tinsurance.app.data.QueuePeriod
import com.tinsurance.app.ui.*
import ru.tinsurance.api.ClaimStatus
import tinsurance.shared.generated.resources.*

@Composable
internal fun OperatorQueueScreen(
    claims: List<OperatorClaim>,
    search: String,
    mine: Boolean,
    onOpen: (String) -> Unit,
    onTake: ((String) -> Unit)?,
    server: OperatorViewState? = null,
    onFilterChange: (OperatorQueueFilters) -> Unit = {},
    onPrevious: () -> Unit = {},
    onNext: () -> Unit = {},
    onRetry: () -> Unit = {},
) {
    var query by rememberSaveable { mutableStateOf("") }
    var status by rememberSaveable { mutableStateOf("") }
    var priority by rememberSaveable { mutableStateOf("") }
    var period by rememberSaveable { mutableStateOf("") }
    var eventType by rememberSaveable { mutableStateOf("") }
    var operator by rememberSaveable { mutableStateOf("") }
    var tab by rememberSaveable(mine) { mutableStateOf(if (mine) 1 else 0) }
    var page by rememberSaveable { mutableStateOf(0) }
    val filter = QueueFilter(query, status, priority, period, eventType, operator, tab)
    val serverPage = (server?.page as? OperatorLoad.Ready)?.value
    val filtered = if (server == null) filterClaims(filterClaims(claims, QueueFilter(query = search)), filter) else claims
    LaunchedEffect(filter, search, claims) { page = 0 }
    val lastPage = ((filtered.size - 1).coerceAtLeast(0) / 5)
    val currentPage = page.coerceAtMost(lastPage)
    val visible = if (server == null) filtered.drop(currentPage * 5).take(5) else filtered
    val taking = server?.action == OperatorLoad.Loading

    OperatorBody {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(Modifier.weight(690f)) { PageTitle(if (mine) "Мои обращения" else "Очередь обращений") }
            Box(Modifier.weight(216f)) {
                if (server == null && onTake != null) {
                    val next = claims.firstOrNull { it.operator == null && !it.completed }?.number
                    InsuranceButton("Взять следующее", { next?.let(onTake) }, enabled = next != null)
                }
            }
            if (server != null) {
                Box(Modifier.weight(254f)) { InsuranceButton("Обновить", onRetry, secondary = true, enabled = !taking) }
            } else Spacer(Modifier.weight(254f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            val counts = if (server == null) listOf(
                "В очереди" to claims.count { !it.completed }.toString(),
                "Требуют внимания" to claims.count { it.priority != "Обычный" && !it.completed }.toString(),
                "Мои в работе" to claims.count { it.editable }.toString(),
            ) else listOf(
                "По выбранным фильтрам" to (serverPage?.total?.toString() ?: "—"),
                "Просрочено на странице" to (serverPage?.items?.count { it.isOverdue }?.toString() ?: "—"),
                "Материалов на странице" to (serverPage?.items?.sumOf { it.filesCount }?.toString() ?: "—"),
            )
            counts.forEach { (label, count) ->
                InsuranceCard(Modifier.weight(1f), padding = 16.dp, spacing = 8.dp) {
                    Caption(label)
                    Text(count, style = MaterialTheme.typography.headlineSmall)
                }
            }
        }
        if (server != null) {
            ServerQueueFilters(server, onFilterChange)
        } else {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                OperatorInput(query, { query = it }, "Номер обращения", Modifier.weight(3f))
                OperatorSelect(status, "Статус", claims.map { it.status }, { status = it }, Modifier.weight(1.5f))
                OperatorSelect(priority, "Приоритет", listOf("Обычный", "Повышенный", "Высокий"),
                    { priority = it }, Modifier.weight(1.4f))
                OperatorSelect(period, "Период", listOf("Сегодня", "Последние 7 дней", "Всё время"),
                    { period = it }, Modifier.weight(1.4f))
                OperatorSelect(eventType, "Тип случая", listOf("ДТП"), { eventType = it }, Modifier.weight(1.6f))
                OperatorSelect(operator, "Сотрудник", claims.map { it.operator ?: "Не назначен" },
                    { operator = it }, Modifier.weight(2.34f))
            }
            SegmentedTabs(
                listOf("Все ${claims.size}", "Мои ${claims.count { it.operator == OperatorName }}",
                    "Без исполнителя ${claims.count { it.operator == null }}"),
                tab, { tab = it },
            )
        }
        InsuranceCard(padding = 16.dp, spacing = 6.dp) {
            Row(Modifier.fillMaxWidth().height(32.dp), horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically) {
                listOf("Обращение", "Событие / договор", "Статус", "Приоритет", "Ожидание", "Исполнитель")
                    .zip(listOf(144f, 260f, 190f, 140f, 110f, 248f)).forEach { (label, weight) ->
                        Caption(label, Modifier.weight(weight))
                    }
            }
            val failure = server?.page as? OperatorLoad.Failed
            if (server?.page is OperatorLoad.Loading) {
                Caption("Загружаем очередь…", Modifier.padding(vertical = 24.dp))
            } else if (failure != null) {
                Caption(failure.message, color = InsuranceColors.Red)
                TextButton(onClick = onRetry) { Text("Повторить") }
            } else if (visible.isEmpty()) {
                Column(Modifier.fillMaxWidth().padding(vertical = 40.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Label("Обращения не найдены")
                    Caption("Измените номер обращения или выбранные фильтры.")
                }
            }
            visible.forEachIndexed { index, claim ->
                QueueClaimRow(claim, onOpen, onTake?.takeUnless { taking }, fromServer = server != null)
                if (index != visible.lastIndex) OperatorRule()
            }
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Caption("Всего ${serverPage?.total ?: filtered.size} обращений", Modifier.width(250.dp))
                if (serverPage != null) {
                    if (serverPage.total > serverPage.limit || serverPage.offset > 0) {
                        TextButton(onClick = onPrevious, enabled = serverPage.offset > 0) { Text("Назад") }
                        Caption("Страница ${serverPage.offset / serverPage.limit + 1}")
                        TextButton(onClick = onNext, enabled = serverPage.offset + serverPage.limit < serverPage.total) {
                            Text("Дальше")
                        }
                    }
                } else if (server == null) {
                    val pages = listOf(0, 1, 2, currentPage - 1, currentPage, currentPage + 1, lastPage)
                        .filter { it in 0..lastPage }.distinct().sorted()
                    pages.forEachIndexed { index, number ->
                        if (index > 0 && number - pages[index - 1] > 1) Caption("…")
                        Box(Modifier.width(20.dp).height(16.dp)
                            .clickable(role = Role.Button, onClickLabel = "Страница ${number + 1}") { page = number },
                            contentAlignment = Alignment.Center) {
                            Caption("${number + 1}", color = if (number == currentPage) InsuranceColors.Ink else InsuranceColors.Muted)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun QueueClaimRow(
    claim: OperatorClaim,
    onOpen: (String) -> Unit,
    onTake: ((String) -> Unit)?,
    fromServer: Boolean,
) {
    Row(
        Modifier.fillMaxWidth().height(64.dp)
            .background(if (!fromServer && claim.number == "ТС-10428") OperatorSelected else androidx.compose.ui.graphics.Color.Transparent,
                RoundedCornerShape(8.dp))
            .clickable(role = Role.Button, onClickLabel = "Открыть ${claim.number}") { onOpen(claim.number) },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(claim.number, Modifier.weight(144f), style = MaterialTheme.typography.labelLarge)
        val event = if (fromServer) "${claim.car}\n${claim.policy}" else "ДТП · ${claim.car}\nКАСКО ${claim.policy}"
        Caption(event, Modifier.weight(260f), InsuranceColors.Ink)
        OperatorBadge(claim.status, Modifier.weight(190f), statusTone(claim.status))
        OperatorBadge(claim.priority, Modifier.weight(140f), if (claim.priority == "Обычный") "neutral" else "warning")
        Caption(claim.waiting, Modifier.weight(110f),
            if (claim.priority == "Высокий") InsuranceColors.Red else InsuranceColors.Muted)
        Box(Modifier.weight(248f)) {
            when {
                onTake != null && claim.colleague && claim.status == "В работе у коллеги" -> Row(verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    InsuranceIcon(Res.drawable.operator_lock, 16.dp)
                    Caption("Только просмотр")
                }
                onTake != null && claim.operator == null && claim.status == "В очереди" ->
                    TextLink("Взять в работу", { onTake(claim.number) })
                else -> Text(claim.operator ?: "Не назначен", style = MaterialTheme.typography.bodySmall,
                    maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

@Composable
private fun ServerQueueFilters(state: OperatorViewState, onChange: (OperatorQueueFilters) -> Unit) {
    val filters = state.filters
    val statuses = ClaimStatus.entries.filter { it != ClaimStatus.DRAFT }.associateBy { it.operatorTitle }
    val priorities = mapOf("Повышенный и выше" to 2, "Высокий" to 3)
    val periods = mapOf("Сегодня" to QueuePeriod.TODAY, "Последние 7 дней" to QueuePeriod.LAST_WEEK)
    val events = mapOf("ДТП" to "CAR_ACCIDENT", "Повреждение автомобиля" to "CAR_DAMAGE", "Стекло" to "CAR_GLASS")
    val directions = (state.directions as? OperatorLoad.Ready)?.value.orEmpty()
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
        OperatorInput(filters.search, { onChange(filters.copy(search = it)) }, "Номер, полис или клиент", Modifier.weight(3f))
        OperatorSelect(if (filters.overdue) "Просроченные" else filters.status?.operatorTitle.orEmpty(),
            "Статус", statuses.keys.toList() + "Просроченные",
            { onChange(filters.copy(status = statuses[it], overdue = it == "Просроченные")) }, Modifier.weight(1.5f))
        OperatorSelect(priorities.labelOf(filters.minPriority), "Приоритет", priorities.keys.toList(),
            { onChange(filters.copy(minPriority = priorities[it])) }, Modifier.weight(1.4f))
        OperatorSelect(periods.labelOf(filters.period), "Период", periods.keys.toList(),
            { onChange(filters.copy(period = periods[it] ?: QueuePeriod.ALL)) }, Modifier.weight(1.4f))
        OperatorSelect(events.labelOf(filters.eventType), "Тип случая", events.keys.toList(),
            { onChange(filters.copy(eventType = events[it])) }, Modifier.weight(1.6f))
        val manual = "Требуется ручная проверка"
        val direction = if (filters.manualReview) manual else directions.firstOrNull { it.code == filters.direction }?.name.orEmpty()
        OperatorSelect(direction, "Направление", directions.map { it.name } + manual, { name ->
            onChange(filters.copy(direction = directions.firstOrNull { it.name == name }?.code, manualReview = name == manual))
        }, Modifier.weight(2.34f))
    }
    if (state.directions is OperatorLoad.Failed) Caption(state.directions.message)
    SegmentedTabs(listOf("Все", "Мои", "Без исполнителя"), filters.assignment.ordinal) {
        onChange(filters.copy(assignment = QueueAssignment.entries[it]))
    }
}

private fun <T> Map<String, T>.labelOf(value: T?) = entries.firstOrNull { it.value == value }?.key.orEmpty()
