package com.ivy.domain.logic

import com.ivy.data.db.entity.TransactionEntity
import com.ivy.data.model.PlannedPaymentRule
import com.ivy.data.repository.TransactionRepository
import com.ivy.data.repository.mapper.TransactionMapper
import com.ivy.domain.model.incrementDate
import java.time.Instant
import javax.inject.Inject

class PlannedPaymentsGenerator @Inject constructor(
    private val transactionMapper: TransactionMapper,
    private val transactionRepository: TransactionRepository
) {
    companion object {
        private const val GENERATED_INSTANCES_LIMIT = 72
    }

    suspend fun generate(rule: PlannedPaymentRule) {
        // delete all not happened transactions
        transactionRepository.deletedByRecurringRuleIdAndNoDateTime(
            recurringRuleId = rule.id.value
        )

        if (rule.oneTime) {
            generateOneTime(rule)
        } else {
            generateRecurring(rule)
        }
    }

    private suspend fun generateOneTime(rule: PlannedPaymentRule) {
        val trns = transactionRepository.findAllByRecurringRuleId(recurringRuleId = rule.id.value)

        if (trns.isEmpty()) {
            generateTransaction(rule, rule.startDate!!)
        }
    }

    @Suppress("MagicNumber")
    private suspend fun generateRecurring(rule: PlannedPaymentRule) {
        val startDate = rule.startDate!!
        val endDate = startDate.plusSeconds(94_608_000)

        val trns = transactionRepository.findAllByRecurringRuleId(recurringRuleId = rule.id.value)
        var trnsToSkip = trns.size

        var generatedTransactions = 0

        val intervalN = rule.intervalN!!.toLong()
        // Each date is counted from the start so a day like the 31st doesn't drift after a short month.
        var occurrence = 0L
        var date = startDate
        while (date.isBefore(endDate)) {
            if (generatedTransactions >= GENERATED_INSTANCES_LIMIT) {
                break
            }

            if (trnsToSkip > 0) {
                // skip first N happened transactions
                trnsToSkip--
            } else {
                // generate transaction
                generateTransaction(
                    rule = rule,
                    dueDate = date
                )
                generatedTransactions++
            }

            occurrence++
            date = rule.intervalType!!.incrementDate(
                date = startDate,
                intervalN = intervalN * occurrence
            )
        }
    }

    private suspend fun generateTransaction(rule: PlannedPaymentRule, dueDate: Instant) {
        TransactionEntity(
            type = rule.type,
            accountId = rule.account.value,
            recurringRuleId = rule.id.value,
            categoryId = rule.category?.value,
            amount = rule.amount.value,
            title = rule.title?.value,
            description = rule.description?.value,
            dueDate = dueDate,
            dateTime = null,
            toAccountId = null
        ).let { with(transactionMapper) { it.toDomain() }.getOrNull() }?.let {
            transactionRepository.save(it)
        }
    }
}
