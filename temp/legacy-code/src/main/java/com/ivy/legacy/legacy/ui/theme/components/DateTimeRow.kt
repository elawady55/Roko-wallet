package com.ivy.legacy.legacy.ui.theme.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.graphics.Color
import com.ivy.ui.component.SecondaryButton
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ivy.legacy.utils.formatNicely
import com.ivy.ui.LocalTimeFormatter
import com.ivy.ui.R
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
