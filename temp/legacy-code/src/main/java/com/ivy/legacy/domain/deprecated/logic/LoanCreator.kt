package com.ivy.wallet.domain.deprecated.logic

import androidx.compose.ui.graphics.toArgb
import com.ivy.data.model.Loan
import com.ivy.data.model.LoanId
import com.ivy.data.model.primitive.ColorInt
import com.ivy.data.model.primitive.IconAsset
import com.ivy.data.model.primitive.NotBlankTrimmedString
import com.ivy.data.model.primitive.PositiveDouble
import com.ivy.data.repository.LoanRepository
import com.ivy.wallet.domain.deprecated.logic.model.CreateLoanData
import com.ivy.wallet.domain.pure.util.nextOrderNum
import java.util.UUID
import javax.inject.Inject

class LoanCreator @Inject constructor(
    private val loanRepository: LoanRepository,
) {
    suspend fun create(
        data: CreateLoanData,
        onRefreshUI: suspend (Loan) -> Unit
    ): UUID? {
        val name = NotBlankTrimmedString.from(data.name).getOrNull() ?: return null
        val amount = PositiveDouble.from(data.amount).getOrNull() ?: return null

        val item = Loan(
            id = LoanId(UUID.randomUUID()),
            name = name,
            amount = amount,
            type = data.type,
            color = ColorInt(data.color.toArgb()),
            icon = data.icon?.let(IconAsset::from)?.getOrNull(),
            account = data.account?.id,
            note = data.note?.let(NotBlankTrimmedString::from)?.getOrNull(),
            dateTime = data.dateTime,
            orderNum = loanRepository.findMaxOrderNum().nextOrderNum(),
        )
        loanRepository.save(item)
        onRefreshUI(item)
        return item.id.value
    }

    suspend fun edit(
        updatedItem: Loan,
        onRefreshUI: suspend (Loan) -> Unit
    ) {
        loanRepository.save(updatedItem)
        onRefreshUI(updatedItem)
    }

    suspend fun delete(
        item: Loan,
        onRefreshUI: suspend () -> Unit
    ) {
        loanRepository.deleteById(item.id)
        onRefreshUI()
    }
}
