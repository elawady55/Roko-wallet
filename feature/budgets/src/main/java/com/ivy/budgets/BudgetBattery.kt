package com.ivy.budgets

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.navigation.IvyWalletComponentPreview
import com.ivy.ui.R
import com.ivy.ui.amount.format
import com.ivy.ui.component.SpendingMeter
import kotlin.math.abs

/** How much of a [budget] is spent; shows what is left (or by how much it is exceeded). */
@Composable
fun BudgetBattery(
    currency: String,
    expenses: Double,
    budget: Double,
    modifier: Modifier = Modifier,
    backgroundNotFilled: Color = MaterialTheme.colorScheme.background,
    onClick: (() -> Unit)? = null,
) {
    if (budget == 0.0) return
    val percentSpent = expenses / budget
    SpendingMeter(
        modifier = modifier,
        percentUsed = percentSpent,
        exceeded = percentSpent > 1.0,
        label = if (percentSpent <= 1) {
            stringResource(R.string.left_to_spend)
        } else {
            stringResource(R.string.budget_exceeded_by)
        },
        amount = abs(budget - expenses).format(currency),
        currency = currency,
        caption = "${expenses.format(currency)}/${budget.format(currency)} $currency",
        trackColor = backgroundNotFilled,
        onClick = onClick,
    )
}

@Preview
@Composable
private fun BudgetBatteryPreview() {
    IvyWalletComponentPreview(modifier = Modifier.padding(16.dp)) {
        BudgetBattery(currency = "USD", expenses = 650.0, budget = 1000.0)
    }
}
