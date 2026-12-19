package com.tinsurance.app.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tinsurance.app.operator.OperatorHeading
import com.tinsurance.app.operator.OperatorSelect
import com.tinsurance.app.staff.*
import com.tinsurance.app.ui.*
import org.jetbrains.compose.resources.DrawableResource
import tinsurance.shared.generated.resources.*

private data class RulesForm(
    val confidence: String,
    val queue: String,
    val review: String,
    val belowThreshold: String,
    val incomplete: String,
    val afterReply: String,
    val materials: List<String>,
) {
    constructor(rules: ProcessingRules) : this(
        rules.confidence.toString(), rules.queueHours.toString(), rules.reviewHours.toString(),
        rules.belowThreshold, rules.incomplete, rules.afterReply, rules.materials,
    )

    val threshold get() = confidence.trim().removeSuffix("%").trim().toIntOrNull()

    companion object {
        val Saver = listSaver<RulesForm, String>(
            save = { listOf(it.confidence, it.queue, it.review, it.belowThreshold, it.incomplete, it.afterReply) + it.materials },
            restore = { RulesForm(it[0], it[1], it[2], it[3], it[4], it[5], it.drop(6)) },
        )
    }
}

@Composable
fun AdminRulesScreen(
    saved: ProcessingRules,
    onSave: (ProcessingRules) -> String?,
    onSaved: () -> Unit,
    onJournal: (() -> Unit)? = null,
) {
    var tab by rememberSaveable { mutableIntStateOf(0) }
    val original = remember(saved) { RulesForm(saved) }
    var form by rememberSaveable(saved, stateSaver = RulesForm.Saver) { mutableStateOf(original) }
    var error by remember(saved) { mutableStateOf<String?>(null) }

    fun update(value: RulesForm) {
        form = value
        error = null
    }

    fun save() {
        val threshold = form.threshold
        val queue = parseHours(form.queue)
        val review = parseHours(form.review)
        fun invalid(index: Int, message: String) {
            tab = index
            error = message
        }
        when {
            form.materials.isEmpty() -> invalid(0, "Выберите хотя бы один обязательный материал")
            threshold == null || threshold !in 0..100 -> invalid(1, "Введите порог уверенности от 0 до 100%")
            queue == null || review == null || queue < 1 || review < 1 -> invalid(2, "Укажите сроки в целых часах, от одного часа")
            queue > review -> invalid(2, "Срок рассмотрения не может быть меньше срока ожидания")
            else -> {
                val value = saved.copy(
                    materials = form.materials, confidence = threshold, queueHours = queue, reviewHours = review,
                    belowThreshold = form.belowThreshold, incomplete = form.incomplete, afterReply = form.afterReply,
                )
                error = onSave(value)
                if (error == null) {
                    update(RulesForm(value))
                    onSaved()
                }
            }
        }
    }

    StaffBody {
        OperatorHeading("Правила для ДТП") {
            if (onJournal != null) StaffButton("Журнал действий", onJournal, icon = Res.drawable.ic_history)
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            StaffCard(Modifier.weight(1.47f).heightIn(min = 492.dp), padding = 0.dp, spacing = 0.dp) {
                AdminFilterTabs(
                    titles = listOf("Документы", "Анализ фото", "Маршруты и сроки"),
                    selected = tab,
                    icons = listOf(Res.drawable.ic_file, Res.drawable.ic_image, Res.drawable.ic_route),
                    onSelect = { tab = it },
                )
                Column(Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 20.dp)) {
                    when (tab) {
                        0 -> RequiredDocuments(form, ::update)
                        1 -> PhotoAnalysis(form, ::update)
                        else -> ProcessingRoutes(form, ::update)
                    }
                }
            }
            RulePath(form, tab == 2, { tab = it }, Modifier.weight(1f))
        }
        ClaimStatuses()
        StaffCard(padding = 15.dp) {
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                val dirty = form != original
                StaffIcon(
                    when {
                        error != null -> Res.drawable.ic_alert
                        dirty -> Res.drawable.ic_pen
                        else -> Res.drawable.ic_info
                    },
                    17.dp, if (error == null) ClientColors.Blue else ClientColors.Red,
                )
                Caption(
                    error ?: if (dirty) "Есть несохранённые изменения" else "Изменения применятся к новым обращениям",
                    Modifier.weight(1f), if (error == null) ClientColors.Muted else ClientColors.Red,
                )
                StaffButton("Отмена", { update(original) })
                StaffButton("Сохранить правила", ::save, primary = true, icon = Res.drawable.ic_check)
            }
        }
    }
}

@Composable
private fun RequiredDocuments(form: RulesForm, update: (RulesForm) -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text("Обязательные материалы", Modifier.weight(1f), style = MaterialTheme.typography.titleMedium)
        StaffPill("${form.materials.size} из ${RequiredMaterials.size}", "blue")
    }
    Caption("Что клиент должен приложить до передачи обращения оператору", Modifier.padding(top = 4.dp))
    Spacer(Modifier.height(12.dp))
    RequiredMaterials.forEachIndexed { index, material ->
        if (index > 0) HorizontalDivider(color = ClientColors.Line)
        val checked = material in form.materials
        val (icon, hint) = when (material) {
            "Описание события" -> Res.drawable.ic_pen to "Дата, место и обстоятельства ДТП"
            "Фото общего вида" -> Res.drawable.ic_car to "Автомобиль целиком с видимым номером"
            "Фото повреждения крупно" -> Res.drawable.ic_image to "Повреждённая деталь вблизи"
            else -> Res.drawable.ic_file to "Скан или фотография документа"
        }
        Row(
            Modifier.fillMaxWidth().heightIn(min = 66.dp).toggleable(checked, role = Role.Checkbox) { enabled ->
                val materials = RequiredMaterials.filter { if (it == material) enabled else it in form.materials }
                update(form.copy(materials = materials))
            },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            StaffIconBox(icon, "neutral")
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Label(material)
                Caption(hint)
            }
            val shape = RoundedCornerShape(7.dp)
            Box(
                Modifier.size(22.dp).then(
                    if (checked) Modifier.background(ClientColors.Blue, shape)
                    else Modifier.border(1.5.dp, Color(0xFFADB9CA), shape)
                ),
                contentAlignment = Alignment.Center,
            ) {
                if (checked) StaffIcon(Res.drawable.ic_check, 18.dp, Color.White)
            }
        }
    }
    Spacer(Modifier.height(12.dp))
    Row(
        Modifier.fillMaxWidth().background(ClientColors.Field, RoundedCornerShape(11.dp)).padding(13.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        StaffIcon(Res.drawable.ic_clip, 17.dp, ClientColors.Muted)
        Text("JPEG, PNG, PDF", style = MaterialTheme.typography.labelLarge, fontSize = 13.sp)
        Caption("До 20 МБ на файл · 10 файлов · 100 МБ всего", Modifier.weight(1f))
    }
}

@Composable
private fun PhotoAnalysis(form: RulesForm, update: (RulesForm) -> Unit) {
    Text("Уверенность модели", style = MaterialTheme.typography.titleMedium)
    Caption("Укажите, когда направлять фотографии на ручную проверку.", Modifier.padding(top = 4.dp))
    Spacer(Modifier.height(20.dp))
    Column(
        Modifier.fillMaxWidth().border(1.dp, ClientColors.Line, RoundedCornerShape(14.dp)).padding(16.dp)
    ) {
        RuleNumber("Порог уверенности", form.confidence, "%", Modifier.fillMaxWidth()) {
            update(form.copy(confidence = it))
        }
        Spacer(Modifier.height(16.dp))
        val fraction = (form.threshold ?: 0).coerceIn(0, 100) / 100f
        Box(Modifier.fillMaxWidth().height(7.dp).background(ClientColors.Line, CircleShape)) {
            Box(Modifier.fillMaxWidth(fraction).fillMaxHeight().background(ClientColors.Blue, CircleShape))
        }
        Row(Modifier.fillMaxWidth().padding(top = 6.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Caption("0%")
            Caption("100%")
        }
    }
    Spacer(Modifier.height(14.dp))
    RuleChoice("Ниже порога", form.belowThreshold, ReviewRoutes) { update(form.copy(belowThreshold = it)) }
    Spacer(Modifier.height(16.dp))
    Row(
        Modifier.fillMaxWidth().background(ClientColors.BlueSoft, RoundedCornerShape(12.dp)).padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        StaffIcon(Res.drawable.ic_info, 20.dp, ClientColors.Blue)
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Label("Решение принимает оператор")
            Caption(
                "Оценка модели помогает специалисту проверить фотографии. Он может исправить результат и указать причину.",
                color = Color(0xFF27496D),
            )
        }
    }
}

@Composable
private fun ProcessingRoutes(form: RulesForm, update: (RulesForm) -> Unit) {
    Text("Маршруты обработки", style = MaterialTheme.typography.titleMedium)
    Caption("Выберите следующий этап для каждого условия.", Modifier.padding(top = 4.dp, bottom = 8.dp))
    RuleChoice("Ниже порога", form.belowThreshold, ReviewRoutes) { update(form.copy(belowThreshold = it)) }
    RuleChoice("Неполные материалы", form.incomplete, IncompleteRoutes) { update(form.copy(incomplete = it)) }
    RuleChoice("После дополнения", form.afterReply, ReplyRoutes) { update(form.copy(afterReply = it)) }
    HorizontalDivider(Modifier.padding(vertical = 18.dp), color = ClientColors.Line)
    Text("Сроки обработки", style = MaterialTheme.typography.titleMedium)
    Row(
        Modifier.fillMaxWidth().padding(vertical = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        RuleNumber("Ожидание в очереди", form.queue, "ч", Modifier.weight(1f)) { update(form.copy(queue = it)) }
        RuleNumber("Рассмотрение", form.review, "ч", Modifier.weight(1f)) { update(form.copy(review = it)) }
    }
    Caption("Срок рассмотрения должен быть не меньше срока ожидания в очереди.")
}

@Composable
private fun RuleChoice(label: String, value: String, options: List<String>, onChange: (String) -> Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical = 7.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(label, Modifier.weight(0.45f), style = MaterialTheme.typography.bodyMedium)
        OperatorSelect(value, label, options, onChange, Modifier.weight(0.55f), allowAll = false, height = 42.dp)
    }
}

@Composable
private fun RuleNumber(
    label: String,
    value: String,
    suffix: String,
    modifier: Modifier,
    onChange: (String) -> Unit,
) {
    Row(modifier, verticalAlignment = Alignment.CenterVertically) {
        Text(label, Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
        BasicTextField(
            value, onChange,
            modifier = Modifier.width(105.dp).height(42.dp)
                .border(1.dp, Color(0xFFDCE2EB), RoundedCornerShape(10.dp))
                .semantics { contentDescription = label },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            textStyle = MaterialTheme.typography.labelLarge.copy(color = ClientColors.Ink),
            cursorBrush = SolidColor(ClientColors.Blue),
            decorationBox = { field ->
                Row(
                    Modifier.fillMaxSize().padding(horizontal = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(Modifier.weight(1f)) { field() }
                    Caption(suffix)
                }
            },
        )
    }
}

@Composable
private fun RulePath(form: RulesForm, routing: Boolean, onTab: (Int) -> Unit, modifier: Modifier) {
    StaffCard(modifier.heightIn(min = 492.dp), padding = 23.dp, spacing = 12.dp) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text("Путь обращения", Modifier.weight(1f), style = MaterialTheme.typography.titleMedium)
            Row(
                Modifier.heightIn(min = 36.dp).clickable(role = Role.Button) { onTab(if (routing) 0 else 2) },
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                StaffIcon(if (routing) Res.drawable.ic_file else Res.drawable.ic_settings, 17.dp, ClientColors.Blue)
                Text(
                    if (routing) "К документам" else "Настроить",
                    style = MaterialTheme.typography.labelLarge, fontSize = 13.sp, color = ClientColors.Blue,
                )
            }
        }
        Column {
            RuleStep(Res.drawable.ic_file, "blue", "Регистрация обращения", "Договор, событие и контакт клиента")
            RuleStep(Res.drawable.ic_folder, "blue", "Проверка комплектности", "Если чего-то не хватает", form.incomplete)
            RuleStep(Res.drawable.ic_refresh, "violet", "Повторная проверка", "После ответа клиента", form.afterReply)
            RuleStep(Res.drawable.ic_image, "amber", "Анализ фотографий", "Уверенность ниже ${form.threshold ?: "—"}%", form.belowThreshold, last = true)
        }
        Row(
            Modifier.fillMaxWidth().height(IntrinsicSize.Min)
                .background(ClientColors.Field, RoundedCornerShape(12.dp)).padding(horizontal = 18.dp, vertical = 15.dp),
            horizontalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            RuleDuration("Ожидание в очереди", form.queue)
            Spacer(Modifier.width(1.dp).fillMaxHeight().background(ClientColors.Line))
            RuleDuration("Рассмотрение", form.review)
        }
    }
}

@Composable
private fun RuleStep(
    icon: DrawableResource,
    tone: String,
    name: String,
    description: String,
    result: String? = null,
    last: Boolean = false,
) {
    Row(
        Modifier.fillMaxWidth().heightIn(min = 76.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(13.dp),
    ) {
        Box {
            StaffIconBox(icon, tone)
            if (!last) Spacer(
                Modifier.align(Alignment.TopCenter).offset(y = 44.dp).width(1.dp).height(28.dp).background(ClientColors.Line)
            )
        }
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Label(name)
            Text(
                buildAnnotatedString {
                    append(description)
                    if (result != null) {
                        append(" → ")
                        withStyle(SpanStyle(fontWeight = FontWeight.SemiBold, color = Color(0xFF40526B))) { append(result) }
                    }
                },
                style = MaterialTheme.typography.bodySmall,
                fontSize = 12.5.sp,
                color = ClientColors.Muted,
            )
        }
    }
}

@Composable
private fun RowScope.RuleDuration(label: String, raw: String) {
    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Caption(label)
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            StaffIcon(Res.drawable.ic_clock, 18.dp, ClientColors.Muted)
            Text("${parseHours(raw) ?: "—"} ч", style = MaterialTheme.typography.titleMedium, fontSize = 20.sp)
        }
    }
}

@Composable
private fun ClaimStatuses() {
    val statuses = listOf(
        "Черновик" to "neutral", "Отправлено" to "blue", "Проверка" to "blue", "Уточнение" to "amber",
        "В очереди" to "violet", "На рассмотрении" to "blue", "Завершено" to "green",
        "Закрыто без обработки" to "red",
    )
    StaffCard(padding = 18.dp, spacing = 13.dp) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(15.dp)) {
            Label("Статусы обращения")
            Caption("После уточнения материалы проходят повторную проверку")
        }
        Row(
            Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            statuses.forEach { (label, tone) -> StaffPill(label, tone) }
        }
    }
}
