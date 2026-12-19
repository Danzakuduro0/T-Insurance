package com.tinsurance.app.client

import androidx.compose.foundation.Image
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
import org.jetbrains.compose.resources.painterResource
import ru.tinsurance.api.PolicyDto
import tinsurance.shared.generated.resources.*

@Composable
fun PoliciesScreen(state: PoliciesState, onRetry: () -> Unit) {
    ScreenBody(spacing = 15.dp) {
        ClientTitle("Мои полисы")
        when {
            state.error != null -> {
                Notice(state.error)
                TextLink("Повторить", onRetry)
            }
            state.items.isEmpty() && state.loading -> Caption("Загружаем полисы…")
            state.items.isEmpty() -> Caption("У вас пока нет полисов")
        }
        for (policy in state.items) {
            key(policy.id) { PolicyCard(policy) }
        }
    }
}

@Composable
private fun PolicyCard(policy: PolicyDto) {
    val blue = policy.id % 2L == 0L
    ClientCard(padding = 18.dp, spacing = 16.dp) {
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(Modifier.weight(0.62f).padding(end = 8.dp)) {
                PolicyBadge(productName(policy.product), blue)
                Spacer(Modifier.height(11.dp))
                Text(
                    policy.carName,
                    style = MaterialTheme.typography.titleMedium,
                    fontSize = 20.sp,
                    letterSpacing = (-0.4).sp,
                )
                Spacer(Modifier.height(3.dp))
                Text(
                    "№ ${policy.policyNumber}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = ClientColors.Muted,
                )
            }
            Image(
                painterResource(if (blue) Res.drawable.car_blue else Res.drawable.car_yellow),
                contentDescription = null,
                modifier = Modifier.weight(0.38f, fill = false).widthIn(max = 119.dp).aspectRatio(145f / 90f),
            )
        }
        HorizontalDivider(color = ClientColors.Line)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(11.dp),
        ) {
            ClientIcon(Res.drawable.ic_calendar, 21.dp, ClientColors.Muted)
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Caption("Срок действия")
                val from = formatDate(policy.validFrom, withYear = true)
                val until = formatDate(policy.validTo, withYear = true)
                Text("$from — $until", style = MaterialTheme.typography.labelLarge, fontSize = 14.sp)
            }
        }
    }
}

@Composable
private fun PolicyBadge(product: String, blue: Boolean) {
    val background = if (blue) Color(0xFFE9F2FF) else Color(0xFFFFF4C7)
    val color = if (blue) Color(0xFF1B5CA9) else Color(0xFF644900)
    Row(
        Modifier.background(background, RoundedCornerShape(9.dp)).padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp),
    ) {
        ClientIcon(Res.drawable.ic_shield, 16.dp, color)
        Text(
            product,
            color = color,
            style = MaterialTheme.typography.bodySmall,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
        )
    }
}
