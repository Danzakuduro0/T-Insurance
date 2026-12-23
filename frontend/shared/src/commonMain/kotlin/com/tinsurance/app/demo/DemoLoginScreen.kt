package com.tinsurance.app.demo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tinsurance.app.admin.AdminBrand
import com.tinsurance.app.operator.OperatorSelected
import com.tinsurance.app.ui.*
import tinsurance.shared.generated.resources.*

enum class DemoRole(val title: String, val description: String, val user: String) {
    Client("Клиент", "Подать обращение и следить за статусом", "Анна Смирнова · клиент"),
    Operator("Оператор", "Проверить материалы и запросить уточнение", "Елена Волкова · оператор"),
    Admin("Администратор", "Управлять очередью, командой и правилами", "Старший оператор · администратор"),
}

@Composable
fun DemoLoginScreen(onOpen: (DemoRole) -> Unit) {
    var roleName by rememberSaveable { mutableStateOf(DemoRole.Client.name) }
    val role = DemoRole.valueOf(roleName)
    InsuranceTheme {
        BoxWithConstraints(
            Modifier.fillMaxSize().background(Color.White).windowInsetsPadding(WindowInsets.safeDrawing),
            contentAlignment = Alignment.TopCenter,
        ) {
            val compact = maxWidth < 900.dp
            val formWidth = if (compact) 560.dp else maxWidth
            Column(
                Modifier.widthIn(max = formWidth).fillMaxSize().verticalScroll(rememberScrollState())
                    .padding(horizontal = if (compact) 20.dp else 48.dp, vertical = if (compact) 16.dp else 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(if (compact) 14.dp else 24.dp),
            ) {
                Box(Modifier.fillMaxWidth().height(48.dp), contentAlignment = Alignment.CenterStart) { AdminBrand() }
                if (!compact) Spacer(Modifier.height(24.dp))
                Caption("УЧЕБНЫЙ ПРОЕКТ · ТЕСТОВЫЕ ДАННЫЕ")
                Text(
                    "Т-Страхование",
                    style = MaterialTheme.typography.headlineSmall,
                    fontSize = if (compact) 26.sp else 32.sp,
                    lineHeight = if (compact) 32.sp else 40.sp,
                )
                Text(
                    "Сопровождение страхового случая",
                    style = MaterialTheme.typography.titleMedium,
                    textAlign = TextAlign.Center,
                )
                if (compact) {
                    Column(Modifier.fillMaxWidth().selectableGroup(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        for (item in DemoRole.entries) {
                            RoleCard(item, role == item, compact = true) { roleName = item.name }
                        }
                    }
                } else {
                    Row(Modifier.width(1128.dp).selectableGroup(), horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                        for (item in DemoRole.entries) {
                            RoleCard(item, role == item, compact = false, modifier = Modifier.weight(1f).heightIn(min = 200.dp)) {
                                roleName = item.name
                            }
                        }
                    }
                }
                Box(Modifier.width(520.dp)) {
                    InsuranceField("Тестовый пользователь", role.user, {}, readOnly = true)
                }
                Box(Modifier.width(520.dp)) { InsuranceButton("Открыть кабинет", { onOpen(role) }) }
                Caption("Используются только вымышленные обращения")
            }
        }
    }
}

@Composable
private fun RoleCard(
    item: DemoRole,
    selected: Boolean,
    compact: Boolean,
    modifier: Modifier = Modifier,
    onSelect: () -> Unit,
) {
    val icon = when (item) {
        DemoRole.Client -> Res.drawable.admin_demo_user
        DemoRole.Operator -> Res.drawable.admin_demo_headset
        DemoRole.Admin -> Res.drawable.admin_demo_settings
    }
    InsuranceCard(
        modifier = modifier.selectable(selected, role = Role.RadioButton, onClick = onSelect),
        background = if (selected) OperatorSelected else Color.White,
        border = if (selected) InsuranceColors.Yellow else InsuranceColors.Line,
        borderWidth = if (selected) 2.dp else 1.dp,
        padding = if (compact) 14.dp else 24.dp,
        spacing = 16.dp,
    ) {
        if (compact) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                InsuranceIcon(icon, 32.dp)
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(item.title, style = MaterialTheme.typography.titleMedium)
                    Text(item.description, style = MaterialTheme.typography.bodyMedium, color = ClientColors.Muted)
                }
            }
        } else {
            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) { InsuranceIcon(icon, 40.dp) }
            Text(item.title, Modifier.fillMaxWidth(), style = MaterialTheme.typography.titleMedium, textAlign = TextAlign.Center)
            Text(
                item.description,
                Modifier.fillMaxWidth(),
                style = MaterialTheme.typography.bodyMedium,
                color = InsuranceColors.Muted,
                textAlign = TextAlign.Center,
            )
        }
    }
}
