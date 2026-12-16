package com.ivy.common

import androidx.compose.ui.platform.LocalLocale
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.isImeVisible
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.ivy.design.system.IvyTheme
import com.ivy.navigation.IvyWalletPreview
import com.ivy.ui.R
import com.ivy.ui.component.IvySearchField
import com.ivy.ui.currency.IvyCurrency
import java.util.Locale

/**
 * Searchable Material3 list of currencies with the current choice shown on top
 * (hidden while the keyboard is open). [onSelectedCurrencyChanged] gets every pick.
 */
@Suppress("ParameterNaming")
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CurrencyPicker(
    initialSelectedCurrency: IvyCurrency?,
    modifier: Modifier = Modifier,
    preselectedCurrency: IvyCurrency = IvyCurrency.getDefault(),
    bottomPadding: Dp = 0.dp,
    onSelectedCurrencyChanged: (IvyCurrency) -> Unit,
) {
    var preselected by remember { mutableStateOf(initialSelectedCurrency == null) }
    var selectedCurrency by remember { mutableStateOf(initialSelectedCurrency ?: preselectedCurrency) }
    var search by remember { mutableStateOf(TextFieldValue("")) }

    Column(modifier = modifier) {
        if (!WindowInsets.isImeVisible) {
            SelectedCurrencyCard(currency = selectedCurrency, preselected = preselected)
            Spacer(Modifier.height(16.dp))
        }
        IvySearchField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            value = search,
            hint = stringResource(R.string.search_currency),
            focus = false
        ) {
            search = it
        }
        Spacer(Modifier.height(8.dp))
        CurrencyList(
            query = search.text.lowercase(LocalLocale.current.platformLocale),
            selectedCurrency = selectedCurrency,
            bottomPadding = bottomPadding,
        ) {
            preselected = false
            selectedCurrency = it
            onSelectedCurrencyChanged(it)
        }
    }
}

@Composable
private fun SelectedCurrencyCard(
    currency: IvyCurrency,
    preselected: Boolean,
) {
    val container = if (preselected) IvyTheme.extraColors.income else MaterialTheme.colorScheme.primary
    val content = if (preselected) IvyTheme.extraColors.onIncome else MaterialTheme.colorScheme.onPrimary
    Card(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = container, contentColor = content),
    ) {
        ListItem(
            headlineContent = { Text(text = currency.code, fontWeight = FontWeight.ExtraBold) },
            supportingContent = { Text(text = currency.name) },
            trailingContent = {
                Text(
                    text = if (preselected) {
                        stringResource(R.string.pre_selected)
                    } else {
                        stringResource(R.string.selected_text)
                    }
                )
            },
            leadingContent = { Icon(painter = painterResource(R.drawable.ic_check), contentDescription = null) },
            colors = ListItemDefaults.colors(
                containerColor = container,
                headlineColor = content,
                supportingColor = content,
                trailingIconColor = content,
                leadingIconColor = content,
            ),
        )
    }
}

private sealed interface CurrencyListItem {
    data class Header(val letter: String) : CurrencyListItem
    data class Currency(val currency: IvyCurrency) : CurrencyListItem
}

@Suppress("ParameterNaming")
@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun CurrencyList(
    query: String,
    selectedCurrency: IvyCurrency,
    bottomPadding: Dp,
    onCurrencySelected: (IvyCurrency) -> Unit,
) {
    val cryptoLabel = stringResource(R.string.crypto)
    val items = remember(query, cryptoLabel) {
        val currencies = IvyCurrency.getAvailable()
            .filter {
                query.isBlank() ||
                    it.code.lowercase(Locale.getDefault()).startsWith(query) ||
                    it.name.lowercase(Locale.getDefault()).startsWith(query)
            }
            .sortedBy { it.code }
            .sortedBy { it.isCrypto }
        buildList {
            var lastHeader: String? = null
            for (currency in currencies) {
                val header = if (currency.isCrypto) cryptoLabel else currency.code.first().toString()
                if (header != lastHeader) {
                    add(CurrencyListItem.Header(header))
                    lastHeader = header
                }
                add(CurrencyListItem.Currency(currency))
            }
        }
    }
    LazyColumn(contentPadding = PaddingValues(bottom = bottomPadding)) {
        items(items) { item ->
            when (item) {
                is CurrencyListItem.Header -> Text(
                    modifier = Modifier.padding(start = 32.dp, top = 16.dp, bottom = 4.dp),
                    text = item.letter,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.outline,
                )
                is CurrencyListItem.Currency -> {
                    val selected = item.currency == selectedCurrency
                    ListItem(
                        modifier = Modifier
                            .padding(horizontal = 16.dp, vertical = 4.dp)
                            .clip(MaterialTheme.shapes.large)
                            .clickable { onCurrencySelected(item.currency) }
                            .testTag("currency_${item.currency.code}"),
                        headlineContent = { Text(text = item.currency.code, fontWeight = FontWeight.ExtraBold) },
                        supportingContent = { Text(text = item.currency.name) },
                        trailingContent = if (selected) {
                            { Icon(painter = painterResource(R.drawable.ic_check), contentDescription = null) }
                        } else {
                            null
                        },
                        colors = ListItemDefaults.colors(
                            containerColor = if (selected) {
                                MaterialTheme.colorScheme.primaryContainer
                            } else {
                                MaterialTheme.colorScheme.surfaceVariant
                            },
                        ),
                        tonalElevation = 0.dp,
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun Preview() {
    IvyWalletPreview {
        CurrencyPicker(initialSelectedCurrency = null) {}
    }
}
