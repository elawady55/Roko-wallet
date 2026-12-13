package com.ivy.piechart

import androidx.compose.foundation.layout.BoxWithConstraintsScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.ivy.base.model.TransactionType
import com.ivy.design.system.IvyTheme
import com.ivy.design.system.colors.Gradient
import com.ivy.design.system.colors.IvyColors.White
import com.ivy.design.system.colors.gradientCutBackgroundTop
import com.ivy.ui.R
import com.ivy.ui.component.CircleIconButton
import com.ivy.ui.component.PrimaryButton
import com.ivy.ui.navigationBarInset
import com.ivy.ui.toDensityDp

@Composable
fun BoxWithConstraintsScope.PieChartStatisticBottomBar(
    type: TransactionType,
    onClose: () -> Unit,
    onAdd: (TransactionType) -> Unit,
    modifier: Modifier = Modifier,
    bottomInset: Dp = navigationBarInset().toDensityDp()
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .align(Alignment.BottomCenter)
            .gradientCutBackgroundTop(MaterialTheme.colorScheme.background, LocalDensity.current)
            .padding(bottom = bottomInset)
            .padding(bottom = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(Modifier.width(20.dp))

        CircleIconButton(
            icon = com.ivy.ui.R.drawable.ic_dismiss,
            contentDescription = "close",
            containerColor = MaterialTheme.colorScheme.background,
            borderColor = MaterialTheme.colorScheme.surfaceVariant,
            iconPadding = 6.dp
        ) {
            onClose()
        }

        Spacer(Modifier.weight(1f))

        val isIncome = type == TransactionType.INCOME
        PrimaryButton(
            iconStart = R.drawable.ic_plus,
            text = if (isIncome) {
                stringResource(
                    id = R.string.add_income
                )
            } else {
                stringResource(id = R.string.add_expense)
            },
            containerColor = (
                if (isIncome) {
                    Gradient.solid(IvyTheme.extraColors.income)
                } else {
                    Gradient.solid(MaterialTheme.colorScheme.onBackground)
                }
                ).startColor,
            textStyle = MaterialTheme.typography.bodyLarge.copy(
                color = if (isIncome) White else MaterialTheme.colorScheme.background,
                fontWeight = FontWeight.ExtraBold
            ),
            iconTint = if (isIncome) White else MaterialTheme.colorScheme.background
        ) {
            onAdd(type)
        }

        Spacer(Modifier.width(20.dp))
    }
}

@Preview
@Composable
private fun PreviewBottomBar() {
    com.ivy.navigation.IvyWalletPreview {
        PieChartStatisticBottomBar(
            type = TransactionType.INCOME,
            bottomInset = 16.dp,
            onAdd = {},
            onClose = {}
        )
    }
}
