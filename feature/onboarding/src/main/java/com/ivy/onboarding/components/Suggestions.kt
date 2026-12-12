@file:OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)

package com.ivy.onboarding.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.design.system.colors.ItemColors.Green
import com.ivy.design.system.colors.ItemColors.Ivy
import com.ivy.design.system.colors.ItemColors.Red
import com.ivy.navigation.IvyWalletComponentPreview
import com.ivy.ui.R
import com.ivy.ui.drawColoredShadow
import com.ivy.ui.previewAccount
import com.ivy.wallet.domain.deprecated.logic.model.CreateAccountData
import com.ivy.wallet.domain.deprecated.logic.model.CreateCategoryData

@Composable
fun Suggestions(
    suggestions: List<Any>,

    onAddSuggestion: (Any) -> Unit,
    onAddNew: () -> Unit
) {
    val items = suggestions.plus(AddNew())

    FlowRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items.forEach {
            when (it) {
                is CreateAccountData -> {
                    Suggestion(name = it.name) {
                        onAddSuggestion(it)
                    }
                }

                is CreateCategoryData -> {
                    Suggestion(name = it.name) {
                        onAddSuggestion(it)
                    }
                }

                is AddNew -> {
                    AddNewButton {
                        onAddNew()
                    }
                }
            }
        }
    }
}

@Composable
private fun Suggestion(
    name: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.surfaceVariant, CircleShape)
            .clickable {
                onClick()
            },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(Modifier.width(16.dp))

        Icon(
            painter = painterResource(id = R.drawable.ic_plus),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onBackground
        )

        Spacer(Modifier.width(8.dp))

        Text(
            modifier = Modifier.padding(vertical = 16.dp),
            text = name,
            style = MaterialTheme.typography.bodyLarge.copy(
                color = MaterialTheme.colorScheme.onBackground,
                fontWeight = FontWeight.Bold
            )
        )

        Spacer(Modifier.width(32.dp))
    }
}

@Composable
private fun AddNewButton(
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .drawColoredShadow(color = MaterialTheme.colorScheme.inverseSurface)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.inverseSurface, CircleShape)
            .clickable {
                onClick()
            },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(Modifier.width(16.dp))

        Icon(
            painter = painterResource(id = R.drawable.ic_plus),
            tint = MaterialTheme.colorScheme.background,
            contentDescription = null
        )

        Spacer(Modifier.width(8.dp))

        Text(
            modifier = Modifier.padding(vertical = 16.dp),
            text = stringResource(R.string.add_new),
            style = MaterialTheme.typography.bodyLarge.copy(
                color = MaterialTheme.colorScheme.background,
                fontWeight = FontWeight.Bold
            )
        )

        Spacer(Modifier.width(32.dp))
    }
}

private class AddNew

@Preview
@Composable
private fun Preview() {
    IvyWalletComponentPreview {
        Suggestions(
            suggestions = listOf(
                previewAccount("Cash", Green.toArgb()),
                previewAccount("Bank", Red.toArgb()),
                previewAccount("Revolut", Ivy.toArgb())
            ),
            onAddSuggestion = { }
        ) {
        }
    }
}
