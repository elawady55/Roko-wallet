package com.ivy.wallet.domain.deprecated.logic

import com.ivy.data.model.LoanId
import com.ivy.data.model.LoanRecord
import com.ivy.data.model.LoanRecordId
import com.ivy.data.model.primitive.NotBlankTrimmedString
import com.ivy.data.model.primitive.PositiveDouble
import com.ivy.data.repository.LoanRepository
import com.ivy.wallet.domain.deprecated.logic.model.CreateLoanRecordData
import java.util.UUID
import javax.inject.Inject

class LoanRecordCreator @Inject constructor(
    private val loanRepository: LoanRepository,
) {
    suspend fun create(
        loanId: UUID,
        data: CreateLoanRecordData,
        onRefreshUI: suspend (LoanRecord) -> Unit
    ): UUID? {
        val amount = PositiveDouble.from(data.amount).getOrNull() ?: return null

        val item = LoanRecord(
            id = LoanRecordId(UUID.randomUUID()),
            loanId = LoanId(loanId),
            amount = amount,
            note = data.note?.let(NotBlankTrimmedString::from)?.getOrNull(),
            dateTime = data.dateTime,
            interest = data.interest,
            account = data.account?.id,
            convertedAmount = data.convertedAmount,
            type = data.loanRecordType,
        )
        loanRepository.saveRecord(item)
        onRefreshUI(item)
        return item.id.value
    }

    suspend fun edit(
        updatedItem: LoanRecord,
        onRefreshUI: suspend (LoanRecord) -> Unit
    ) {
        loanRepository.saveRecord(updatedItem)
        onRefreshUI(updatedItem)
    }

    suspend fun delete(
        item: LoanRecord,
        onRefreshUI: suspend () -> Unit
    ) {
        loanRepository.deleteRecordById(item.id)
        onRefreshUI()
    }
}
