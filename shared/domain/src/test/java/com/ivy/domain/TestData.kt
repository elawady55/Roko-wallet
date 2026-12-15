package com.ivy.domain

import com.ivy.data.model.Account
import com.ivy.data.model.AccountId
import com.ivy.data.model.CategoryId
import com.ivy.data.model.Expense
import com.ivy.data.model.Income
import com.ivy.data.model.PositiveValue
import com.ivy.data.model.TransactionId
import com.ivy.data.model.TransactionMetadata
import com.ivy.data.model.Transfer
import com.ivy.data.model.primitive.AssetCode
import com.ivy.data.model.primitive.ColorInt
import com.ivy.data.model.primitive.NotBlankTrimmedString
import com.ivy.data.model.primitive.PositiveDouble
import java.time.Instant
import java.util.UUID

/** Plain builders for domain models in unit tests. */
object TestData {
    val Now: Instant = Instant.parse("2024-06-15T12:00:00Z")

    fun account(
        currency: String = "USD",
        includeInBalance: Boolean = true,
        id: UUID = UUID.randomUUID(),
        name: String = "Account",
    ): Account = Account(
        id = AccountId(id),
        name = NotBlankTrimmedString.unsafe(name),
        asset = AssetCode.unsafe(currency),
        color = ColorInt(0),
        icon = null,
        includeInBalance = includeInBalance,
        orderNum = 0.0,
    )

    fun value(amount: Double, currency: String = "USD"): PositiveValue = PositiveValue(
        amount = PositiveDouble.unsafe(amount),
        asset = AssetCode.unsafe(currency),
    )

    private val NoMetadata = TransactionMetadata(
        recurringRuleId = null,
        paidForDateTime = null,
        loanId = null,
        loanRecordId = null,
    )

    fun income(
        amount: Double,
        account: Account,
        time: Instant = Now,
        settled: Boolean = true,
        category: CategoryId? = null,
        title: String? = null,
    ): Income = Income(
        id = TransactionId(UUID.randomUUID()),
        title = title?.let(NotBlankTrimmedString::unsafe),
        description = null,
        category = category,
        time = time,
        settled = settled,
        metadata = NoMetadata,
        tags = emptyList(),
        value = value(amount, account.asset.code),
        account = account.id,
    )

    fun expense(
        amount: Double,
        account: Account,
        time: Instant = Now,
        settled: Boolean = true,
        category: CategoryId? = null,
        title: String? = null,
    ): Expense = Expense(
        id = TransactionId(UUID.randomUUID()),
        title = title?.let(NotBlankTrimmedString::unsafe),
        description = null,
        category = category,
        time = time,
        settled = settled,
        metadata = NoMetadata,
        tags = emptyList(),
        value = value(amount, account.asset.code),
        account = account.id,
    )

    fun transfer(
        amount: Double,
        from: Account,
        to: Account,
        toAmount: Double = amount,
        time: Instant = Now,
        settled: Boolean = true,
        category: CategoryId? = null,
    ): Transfer = Transfer(
        id = TransactionId(UUID.randomUUID()),
        title = null,
        description = null,
        category = category,
        time = time,
        settled = settled,
        metadata = NoMetadata,
        tags = emptyList(),
        fromAccount = from.id,
        fromValue = value(amount, from.asset.code),
        toAccount = to.id,
        toValue = value(toAmount, to.asset.code),
    )
}
