package com.ivy.transaction

import com.ivy.base.model.TransactionType
import com.ivy.data.db.entity.TransactionEntity
import com.ivy.data.model.TagId
import com.ivy.data.model.Transaction
import com.ivy.data.repository.mapper.TransactionMapper
import java.math.BigDecimal
import java.time.Instant
import java.util.UUID

/**
 * The transaction being edited. Unlike the domain [Transaction] it can be incomplete
 * (zero amount, a transfer without a destination yet) while the user fills the form.
 * It becomes a domain [Transaction] only when saved, through [toDomain].
 */
@Suppress("DataClassTypedIDs", "DataClassDefaultValues")
data class EditTransactionDraft(
    val accountId: UUID,
    val type: TransactionType,
    val amount: BigDecimal,
    val toAccountId: UUID? = null,
    val toAmount: BigDecimal = amount,
    val title: String? = null,
    val description: String? = null,
    val dateTime: Instant? = null,
    val categoryId: UUID? = null,
    val dueDate: Instant? = null,
    val recurringRuleId: UUID? = null,
    /** The due date a paid planned payment was paid for. */
    val paidFor: Instant? = null,
    val loanId: UUID? = null,
    val loanRecordId: UUID? = null,
    val tags: List<TagId> = emptyList(),
    val id: UUID = UUID.randomUUID(),
)

fun Transaction.toDraft(mapper: TransactionMapper): EditTransactionDraft {
    val entity = with(mapper) { toEntity() }
    return EditTransactionDraft(
        accountId = entity.accountId,
        type = entity.type,
        amount = entity.amount.toBigDecimal(),
        toAccountId = entity.toAccountId,
        toAmount = (entity.toAmount ?: entity.amount).toBigDecimal(),
        title = entity.title,
        description = entity.description,
        dateTime = entity.dateTime,
        categoryId = entity.categoryId,
        dueDate = entity.dueDate,
        recurringRuleId = entity.recurringRuleId,
        paidFor = entity.paidForDateTime,
        loanId = entity.loanId,
        loanRecordId = entity.loanRecordId,
        tags = tags,
        id = entity.id,
    )
}

/** Returns null when the draft isn't a valid transaction (e.g. zero amount or a missing account). */
suspend fun EditTransactionDraft.toDomain(mapper: TransactionMapper): Transaction? {
    val entity = TransactionEntity(
        accountId = accountId,
        type = type,
        amount = amount.toDouble(),
        toAccountId = toAccountId,
        toAmount = toAmount.toDouble(),
        title = title,
        description = description,
        dateTime = dateTime,
        categoryId = categoryId,
        dueDate = dueDate,
        recurringRuleId = recurringRuleId,
        paidForDateTime = paidFor,
        loanId = loanId,
        loanRecordId = loanRecordId,
        id = id,
    )
    return with(mapper) { entity.toDomain(tags = tags) }.getOrNull()
}
