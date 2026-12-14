package com.ivy.transactionlist

import com.ivy.base.model.TransactionType
import com.ivy.data.model.AccountId
import com.ivy.data.model.CategoryId
import com.ivy.data.model.Expense
import com.ivy.data.model.Income
import com.ivy.data.model.PositiveValue
import com.ivy.data.model.Transaction
import com.ivy.data.model.TransactionId
import com.ivy.data.model.TransactionMetadata
import com.ivy.data.model.Transfer
import com.ivy.data.model.primitive.AssetCode
import com.ivy.data.model.primitive.NotBlankTrimmedString
import com.ivy.data.model.primitive.PositiveDouble
import java.math.BigDecimal
import java.time.Instant
import java.util.UUID

/**
 * Builds a domain [Transaction] from plain values. For previews only.
 * A [dueDate] without [dateTime] makes a planned (not yet paid) transaction.
 */
@Suppress("LongParameterList")
fun previewTransaction(
    accountId: UUID,
    type: TransactionType,
    amount: BigDecimal,
    title: String? = null,
    description: String? = null,
    categoryId: UUID? = null,
    dateTime: Instant? = null,
    dueDate: Instant? = null,
    toAccountId: UUID? = null,
    toAmount: BigDecimal = amount,
    id: UUID = UUID.randomUUID(),
): Transaction {
    val value = PositiveValue(PositiveDouble.unsafe(amount.toDouble()), AssetCode.USD)
    val transactionId = TransactionId(id)
    val notBlankTitle = title?.let(NotBlankTrimmedString::unsafe)
    val notBlankDescription = description?.let(NotBlankTrimmedString::unsafe)
    val category = categoryId?.let(::CategoryId)
    val time = dateTime ?: dueDate ?: Instant.EPOCH
    val settled = dateTime != null || dueDate == null
    val metadata = TransactionMetadata(recurringRuleId = null, paidForDateTime = null, loanRecordId = null)
    return when (type) {
        TransactionType.INCOME -> Income(
            id = transactionId, title = notBlankTitle, description = notBlankDescription,
            category = category, time = time, settled = settled, metadata = metadata,
            tags = emptyList(), value = value, account = AccountId(accountId),
        )
        TransactionType.EXPENSE -> Expense(
            id = transactionId, title = notBlankTitle, description = notBlankDescription,
            category = category, time = time, settled = settled, metadata = metadata,
            tags = emptyList(), value = value, account = AccountId(accountId),
        )
        TransactionType.TRANSFER -> Transfer(
            id = transactionId, title = notBlankTitle, description = notBlankDescription,
            category = category, time = time, settled = settled, metadata = metadata,
            tags = emptyList(), fromAccount = AccountId(accountId), fromValue = value,
            toAccount = AccountId(requireNotNull(toAccountId)),
            toValue = PositiveValue(PositiveDouble.unsafe(toAmount.toDouble()), AssetCode.USD),
        )
    }
}
