package com.ivy.planned.list

import androidx.compose.ui.platform.LocalLocale
import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.base.model.TransactionType
import com.ivy.base.time.utcDateTimeNow
import com.ivy.data.model.Account
import com.ivy.data.model.Category
import com.ivy.data.model.CategoryId
import com.ivy.data.model.IntervalType
import com.ivy.data.model.PlannedPaymentRule
import com.ivy.data.model.primitive.ColorInt
import com.ivy.data.model.primitive.NotBlankTrimmedString
import com.ivy.design.system.IvyTheme
import com.ivy.design.system.colors.ItemColors.Blue
import com.ivy.design.system.colors.ItemColors.Green
import com.ivy.design.system.colors.ItemColors.Orange
import com.ivy.design.system.colors.findContrastTextColor
import com.ivy.design.system.colors.toComposeColor
import com.ivy.navigation.IvyWalletPreview
import com.ivy.navigation.TransactionsScreen
import com.ivy.navigation.navigation
import com.ivy.planned.previewPlannedPaymentRule
import com.ivy.transactionlist.TypeAmountCurrency
import com.ivy.ui.LocalTimeConverter
import com.ivy.ui.R
import com.ivy.ui.component.PrimaryButton
import com.ivy.ui.component.getCustomIconIdS
import com.ivy.ui.period.forDisplay
import com.ivy.ui.previewAccount
import com.ivy.ui.time.formatLocal
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import java.time.LocalDateTime
import java.time.ZoneOffset
import java.util.Locale
import java.util.UUID

@SuppressLint("ComposeModifierMissing")
@Composable
fun LazyItemScope.PlannedPaymentCard(
    baseCurrency: String,
    categories: ImmutableList<Category>,
    accounts: ImmutableList<Account>,
    plannedPayment: PlannedPaymentRule,
    onClick: (PlannedPaymentRule) -> Unit,
) {
    Spacer(Modifier.height(12.dp))

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(MaterialTheme.shapes.large)
            .background(MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.shapes.large)
            .clickable {
                if (accounts.find { it.id.value == plannedPayment.account.value } != null) {
                    onClick(plannedPayment)
                }
            }
            .testTag("planned_payment_card")
    ) {
        val currency = accounts.find { it.id.value == plannedPayment.account.value }?.asset?.code ?: baseCurrency

        Spacer(Modifier.height(20.dp))

        PlannedPaymentHeaderRow(
            plannedPayment = plannedPayment,
            categories = categories,
            accounts = accounts
        )

        Spacer(Modifier.height(16.dp))

        RuleTextRow(
            oneTime = plannedPayment.oneTime,
            startDate = with(LocalTimeConverter.current) {
                plannedPayment.startDate?.toLocalDateTime()
            },
            intervalN = plannedPayment.intervalN,
            intervalType = plannedPayment.intervalType
        )

        if (plannedPayment.title != null) {
            Spacer(Modifier.height(8.dp))

            Text(
                modifier = Modifier.padding(horizontal = 24.dp),
                text = plannedPayment.title?.value.orEmpty(),
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            )
        }

        Spacer(Modifier.height(20.dp))

        TypeAmountCurrency(
            transactionType = plannedPayment.type,
            dueDate = null,
            currency = currency,
            amount = plannedPayment.amount.value
        )

        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun PlannedPaymentHeaderRow(
    plannedPayment: PlannedPaymentRule,
    categories: ImmutableList<Category>,
    accounts: ImmutableList<Account>
) {
    val nav = navigation()

    if (plannedPayment.type != TransactionType.TRANSFER) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(Modifier.width(20.dp))

            Icon(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.background, CircleShape),
                painter = painterResource(id = R.drawable.ic_planned_payments),
                tint = MaterialTheme.colorScheme.onBackground,
                contentDescription = null
            )

            Spacer(Modifier.width(12.dp))

            val category =
                plannedPayment.category?.value?.let { targetId -> categories.find { it.id.value == targetId } }
            if (category != null) {
                PrimaryButton(
                    iconTint = findContrastTextColor(category.color.value.toComposeColor()),
                    iconStart = getCustomIconIdS(
                        category.icon?.id,
                        R.drawable.ic_custom_category_s
                    ),
                    text = category.name.value,
                    containerColor = category.color.value.toComposeColor(),
                    textStyle = MaterialTheme.typography.labelMedium.copy(
                        color = findContrastTextColor(category.color.value.toComposeColor()),
                        fontWeight = FontWeight.ExtraBold
                    )
                ) {
                    nav.navigateTo(
                        TransactionsScreen(
                            accountId = null,
                            categoryId = category.id.value
                        )
                    )
                }

                Spacer(Modifier.width(12.dp))
            }

            val account = accounts.find { it.id.value == plannedPayment.account.value }
            PrimaryButton(
                containerColor = MaterialTheme.colorScheme.background,
                text = account?.name?.value ?: stringResource(R.string.deleted),
                iconTint = MaterialTheme.colorScheme.onBackground,
                iconStart = getCustomIconIdS(account?.icon?.id, R.drawable.ic_custom_account_s),
                textStyle = MaterialTheme.typography.labelMedium.copy(
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = FontWeight.ExtraBold
                )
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
private fun RuleTextRow(
    oneTime: Boolean,
    startDate: LocalDateTime?,
    intervalN: Int?,
    intervalType: IntervalType?
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(Modifier.width(24.dp))

        if (oneTime) {
            Text(
                text = stringResource(R.string.planned_for_uppercase),
                style = MaterialTheme.typography.labelMedium.copy(
                    color = IvyTheme.extraColors.warning,
                    fontWeight = FontWeight.SemiBold
                )
            )
            Text(
                modifier = Modifier.padding(bottom = 1.dp),
                text = startDate?.toLocalDate()?.formatLocal("dd MMM, yyyy")?.uppercase(Locale.getDefault())
                    ?: stringResource(R.string.null_text),
                style = MaterialTheme.typography.labelMedium.copy(
                    color = Orange,
                    fontWeight = FontWeight.ExtraBold
                )
            )
        } else {
            val startDateFormatted = startDate?.toLocalDate()?.formatLocal("MMM. dd")
                ?.uppercase(LocalLocale.current.platformLocale)
            Text(
                text = stringResource(R.string.starts_date, startDateFormatted ?: ""),
                style = MaterialTheme.typography.labelMedium.copy(
                    color = IvyTheme.extraColors.warning,
                    fontWeight = FontWeight.SemiBold
                )
            )
            val intervalTypeFormatted = intervalType?.forDisplay(intervalN ?: 0)
                ?.uppercase(LocalLocale.current.platformLocale)
            Text(
                modifier = Modifier.padding(bottom = 1.dp),
                text = stringResource(
                    R.string.repeats_every,
                    intervalN ?: 0,
                    intervalTypeFormatted ?: ""
                ),
                style = MaterialTheme.typography.labelMedium.copy(
                    color = Orange,
                    fontWeight = FontWeight.ExtraBold
                )
            )
        }

        Spacer(Modifier.width(24.dp))
    }
}

@Preview
@Composable
private fun Preview_oneTime() {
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
                Spacer(Modifier.height(68.dp))

                PlannedPaymentCard(
                    baseCurrency = "BGN",
                    categories = persistentListOf(food),
                    accounts = persistentListOf(cash),
                    plannedPayment = previewPlannedPaymentRule(
                        accountId = cash.id.value,
                        title = "Lidl pazar",
                        categoryId = food.id.value,
                        amount = 250.75,
                        startDate = com.ivy.ui.LocalTimeProvider.current.utcDateTimeNow().plusDays(
                            5
                        ).toInstant(ZoneOffset.UTC),
                        oneTime = true,
                        intervalType = null,
                        intervalN = null,
                        type = TransactionType.EXPENSE
                    )
                ) {}
            }
        }
    }
}

@Preview
@Composable
private fun Preview_recurring() {
    IvyWalletPreview {
        LazyColumn(Modifier.fillMaxSize()) {
            val account = previewAccount(name = "Revolut", Blue.toArgb())
            val shisha = Category(
                name = NotBlankTrimmedString.unsafe("Shisha"),
                color = ColorInt(Orange.toArgb()),
                icon = null,
                id = CategoryId(UUID.randomUUID()),
                orderNum = 0.0,
            )

            item {
                Spacer(Modifier.height(68.dp))

                PlannedPaymentCard(
                    baseCurrency = "BGN",
                    categories = persistentListOf(shisha),
                    accounts = persistentListOf(account),
                    plannedPayment = previewPlannedPaymentRule(
                        accountId = account.id.value,
                        title = "Tabu",
                        categoryId = shisha.id.value,
                        amount = 250.75,
                        startDate = com.ivy.ui.LocalTimeProvider.current.utcDateTimeNow().plusDays(
                            5
                        ).toInstant(ZoneOffset.UTC),
                        oneTime = false,
                        intervalType = IntervalType.MONTH,
                        intervalN = 1,
                        type = TransactionType.EXPENSE
                    )
                ) {}
            }
        }
    }
}

@Preview
@Composable
private fun Preview_recurringError() {
    IvyWalletPreview {
        LazyColumn(Modifier.fillMaxSize()) {
            val account = previewAccount(name = "Revolut", Blue.toArgb())
            val shisha = Category(
                name = NotBlankTrimmedString.unsafe("Shisha"),
                color = ColorInt(Orange.toArgb()),
                icon = null,
                id = CategoryId(UUID.randomUUID()),
                orderNum = 0.0,
            )

            item {
                Spacer(Modifier.height(68.dp))

                PlannedPaymentCard(
                    baseCurrency = "BGN",
                    categories = persistentListOf(shisha),
                    accounts = persistentListOf(account),
                    plannedPayment = previewPlannedPaymentRule(
                        accountId = account.id.value,
                        title = "Tabu",
                        categoryId = shisha.id.value,
                        amount = 250.75,
                        startDate = com.ivy.ui.LocalTimeProvider.current.utcDateTimeNow().plusDays(
                            5
                        ).toInstant(ZoneOffset.UTC),
                        oneTime = false,
                        intervalType = null,
                        intervalN = null,
                        type = TransactionType.EXPENSE
                    ),
                ) {}
            }
        }
    }
}
