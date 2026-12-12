package com.ivy.transactioneditor

import androidx.compose.material3.Surface
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.navigation.IvyWalletComponentPreview
import com.ivy.ui.LocalTimeConverter
import com.ivy.ui.LocalTimeFormatter
import com.ivy.ui.LocalTimeProvider
import com.ivy.ui.R
import com.ivy.ui.time.TimeFormatter
import java.time.Instant

@Suppress("MultipleEmitters")
@Composable
fun TransactionDateTime(
    dateTime: Instant?,
    dueDateTime: Instant?,
    onEditDate: () -> Unit,
    onEditTime: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (dueDateTime == null || dateTime != null) {
        Spacer(modifier.height(12.dp))

        Surface(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surfaceVariant,
        ) {
            Row(
                modifier = Modifier.padding(vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Spacer(Modifier.width(16.dp))
    
                Icon(
                    painter = painterResource(id = R.drawable.ic_calendar),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onBackground
                )
    
                Spacer(Modifier.width(8.dp))
    
                Text(
                    text = stringResource(R.string.created_on),
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = MaterialTheme.colorScheme.outline,
                        fontWeight = FontWeight.Bold
                    )
                )
    
                Spacer(Modifier.width(24.dp))
                Spacer(Modifier.weight(1f))
    
                val localDateTime = with(LocalTimeConverter.current) {
                    (dateTime ?: LocalTimeProvider.current.utcNow()).toLocalDateTime()
                }
                val timeFormatter = LocalTimeFormatter.current
                Text(
                    text = with(timeFormatter) {
                        localDateTime.format(TimeFormatter.Style.DateOnly(includeWeekDay = false))
                    },
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = MaterialTheme.colorScheme.onBackground,
                        fontWeight = FontWeight.ExtraBold
                    ),
                    modifier = Modifier.clickable {
                        onEditDate()
                    }
                )
    
                Text(
                    text = " " + with(timeFormatter) {
                        localDateTime.toLocalTime().format()
                    },
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = MaterialTheme.colorScheme.onBackground,
                        fontWeight = FontWeight.ExtraBold
                    ),
                    modifier = Modifier.clickable {
                        onEditTime()
                    }
                )
                Spacer(modifier = Modifier.width(24.dp))
            }
        }
    }
}

@Preview
@Composable
private fun Preview() {
    IvyWalletComponentPreview {
        TransactionDateTime(
            dateTime = LocalTimeProvider.current.utcNow(),
            dueDateTime = null,
            onEditDate = {
            },
            onEditTime = {
            }
        )
    }
}
