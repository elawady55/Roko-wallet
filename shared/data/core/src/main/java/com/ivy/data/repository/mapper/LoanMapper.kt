package com.ivy.data.repository.mapper

import arrow.core.Either
import arrow.core.raise.either
import arrow.core.raise.ensure
import com.ivy.data.db.entity.LoanEntity
import com.ivy.data.db.entity.LoanRecordEntity
import com.ivy.data.model.AccountId
import com.ivy.data.model.Loan
import com.ivy.data.model.LoanId
import com.ivy.data.model.LoanRecord
import com.ivy.data.model.LoanRecordId
import com.ivy.data.model.primitive.ColorInt
import com.ivy.data.model.primitive.IconAsset
import com.ivy.data.model.primitive.NotBlankTrimmedString
import com.ivy.data.model.primitive.PositiveDouble
import javax.inject.Inject

class LoanMapper @Inject constructor() {
    fun LoanEntity.toDomain(): Either<String, Loan> = either {
        ensure(!isDeleted) { "Loan is deleted" }
        Loan(
            id = LoanId(id),
            name = NotBlankTrimmedString.from(name).bind(),
            amount = PositiveDouble.from(amount).bind(),
            type = type,
            color = ColorInt(color),
            icon = icon?.let(IconAsset::from)?.getOrNull(),
            account = accountId?.let(::AccountId),
            note = note?.let(NotBlankTrimmedString::from)?.getOrNull(),
            dateTime = dateTime,
            orderNum = orderNum,
        )
    }

    fun Loan.toEntity(): LoanEntity = LoanEntity(
        name = name.value,
        amount = amount.value,
        type = type,
        color = color.value,
        icon = icon?.id,
        orderNum = orderNum,
        accountId = account?.value,
        note = note?.value,
        dateTime = dateTime,
        id = id.value,
    )

    fun LoanRecordEntity.toDomain(): Either<String, LoanRecord> = either {
        ensure(!isDeleted) { "Loan record is deleted" }
        LoanRecord(
            id = LoanRecordId(id),
            loanId = LoanId(loanId),
            amount = PositiveDouble.from(amount).bind(),
            note = note?.let(NotBlankTrimmedString::from)?.getOrNull(),
            dateTime = dateTime,
            interest = interest,
            account = accountId?.let(::AccountId),
            convertedAmount = convertedAmount,
            type = loanRecordType,
        )
    }

    fun LoanRecord.toEntity(): LoanRecordEntity = LoanRecordEntity(
        loanId = loanId.value,
        amount = amount.value,
        note = note?.value,
        dateTime = dateTime,
        interest = interest,
        accountId = account?.value,
        convertedAmount = convertedAmount,
        loanRecordType = type,
        id = id.value,
    )
}
