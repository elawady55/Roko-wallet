package com.ivy.wallet.domain.deprecated.logic.loantrasactions

import com.ivy.data.model.AccountId
import com.ivy.data.model.Loan
import com.ivy.data.model.LoanRecord
import com.ivy.data.model.Transaction
import com.ivy.data.model.primitive.PositiveDouble
import com.ivy.data.temp.migration.getAccountId
import com.ivy.data.temp.migration.getValue
import com.ivy.legacy.domain.deprecated.logic.loantrasactions.LoanTransactionsCore
import com.ivy.legacy.utils.computationThread
import com.ivy.wallet.domain.deprecated.logic.model.CreateLoanRecordData
import java.util.UUID
import javax.inject.Inject

class LTLoanRecordMapper @Inject constructor(
    private val ltCore: LoanTransactionsCore
) {
    suspend fun editAssociatedLoanRecordTransaction(
        loan: Loan,
        loanRecord: LoanRecord,
        createLoanRecordTransaction: Boolean,
    ) {
        computationThread {
            val transaction = ltCore.fetchLoanRecordTransaction(loanRecord.id.value)
            ltCore.updateAssociatedTransaction(
                createTransaction = createLoanRecordTransaction,
                loanRecordId = loanRecord.id.value,
                loanId = loan.id.value,
                amount = loanRecord.amount.value,
                loanType = loan.type,
                selectedAccountId = loanRecord.account?.value,
                title = loanRecord.note?.value,
                time = loanRecord.dateTime,
                isLoanRecord = true,
                transaction = transaction,
                loanRecordType = loanRecord.type
            )
        }
    }

    suspend fun createAssociatedLoanRecordTransaction(
        loan: Loan,
        loanRecordId: UUID,
        data: CreateLoanRecordData,
    ) {
        computationThread {
            ltCore.updateAssociatedTransaction(
                createTransaction = data.createLoanRecordTransaction,
                loanType = loan.type,
                amount = data.amount,
                title = data.note,
                time = data.dateTime,
                loanRecordId = loanRecordId,
                loanId = loan.id.value,
                selectedAccountId = data.account?.id?.value,
                isLoanRecord = true,
                loanRecordType = data.loanRecordType
            )
        }
    }

    suspend fun deleteAssociatedLoanRecordTransaction(loanRecordId: UUID) {
        ltCore.deleteAssociatedTransactions(loanRecordId = loanRecordId)
    }

    suspend fun updateAssociatedLoanRecord(
        transaction: Transaction?,
        onBackgroundProcessingStart: suspend () -> Unit = {},
        onBackgroundProcessingEnd: suspend () -> Unit = {},
    ) {
        transaction?.metadata?.loanId ?: return
        transaction.metadata.loanRecordId ?: return
        computationThread {
            onBackgroundProcessingStart()

            val loanRecord =
                ltCore.fetchLoanRecord(transaction.metadata.loanRecordId!!) ?: return@computationThread
            val loan = ltCore.fetchLoan(transaction.metadata.loanId!!) ?: return@computationThread

            val convertedAmount = ltCore.computeConvertedAmount(
                oldLoanRecordAccountId = loanRecord.account?.value,
                oldLonRecordConvertedAmount = loanRecord.convertedAmount,
                oldLoanRecordAmount = loanRecord.amount.value,
                newLoanRecordAccountID = transaction.getAccountId(),
                newLoanRecordAmount = transaction.getValue().toDouble(),
                loanAccountId = loan.account?.value,
                accounts = ltCore.fetchAccounts()
            )

            val modifiedLoanRecord = loanRecord.copy(
                amount = PositiveDouble.from(transaction.getValue().toDouble()).getOrNull() ?: loanRecord.amount,
                note = transaction.title,
                dateTime = transaction.time.takeIf { transaction.settled } ?: loanRecord.dateTime,
                account = AccountId(transaction.getAccountId()),
                convertedAmount = convertedAmount
            )
            ltCore.saveLoanRecords(modifiedLoanRecord)
        }
        onBackgroundProcessingEnd()
    }

    suspend fun calculateConvertedAmount(
        loanAccountId: UUID?,
        newLoanRecord: LoanRecord,
        oldLoanRecord: LoanRecord,
        reCalculateLoanAmount: Boolean = false,
    ): Double? {
        return ltCore.computeConvertedAmount(
            oldLoanRecordAccountId = oldLoanRecord.account?.value,
            oldLonRecordConvertedAmount = oldLoanRecord.convertedAmount,
            oldLoanRecordAmount = oldLoanRecord.amount.value,
            newLoanRecordAccountID = newLoanRecord.account?.value,
            newLoanRecordAmount = newLoanRecord.amount.value,
            loanAccountId = loanAccountId,
            accounts = ltCore.fetchAccounts(),
            reCalculateLoanAmount = reCalculateLoanAmount
        )
    }

    suspend fun calculateConvertedAmount(
        data: CreateLoanRecordData,
        loanAccountId: UUID?,
    ): Double? {
        return ltCore.computeConvertedAmount(
            oldLoanRecordAccountId = null,
            oldLonRecordConvertedAmount = null,
            oldLoanRecordAmount = 0.0,
            newLoanRecordAccountID = data.account?.id?.value,
            newLoanRecordAmount = data.amount,
            loanAccountId = loanAccountId,
            accounts = ltCore.fetchAccounts(),
        )
    }
}
