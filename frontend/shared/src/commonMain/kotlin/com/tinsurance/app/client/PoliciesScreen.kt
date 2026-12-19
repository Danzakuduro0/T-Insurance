package com.tinsurance.app.client

import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.unit.dp
import com.tinsurance.app.ui.Caption
import com.tinsurance.app.ui.InfoRow
import com.tinsurance.app.ui.InsuranceCard
import com.tinsurance.app.ui.Notice
import com.tinsurance.app.ui.PageTitle
import com.tinsurance.app.ui.ScreenBody
import com.tinsurance.app.ui.TextLink
import tinsurance.shared.generated.resources.Res
import tinsurance.shared.generated.resources.shield_small

@Composable
fun PoliciesScreen(state: PoliciesState, onRetry: () -> Unit) {
    ScreenBody {
        PageTitle("Мои полисы")
        when {
            state.error != null -> {
                Notice(state.error)
                TextLink("Повторить", onRetry)
            }
            state.items.isEmpty() && state.loading -> Caption("Загружаем полисы…")
            state.items.isEmpty() -> Caption("У вас пока нет полисов")
        }
        for (policy in state.items) {
            key(policy.id) {
                InsuranceCard(padding = 16.dp, spacing = 12.dp) {
                    InfoRow(
                        Res.drawable.shield_small,
                        policy.carName,
                        "${productName(policy.product)} · ${policy.policyNumber}",
                    )
                    val from = formatDate(policy.validFrom, withYear = true)
                    val until = formatDate(policy.validTo, withYear = true)
                    Caption("Срок действия с $from по $until")
                }
            }
        }
    }
}
