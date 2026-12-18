package com.ivy.loans

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.design.system.IvyTheme
import com.ivy.navigation.IvyWalletComponentPreview

/** How much of a loan is paid, colored from red (little) to green (almost all). */
@Composable
fun LoanProgressBar(
    percent: Double,
    modifier: Modifier = Modifier,
    trackColor: Color = MaterialTheme.colorScheme.background,
) {
    @Suppress("MagicNumber")
    val color = when {
        percent <= 0.25 -> IvyTheme.extraColors.expense
        percent <= 0.50 -> IvyTheme.extraColors.warning
        percent <= 0.75 -> MaterialTheme.colorScheme.primary
        else -> IvyTheme.extraColors.income
    }
    LinearProgressIndicator(
        progress = { percent.toFloat() },
        modifier = modifier,
        color = color,
        trackColor = trackColor,
        strokeCap = StrokeCap.Round,
        gapSize = androidx.compose.ui.unit.Dp.Hairline,
        drawStopIndicator = {},
    )
}

@Preview
@Composable
private fun LoanProgressBarPreview() {
    IvyWalletComponentPreview(modifier = Modifier.padding(16.dp)) {
        LoanProgressBar(percent = 0.4)
    }
}
