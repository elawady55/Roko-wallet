package com.ivy.loans

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.navigation.IvyWalletComponentPreview
import com.ivy.ui.LocalTimeFormatter
import com.ivy.ui.R
import com.ivy.ui.component.SecondaryButton
import com.ivy.ui.time.formatNicely
import java.time.LocalDateTime

@Composable
fun DateTimeRow(
    dateTime: LocalDateTime,
    onEditDate: () -> Unit,
    onEditTime: () -> Unit,
    modifier: Modifier = Modifier
) {
    val timeFormatter = LocalTimeFormatter.current

    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(Modifier.width(24.dp))

        SecondaryButton(
            text = dateTime.formatNicely(com.ivy.ui.LocalTimeProvider.current),
            iconStart = R.drawable.ic_date,
            onClick = onEditDate
        )

        Spacer(Modifier.weight(1f))

        SecondaryButton(
            text = with(timeFormatter) {
                dateTime.toLocalTime().format()
            },
            iconStart = R.drawable.ic_date,
            onClick = onEditTime
        )

        Spacer(Modifier.width(24.dp))
    }
}

private val previewDateTime = LocalDateTime.parse("2026-12-17T09:30")

@Preview
@Composable
private fun DateTimeRowPreview() {
    IvyWalletComponentPreview(modifier = Modifier.padding(16.dp)) {
        DateTimeRow(dateTime = previewDateTime, onEditDate = {}, onEditTime = {})
    }
}
