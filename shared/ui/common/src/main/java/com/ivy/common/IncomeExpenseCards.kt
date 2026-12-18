package com.ivy.common

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ivy.base.model.TransactionType
import com.ivy.data.temp.migration.getTransactionType
import com.ivy.design.system.IvyTheme
import com.ivy.design.system.colors.ItemColors
import com.ivy.design.system.colors.IvyColors
import com.ivy.design.system.colors.findContrastTextColor
import com.ivy.design.system.colors.isDarkColor
import com.ivy.domain.model.HistoryItem
import com.ivy.navigation.IvyWalletComponentPreview
import com.ivy.ui.R
import com.ivy.ui.amount.format
import com.ivy.ui.component.PrimaryButton
import com.ivy.ui.currency.IvyCurrency
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@Suppress("ParameterNaming")
@Composable
fun IncomeExpensesCards(
    history: ImmutableList<HistoryItem>,
    currency: String,
    income: Double,
    expenses: Double,

    hasAddButtons: Boolean,
    itemColor: Color,

    modifier: Modifier = Modifier,
    incomeHeaderCardClicked: () -> Unit = {},
    expenseHeaderCardClicked: () -> Unit = {},
    onAddTransaction: (TransactionType) -> Unit = {},
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(Modifier.width(16.dp))

        HeaderCard(
            title = stringResource(R.string.income_uppercase),
            currencyCode = currency,
            amount = income,
            transactionCount = history
                .filterIsInstance<HistoryItem.TransactionItem>()
                .count { it.transaction.getTransactionType() == TransactionType.INCOME },
            addButtonText = if (hasAddButtons) stringResource(R.string.add_income) else null,
            isIncome = true,

            itemColor = itemColor,
            onHeaderCardClicked = { incomeHeaderCardClicked() }
        ) {
            onAddTransaction(TransactionType.INCOME)
        }

        Spacer(Modifier.width(12.dp))

        HeaderCard(
            title = stringResource(R.string.expenses_uppercase),
            currencyCode = currency,
            amount = expenses,
            transactionCount = history
                .filterIsInstance<HistoryItem.TransactionItem>()
                .count { it.transaction.getTransactionType() == TransactionType.EXPENSE },
            addButtonText = if (hasAddButtons) stringResource(R.string.add_expense) else null,
            isIncome = false,

            itemColor = itemColor,
            onHeaderCardClicked = { expenseHeaderCardClicked() }
        ) {
            onAddTransaction(TransactionType.EXPENSE)
        }

        Spacer(Modifier.width(16.dp))
    }
}

@Composable
@Suppress("ParameterNaming")
private fun RowScope.HeaderCard(
    title: String,
    currencyCode: String,
    amount: Double,
    transactionCount: Int,

    isIncome: Boolean,
    addButtonText: String?,

    itemColor: Color,

    onHeaderCardClicked: () -> Unit = {},
    onAddClick: () -> Unit
) {
    val backgroundColor = if (isDarkColor(itemColor)) {
        IvyColors.DarkGray.copy(alpha = 0.9f)
    } else {
        IvyColors.ExtraLightGray.copy(alpha = 0.9f)
    }

    val contrastColor = findContrastTextColor(backgroundColor)

    Card(
        modifier = Modifier.weight(1f),
        onClick = onHeaderCardClicked,
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Spacer(Modifier.height(24.dp))

        Text(
            modifier = Modifier.padding(horizontal = 24.dp),
            text = title,
            style = MaterialTheme.typography.labelMedium.copy(
                color = contrastColor,
                fontWeight = FontWeight.ExtraBold
            )
        )

        Spacer(Modifier.height(12.dp))

        Text(
            modifier = Modifier.padding(horizontal = 24.dp),
            text = amount.format(currencyCode),
            style = MaterialTheme.typography.titleLarge.copy(
                color = contrastColor,
                fontWeight = FontWeight.ExtraBold
            )
        )
        Text(
            modifier = Modifier.padding(horizontal = 24.dp),
            text = IvyCurrency.fromCode(currencyCode)?.name ?: "",
            style = MaterialTheme.typography.bodyLarge.copy(
                color = contrastColor,
                fontWeight = FontWeight.Normal
            )
        )

        Spacer(Modifier.height(12.dp))

        Text(
            modifier = Modifier.padding(horizontal = 24.dp),
            text = transactionCount.toString(),
            style = MaterialTheme.typography.titleLarge.copy(
                color = contrastColor,
                fontWeight = FontWeight.ExtraBold
            )
        )
        Text(
            modifier = Modifier.padding(horizontal = 24.dp),
            text = stringResource(R.string.transactions),
            style = MaterialTheme.typography.bodyLarge.copy(
                color = contrastColor,
                fontWeight = FontWeight.Normal
            )
        )

        Spacer(Modifier.height(24.dp))

        if (addButtonText != null) {
            val addButtonBackground = if (isIncome) IvyTheme.extraColors.income else contrastColor
            PrimaryButton(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp)
                    .align(Alignment.CenterHorizontally),
                text = addButtonText,
                containerColor = addButtonBackground,
                textStyle = MaterialTheme.typography.bodyLarge.copy(
                    color = findContrastTextColor(addButtonBackground),
                    fontWeight = FontWeight.Bold
                ).copy(fontSize = 12.sp)
            ) {
                onAddClick()
            }

            Spacer(Modifier.height(12.dp))
        }
    }
}

@Preview
@Composable
private fun IncomeExpensesCardsPreview() {
    IvyWalletComponentPreview(modifier = Modifier.padding(16.dp)) {
        IncomeExpensesCards(
            history = persistentListOf(),
            currency = "USD",
            income = 2400.0,
            expenses = 1350.25,
            hasAddButtons = true,
            itemColor = ItemColors.Ivy,
        )
    }
}
