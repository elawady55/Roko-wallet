package com.ivy.loans

import com.ivy.base.model.LoanRecordType
import com.ivy.data.model.Loan
import com.ivy.data.model.LoanId
import com.ivy.data.model.LoanRecord
import com.ivy.data.model.LoanRecordId
import com.ivy.data.model.LoanType
import com.ivy.data.model.primitive.ColorInt
import com.ivy.data.model.primitive.IconAsset
import com.ivy.data.model.primitive.NotBlankTrimmedString
import com.ivy.data.model.primitive.PositiveDouble
import java.time.Instant
import java.time.LocalDateTime
import java.util.UUID

/** Builds a domain [Loan] from plain values. For previews only. */
internal fun previewLoan(
    name: String,
    amount: Double,
    color: Int,
    type: LoanType,
    dateTime: LocalDateTime?,
    icon: String? = null,
): Loan = Loan(
    id = LoanId(UUID.randomUUID()),
    name = NotBlankTrimmedString.unsafe(name),
    amount = PositiveDouble.unsafe(amount),
    type = type,
    color = ColorInt(color),
    icon = icon?.let(IconAsset::unsafe),
    account = null,
    note = null,
    dateTime = dateTime,
    orderNum = 0.0,
)

/** Builds a domain [LoanRecord] from plain values. For previews only. */
internal fun previewLoanRecord(
    amount: Double,
    dateTime: Instant,
    type: LoanRecordType,
    note: String? = null,
): LoanRecord = LoanRecord(
    id = LoanRecordId(UUID.randomUUID()),
    loanId = LoanId(UUID.randomUUID()),
    amount = PositiveDouble.unsafe(amount),
    note = note?.let(NotBlankTrimmedString::unsafe),
    dateTime = dateTime,
    interest = false,
    account = null,
    convertedAmount = null,
    type = type,
)
