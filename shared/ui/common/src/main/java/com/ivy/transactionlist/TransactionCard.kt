package com.ivy.transactionlist

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalLocale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.base.model.TransactionType
import com.ivy.base.time.utcDateNow
import com.ivy.base.time.utcDateTimeNow
import com.ivy.data.model.Account
import com.ivy.data.model.Category
import com.ivy.data.model.CategoryId
import com.ivy.data.model.Tag
import com.ivy.data.model.Transaction
import com.ivy.data.model.getToAccount
import com.ivy.data.model.getToValue
import com.ivy.data.model.primitive.ColorInt
import com.ivy.data.model.primitive.IconAsset
import com.ivy.data.model.primitive.NotBlankTrimmedString
import com.ivy.data.temp.migration.getAccountId
import com.ivy.data.temp.migration.getTransactionType
import com.ivy.data.temp.migration.getValue
import com.ivy.design.system.IvyTheme
import com.ivy.design.system.colors.Gradient
import com.ivy.design.system.colors.ItemColors.Blue
import com.ivy.design.system.colors.ItemColors.Green
import com.ivy.design.system.colors.ItemColors.GreenDark
import com.ivy.design.system.colors.ItemColors.IvyDark
import com.ivy.design.system.colors.ItemColors.Orange
import com.ivy.design.system.colors.IvyColors.White
import com.ivy.design.system.colors.findContrastTextColor
import com.ivy.design.system.colors.toComposeColor
import com.ivy.navigation.IvyWalletComponentPreview
import com.ivy.navigation.IvyWalletPreview
import com.ivy.navigation.Navigation
import com.ivy.navigation.TransactionsScreen
import com.ivy.navigation.navigation
import com.ivy.ui.LocalTimeConverter
import com.ivy.ui.LocalTimeFormatter
import com.ivy.ui.LocalTimeProvider
import com.ivy.ui.R
import com.ivy.ui.amount.format
import com.ivy.ui.component.AmountCurrency
import com.ivy.ui.component.ItemIconSDefaultIcon
import com.ivy.ui.component.PrimaryButton
import com.ivy.ui.component.SecondaryButton
import com.ivy.ui.currency.IvyCurrency
import com.ivy.ui.model.AppBaseData
import com.ivy.ui.previewAccount
import com.ivy.ui.time.TimeFormatter
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import java.time.LocalDateTime
import java.time.ZoneOffset
import java.util.UUID

@Suppress("CyclomaticComplexMethod", "LongMethod")
@Composable
fun TransactionCard(
    baseData: AppBaseData,
    transaction: Transaction,
    shouldShowAccountSpecificColorInTransactions: Boolean,
    onPayOrGet: (Transaction) -> Unit,
    modifier: Modifier = Modifier,
    onSkipTransaction: (Transaction) -> Unit = {},
    tags: ImmutableList<Tag> = persistentListOf(),
    onClick: (Transaction) -> Unit,
) {
    val dueDate = transaction.time.takeIf { !transaction.settled }
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .padding(top = 12.dp)
            .testTag("transaction_card"),
        onClick = {
            if (baseData.accounts.find { it.id.value == transaction.getAccountId() } != null) {
                onClick(transaction)
            }
        },
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
    ) {
        // TODO: Optimize this
        val transactionCurrency =
            baseData.accounts.find { it.id.value == transaction.getAccountId() }?.asset?.code
                ?: baseData.baseCurrency

        val toAccountCurrency =
            baseData.accounts.find { it.id.value == transaction.getToAccount()?.value }?.asset?.code
                ?: baseData.baseCurrency

        Spacer(Modifier.height(20.dp))

        TransactionHeaderRow(
            transaction = transaction,
            categories = baseData.categories,
            accounts = baseData.accounts,
            shouldShowAccountSpecificColorInTransactions = shouldShowAccountSpecificColorInTransactions
        )

        if (dueDate != null) {
            Spacer(Modifier.height(12.dp))
            val timeFormatter = LocalTimeFormatter.current
            val timeProvider = LocalTimeProvider.current
            Text(
                modifier = Modifier.padding(horizontal = 24.dp),
                text = stringResource(
                    R.string.due_on,
                    with(timeFormatter) {
                        dueDate.formatLocal(
                            TimeFormatter.Style.DateOnly(
                                includeWeekDay = true
                            )
                        )
                    }
                ).uppercase(),
                style = MaterialTheme.typography.labelMedium.copy(
                    color = if (dueDate.isAfter(timeProvider.utcNow())) {
                        IvyTheme.extraColors.warning
                    } else {
                        MaterialTheme.colorScheme.outline
                    },
                    fontWeight = FontWeight.Bold
                )
            )
        }

        if (transaction.title != null) {
            Spacer(
                Modifier.height(
                    if (dueDate != null) 8.dp else 12.dp
                )
            )
            Text(
                modifier = Modifier.padding(horizontal = 24.dp),
                text = transaction.title?.value.orEmpty(),
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            )
        }

        val description = getTransactionDescription(transaction)
        if (!description.isNullOrBlank()) {
            Spacer(Modifier.height(if (transaction.title != null) 4.dp else 8.dp))
            Text(
                text = description,
                modifier = Modifier.padding(horizontal = 24.dp),
                style = MaterialTheme.typography.labelMedium.copy(
                    color = MaterialTheme.colorScheme.outline,
                    fontWeight = FontWeight.Bold
                ),
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
        }

        if (dueDate != null) {
            Spacer(Modifier.height(12.dp))
        } else {
            Spacer(Modifier.height(16.dp))
        }

        TypeAmountCurrency(
            transactionType = transaction.getTransactionType(),
            dueDate = with(LocalTimeConverter.current) {
                dueDate?.toLocalDateTime()
            },
            currency = transactionCurrency,
            amount = transaction.getValue().toDouble()
        )

        if (transaction.getTransactionType() == TransactionType.TRANSFER && toAccountCurrency != transactionCurrency) {
            Text(
                modifier = Modifier.padding(start = 68.dp),
                text = "${
                    (transaction.getToValue()?.amount?.value ?: transaction.getValue().toDouble())
                        .format(IvyCurrency.getDecimalPlaces(toAccountCurrency))
                } $toAccountCurrency",
                style = MaterialTheme.typography.bodyLarge.copy(
                    color = MaterialTheme.colorScheme.outline,
                    fontWeight = FontWeight.Normal
                )
            )
        }

        if (dueDate != null) {
            // Pay/Get button
            Spacer(Modifier.height(16.dp))
            val isExpense = transaction.getTransactionType() == TransactionType.EXPENSE
            Row {
                SecondaryButton(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 24.dp),
                    text = stringResource(R.string.skip),
                    containerColor = MaterialTheme.colorScheme.background,
                ) {
                    onSkipTransaction(transaction)
                }

                Spacer(Modifier.width(8.dp))

                PrimaryButton(
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 24.dp),
                    text = if (isExpense) stringResource(R.string.pay) else stringResource(R.string.get),
                    containerColor = if (isExpense) {
                        MaterialTheme.colorScheme.onBackground
                    } else {
                        IvyTheme.extraColors.income
                    },
                    textStyle = MaterialTheme.typography.bodyLarge.copy(
                        color = if (isExpense) MaterialTheme.colorScheme.background else White,
                        fontWeight = FontWeight.Bold
                    )
                ) {
                    onPayOrGet(transaction)
                }
            }
        }

        if (tags.isNotEmpty()) {
            TransactionTags(tags)
        }

        Spacer(Modifier.height(20.dp))
    }
}

@Composable
private fun ColumnScope.TransactionTags(tags: ImmutableList<Tag>) {
    Spacer(Modifier.height(12.dp))

    LazyRow(
        modifier = Modifier.padding(horizontal = 24.dp)
    ) {
        item {
            // Tag Text
            Text(
                text = "Tags:",
                style = MaterialTheme.typography.labelMedium.copy(
                    color = MaterialTheme.colorScheme.outline,
                    fontWeight = FontWeight.Normal
                )
            )

            Spacer(modifier = Modifier.width(8.dp))
        }

        items(tags, key = { it.id.value }) { tag ->
            Text(
                text = "#${tag.name}",
                style = MaterialTheme.typography.labelMedium.copy(
                    color = MaterialTheme.colorScheme.tertiary,
                    fontWeight = FontWeight.Normal
                )
            )
            Spacer(modifier = Modifier.width(6.dp))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TransactionHeaderRow(
    transaction: Transaction,
    categories: List<Category>,
    accounts: List<Account>,
    shouldShowAccountSpecificColorInTransactions: Boolean,
) {
    val nav = navigation()

    val category = categories.find { it.id.value == transaction.category?.value }

    if (transaction.getTransactionType() == TransactionType.TRANSFER) {
        Column(
            modifier = Modifier.padding(horizontal = 20.dp),
        ) {
            if (category != null) {
                CategoryBadgeDisplay(category, nav)
                Spacer(modifier = Modifier.height(8.dp))
            }
            TransferHeader(
                accounts = accounts,
                transaction = transaction,
                shouldShowAccountSpecificColorInTransactions = shouldShowAccountSpecificColorInTransactions
            )
        }
    } else {
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (category != null) {
                CategoryBadgeDisplay(category, nav)
            }

            val account = accounts.find { it.id.value == transaction.getAccountId() }

            val accountBackgroundColor = if (shouldShowAccountSpecificColorInTransactions) {
                account?.color?.value?.toComposeColor() ?: MaterialTheme.colorScheme.background
            } else {
                MaterialTheme.colorScheme.background
            }

            TransactionBadge(
                text = account?.name?.value ?: stringResource(R.string.deleted),
                backgroundColor = accountBackgroundColor,
                icon = account?.icon?.id,
                defaultIcon = R.drawable.ic_custom_account_s
            ) {
                account?.let {
                    nav.navigateTo(
                        TransactionsScreen(
                            accountId = account.id.value,
                            categoryId = null
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun CategoryBadgeDisplay(
    category: Category,
    nav: Navigation,
) {
    TransactionBadge(
        text = category.name.value,
        backgroundColor = category.color.value.toComposeColor(),
        icon = category.icon?.id,
        defaultIcon = R.drawable.ic_custom_category_s
    ) {
        // Navigation logic
        nav.navigateTo(
            TransactionsScreen(
                accountId = null,
                categoryId = category.id.value
            )
        )
    }
}

@Composable
private fun getTransactionDescription(transaction: Transaction): String? {
    val paidFor = with(LocalTimeConverter.current) {
        transaction.metadata.paidForDateTime?.toLocalDateTime()
    }
    return when {
        transaction.description != null -> transaction.description?.value
        transaction.metadata.recurringRuleId != null &&
            transaction.settled &&
            paidFor != null -> {
            stringResource(
                R.string.bill_paid,
                paidFor.month.name.lowercase().replaceFirstChar { it.titlecase(LocalLocale.current.platformLocale) },
                paidFor.year.toString()
            )
        }

        else -> null
    }
}

@Composable
private fun TransactionBadge(
    text: String,
    backgroundColor: Color,
    icon: String?,
    @DrawableRes
    defaultIcon: Int,

    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier,
        onClick = onClick,
        shape = CircleShape,
        color = backgroundColor,
    ) {
        Row(
            modifier = Modifier.padding(end = 10.dp),
            verticalAlignment = Alignment.CenterVertically

        ) {
            Spacer(Modifier.width(width = 8.dp))

            val contrastColor = findContrastTextColor(backgroundColor)

            ItemIconSDefaultIcon(
                iconName = icon,
                defaultIcon = defaultIcon,
                tint = contrastColor
            )

            Spacer(Modifier.width(width = 4.dp))

            Text(
                text = text,
                style = MaterialTheme.typography.labelMedium.copy(
                    color = contrastColor,
                    fontWeight = FontWeight.ExtraBold
                )
            )

            Spacer(Modifier.width(width = 20.dp))
        }
    }
}

private const val TransferHeaderGradientThreshold = 0.35f

@Composable
private fun TransferHeader(
    accounts: List<Account>,
    transaction: Transaction,
    shouldShowAccountSpecificColorInTransactions: Boolean
) {
    val account = remember(accounts, transaction) {
        accounts.find { transaction.getAccountId() == it.id.value }
    }
    val toAccount = remember(accounts, transaction) {
        accounts.find { transaction.getToAccount()?.value == it.id.value }
    }

    Row(
        modifier = Modifier
            .then(
                if (shouldShowAccountSpecificColorInTransactions && account != null && toAccount != null) {
                    Modifier
                        .background(
                            brush = Brush.horizontalGradient(
                                0f to account.color.value.toComposeColor(),
                                (TransferHeaderGradientThreshold) to account.color.value.toComposeColor(),
                                (1f - TransferHeaderGradientThreshold) to toAccount.color.value.toComposeColor(),
                                1f to toAccount.color.value.toComposeColor()
                            ),
                            shape = CircleShape
                        )
                } else {
                    Modifier.background(MaterialTheme.colorScheme.background, CircleShape)
                }
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(Modifier.width(8.dp))

        val accountContrastColor =
            if (shouldShowAccountSpecificColorInTransactions && account != null) {
                findContrastTextColor(account.color.value.toComposeColor())
            } else {
                MaterialTheme.colorScheme.onBackground
            }

        ItemIconSDefaultIcon(
            iconName = account?.icon?.id,
            defaultIcon = R.drawable.ic_custom_account_s,
            tint = accountContrastColor
        )

        Spacer(Modifier.width(4.dp))

        Text(
            modifier = Modifier
                .padding(vertical = 8.dp),
            // used toString() in case of null
            text = account?.name.toString(),
            style = MaterialTheme.typography.labelMedium.copy(
                fontWeight = FontWeight.ExtraBold,
                color = accountContrastColor
            )
        )

        Spacer(Modifier.width(12.dp))

        Icon(
            painter = painterResource(id = R.drawable.ic_arrow_right),
            tint = accountContrastColor,
            contentDescription = null
        )

        Spacer(Modifier.width(12.dp))

        val toAccountContrastColor =
            if (shouldShowAccountSpecificColorInTransactions && toAccount != null) {
                findContrastTextColor(toAccount.color.value.toComposeColor())
            } else {
                MaterialTheme.colorScheme.onBackground
            }

        ItemIconSDefaultIcon(
            iconName = toAccount?.icon?.id,
            defaultIcon = R.drawable.ic_custom_account_s,
            tint = toAccountContrastColor
        )

        Spacer(Modifier.width(4.dp))

        Text(
            modifier = Modifier
                .padding(vertical = 8.dp),
            // used toString() in case of null
            text = toAccount?.name.toString(),
            style = MaterialTheme.typography.labelMedium.copy(
                fontWeight = FontWeight.ExtraBold,
                color = toAccountContrastColor
            )
        )

        Spacer(Modifier.width(20.dp))
    }
}

@Composable
fun TypeAmountCurrency(
    transactionType: TransactionType,
    dueDate: LocalDateTime?,
    currency: String,
    amount: Double,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.testTag("type_amount_currency"),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(Modifier.width(24.dp))

        val style = when (transactionType) {
            TransactionType.INCOME -> {
                AmountTypeStyle(
                    icon = R.drawable.ic_income,
                    gradient = Gradient.solid(IvyTheme.extraColors.income),
                    iconTint = White,
                    textColor = IvyTheme.extraColors.income
                )
            }

            TransactionType.EXPENSE -> {
                when {
                    dueDate != null && dueDate.isAfter(LocalTimeProvider.current.utcDateTimeNow()) -> {
                        // Upcoming Expense
                        AmountTypeStyle(
                            icon = R.drawable.ic_expense,
                            gradient = Gradient.solid(IvyTheme.extraColors.warning),
                            iconTint = White,
                            textColor = IvyTheme.extraColors.warning
                        )
                    }

                    dueDate != null && dueDate.isBefore(LocalTimeProvider.current.utcDateNow().atStartOfDay()) -> {
                        // Overdue Expense
                        AmountTypeStyle(
                            icon = R.drawable.ic_overdue,
                            gradient = Gradient.solid(IvyTheme.extraColors.expense),
                            iconTint = White,
                            textColor = IvyTheme.extraColors.expense
                        )
                    }

                    else -> {
                        // Normal Expense
                        AmountTypeStyle(
                            icon = R.drawable.ic_expense,
                            gradient = Gradient.black(),
                            iconTint = White,
                            textColor = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
            }

            TransactionType.TRANSFER -> {
                // Transfer
                AmountTypeStyle(
                    icon = R.drawable.ic_transfer,
                    gradient = Gradient.solid(MaterialTheme.colorScheme.primary),
                    iconTint = White,
                    textColor = MaterialTheme.colorScheme.primary
                )
            }
        }

        Icon(
            modifier = Modifier
                .background(SolidColor(style.gradient.startColor), CircleShape),
            painter = painterResource(id = style.icon),
            tint = style.iconTint,
            contentDescription = null
        )

        Spacer(Modifier.width(12.dp))

        AmountCurrency(
            amount = amount,
            currency = currency,
            textColor = style.textColor
        )

        Spacer(Modifier.width(24.dp))
    }
}

private data class AmountTypeStyle(
    @DrawableRes val icon: Int,
    val gradient: Gradient,
    val iconTint: Color,
    val textColor: Color
)

@Preview
@Composable
private fun PreviewUpcomingExpense() {
    IvyWalletPreview {
        LazyColumn(Modifier.fillMaxSize()) {
            val cash = previewAccount(name = "Cash", color = Green.toArgb())
            val food = Category(
                name = NotBlankTrimmedString.unsafe("Food"),
                color = ColorInt(Blue.toArgb()),
                icon = null,
                id = CategoryId(UUID.randomUUID()),
                orderNum = 0.0,
            )

            item {
                TransactionCard(
                    baseData = AppBaseData(
                        baseCurrency = "BGN",
                        categories = persistentListOf(food),
                        accounts = persistentListOf(cash)
                    ),
                    transaction = previewTransaction(
                        accountId = cash.id.value,
                        title = "Lidl pazar",
                        categoryId = food.id.value,
                        amount = 250.75.toBigDecimal(),
                        dueDate = LocalTimeProvider.current.utcDateTimeNow().plusDays(5).toInstant(ZoneOffset.UTC),
                        dateTime = null,
                        type = TransactionType.EXPENSE,
                    ),
                    shouldShowAccountSpecificColorInTransactions = false,
                    onPayOrGet = {},
                ) {
                }
            }
        }
    }
}

@Preview
@Composable
private fun PreviewUpcomingExpenseBadgeSecondRow() {
    IvyWalletPreview {
        LazyColumn(Modifier.fillMaxSize()) {
            val cash = previewAccount(name = "Cash", color = Green.toArgb())
            val food = Category(
                name = NotBlankTrimmedString.unsafe("Food-Travel-Entertaiment-Food"),
                color = ColorInt(Blue.toArgb()),
                icon = null,
                id = CategoryId(UUID.randomUUID()),
                orderNum = 0.0,
            )

            item {
                TransactionCard(
                    baseData = AppBaseData(
                        baseCurrency = "BGN",
                        categories = persistentListOf(food),
                        accounts = persistentListOf(cash)
                    ),
                    transaction = previewTransaction(
                        accountId = cash.id.value,
                        title = "Lidl pazar",
                        categoryId = food.id.value,
                        amount = 250.75.toBigDecimal(),
                        dueDate = LocalTimeProvider.current.utcDateTimeNow().plusDays(5).toInstant(ZoneOffset.UTC),
                        dateTime = null,
                        type = TransactionType.EXPENSE,
                    ),
                    shouldShowAccountSpecificColorInTransactions = false,
                    onPayOrGet = {},
                ) {
                }
            }
        }
    }
}

@Preview
@Composable
private fun PreviewOverdueExpense() {
    IvyWalletPreview {
        LazyColumn(Modifier.fillMaxSize()) {
            val cash = previewAccount(name = "Cash", color = Green.toArgb())
            val food = Category(
                name = NotBlankTrimmedString.unsafe("Rent"),
                color = ColorInt(Green.toArgb()),
                icon = null,
                id = CategoryId(UUID.randomUUID()),
                orderNum = 0.0,
            )

            item {
                TransactionCard(
                    baseData = AppBaseData(
                        baseCurrency = "BGN",
                        categories = persistentListOf(food),
                        accounts = persistentListOf(cash)
                    ),
                    transaction = previewTransaction(
                        accountId = cash.id.value,
                        title = "Rent",
                        categoryId = food.id.value,
                        amount = 500.0.toBigDecimal(),
                        dueDate = LocalTimeProvider.current.utcDateTimeNow().minusDays(5).toInstant(ZoneOffset.UTC),
                        dateTime = null,
                        type = TransactionType.EXPENSE
                    ),
                    shouldShowAccountSpecificColorInTransactions = false,
                    onPayOrGet = {},
                ) {
                }
            }
        }
    }
}

@Preview
@Composable
private fun PreviewNormalExpense() {
    IvyWalletPreview {
        LazyColumn(Modifier.fillMaxSize()) {
            val cash = previewAccount(name = "Cash", color = Green.toArgb())
            val food = Category(
                name = NotBlankTrimmedString.unsafe("Bitovi"),
                color = ColorInt(Orange.toArgb()),
                icon = IconAsset.unsafe("groceries"),
                id = CategoryId(UUID.randomUUID()),
                orderNum = 0.0,
            )

            item {
                TransactionCard(
                    baseData = AppBaseData(
                        baseCurrency = "BGN",
                        categories = persistentListOf(food),
                        accounts = persistentListOf(cash)
                    ),
                    transaction = previewTransaction(
                        accountId = cash.id.value,
                        title = "Близкия магазин",
                        categoryId = food.id.value,
                        amount = 32.51.toBigDecimal(),
                        dateTime = LocalTimeProvider.current.utcDateTimeNow().toInstant(ZoneOffset.UTC),
                        type = TransactionType.EXPENSE
                    ),
                    shouldShowAccountSpecificColorInTransactions = false,
                    onPayOrGet = {},
                ) {
                }
            }
        }
    }
}

@Preview
@Composable
private fun PreviewIncome() {
    IvyWalletPreview {
        LazyColumn(Modifier.fillMaxSize()) {
            val cash = previewAccount(name = "DSK Bank", color = Green.toArgb())
            val category = Category(
                name = NotBlankTrimmedString.unsafe("Salary"),
                color = ColorInt(GreenDark.toArgb()),
                icon = null,
                id = CategoryId(UUID.randomUUID()),
                orderNum = 0.0,
            )

            item {
                TransactionCard(
                    baseData = AppBaseData(
                        baseCurrency = "BGN",
                        categories = persistentListOf(category),
                        accounts = persistentListOf(cash)
                    ),
                    transaction = previewTransaction(
                        accountId = cash.id.value,
                        title = "Qredo Salary May",
                        categoryId = category.id.value,
                        amount = 8049.70.toBigDecimal(),
                        dateTime = LocalTimeProvider.current.utcDateTimeNow().toInstant(ZoneOffset.UTC),
                        type = TransactionType.INCOME
                    ),
                    shouldShowAccountSpecificColorInTransactions = false,
                    onPayOrGet = {},
                ) {
                }
            }
        }
    }
}

@Preview
@Composable
private fun PreviewTransfer() {
    IvyWalletPreview {
        LazyColumn(Modifier.fillMaxSize()) {
            val acc1 = previewAccount(name = "DSK Bank", color = Green.toArgb(), icon = "bank")
            val acc2 = previewAccount(name = "Revolut", color = IvyDark.toArgb(), icon = "revolut")

            item {
                TransactionCard(
                    baseData = AppBaseData(
                        baseCurrency = "BGN",
                        categories = persistentListOf(),
                        accounts = persistentListOf(acc1, acc2)
                    ),
                    transaction = previewTransaction(
                        accountId = acc1.id.value,
                        toAccountId = acc2.id.value,
                        title = "Top-up revolut",
                        amount = 1000.0.toBigDecimal(),
                        dateTime = LocalTimeProvider.current.utcDateTimeNow().toInstant(ZoneOffset.UTC),
                        type = TransactionType.TRANSFER
                    ),
                    shouldShowAccountSpecificColorInTransactions = false,
                    onPayOrGet = {},
                ) {
                }
            }
        }
    }
}

@Preview
@Composable
private fun PreviewTransfer_differentCurrency() {
    IvyWalletPreview {
        LazyColumn(Modifier.fillMaxSize()) {
            val acc1 = previewAccount(name = "DSK Bank", color = Green.toArgb(), icon = "bank")
            val acc2 = previewAccount(
                name = "Revolut",
                currency = "EUR",
                color = IvyDark.toArgb(),
                icon = "revolut"
            )

            item {
                TransactionCard(
                    baseData = AppBaseData(
                        baseCurrency = "BGN",
                        categories = persistentListOf(),
                        accounts = persistentListOf(acc1, acc2)
                    ),
                    transaction = previewTransaction(
                        accountId = acc1.id.value,
                        toAccountId = acc2.id.value,
                        title = "Top-up revolut",
                        amount = 1000.0.toBigDecimal(),
                        toAmount = 510.toBigDecimal(),
                        dateTime = LocalTimeProvider.current.utcDateTimeNow().toInstant(ZoneOffset.UTC),
                        type = TransactionType.TRANSFER
                    ),
                    shouldShowAccountSpecificColorInTransactions = true,
                    onPayOrGet = {},
                ) {
                }
            }
        }
    }
}

@Preview
@Composable
private fun TypeAmountCurrencyPreview() {
    IvyWalletComponentPreview(modifier = Modifier.padding(16.dp)) {
        TypeAmountCurrency(transactionType = TransactionType.EXPENSE, dueDate = null, currency = "USD", amount = 32.51)
    }
}

@Preview
@Composable
private fun CategoryBadgeDisplayPreview() {
    IvyWalletComponentPreview(modifier = Modifier.padding(16.dp)) {
        CategoryBadgeDisplay(
            category = Category(
                name = NotBlankTrimmedString.unsafe("Groceries"),
                color = ColorInt(Orange.toArgb()),
                icon = null,
                id = CategoryId(UUID(0, 1)),
                orderNum = 0.0,
            ),
            nav = Navigation(),
        )
    }
}
