package com.ivy.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.design.system.IvyTheme
import com.ivy.ui.R

private const val LOW = 0.25
private const val MEDIUM = 0.50
private const val HIGH = 0.75

/**
 * A card filled from the left by [percentUsed] of something (a budget, a savings buffer),
 * colored from income green to expense red as it fills. Shows [label], the [amount] with its
 * [currency] and an optional [caption]. Values must already be formatted.
 */
@Suppress("LongParameterList")
@Composable
fun SpendingMeter(
    percentUsed: Double,
    exceeded: Boolean,
    label: String,
    amount: String,
    currency: String,
    modifier: Modifier = Modifier,
    caption: String? = null,
    trackColor: Color = MaterialTheme.colorScheme.background,
    onClick: (() -> Unit)? = null,
) {
    val fillColor = when {
        percentUsed <= LOW -> IvyTheme.extraColors.income
        percentUsed <= MEDIUM -> MaterialTheme.colorScheme.primary
        percentUsed <= HIGH -> IvyTheme.extraColors.warning
        else -> IvyTheme.extraColors.expense
    }
    // Over a quarter filled, the text sits mostly on the fill color.
    val textColor = if (percentUsed <= LOW) MaterialTheme.colorScheme.onBackground else Color.White
    val content: @Composable () -> Unit = {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .drawBehind {
                    drawRect(
                        color = fillColor,
                        size = size.copy(width = size.width * percentUsed.coerceIn(0.0, 1.0).toFloat())
                    )
                }
                .padding(vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(Modifier.width(16.dp))
            Icon(
                painter = painterResource(
                    id = if (exceeded) R.drawable.ic_buffer_exceeded else R.drawable.ic_buffer_ok
                ),
                tint = textColor,
                contentDescription = null
            )
            Spacer(Modifier.width(16.dp))
            Column {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelMedium.copy(
                        color = textColor,
                        fontWeight = FontWeight.ExtraBold
                    )
                )
                Spacer(Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = amount,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = textColor
                        )
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = currency,
                        style = MaterialTheme.typography.bodyLarge.copy(color = textColor)
                    )
                }
                if (caption != null) {
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = caption,
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = if (percentUsed <= LOW) MaterialTheme.colorScheme.inverseSurface else textColor
                        )
                    )
                }
            }
        }
    }
    if (onClick != null) {
        Surface(
            modifier = modifier,
            onClick = onClick,
            shape = MaterialTheme.shapes.large,
            color = trackColor,
            content = content,
        )
    } else {
        Surface(
            modifier = modifier,
            shape = MaterialTheme.shapes.large,
            color = trackColor,
            content = content,
        )
    }
}

@Preview
@Composable
private fun SpendingMeterPreview() {
    ComponentPreview {
        SpendingMeter(
            percentUsed = 0.65,
            exceeded = false,
            label = "Spent",
            amount = "650",
            currency = "USD",
            caption = "of 1,000 USD",
        )
    }
}
