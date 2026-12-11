package com.ivy.reports

import android.content.Context
import com.ivy.data.model.TransactionId

// TransactionId is already a typed ID; the rule does not recognize it here.
@Suppress("DataClassTypedIDs")
sealed class ReportScreenEvent {
    data class OnFilter(val filter: ReportFilter?) : ReportScreenEvent()
    data class OnExport(val context: Context) : ReportScreenEvent()
    data class OnPayOrGet(val transactionId: TransactionId) : ReportScreenEvent()
    data class SkipTransaction(val transactionId: TransactionId) : ReportScreenEvent()
    data class SkipTransactions(val transactionIds: List<TransactionId>) : ReportScreenEvent()
    data class OnUpcomingExpanded(val upcomingExpanded: Boolean) : ReportScreenEvent()
    data class OnOverdueExpanded(val overdueExpanded: Boolean) : ReportScreenEvent()
    data class OnFilterOverlayVisible(val filterOverlayVisible: Boolean) : ReportScreenEvent()
    data class OnTagSearch(val data: String) : ReportScreenEvent()
    data class OnTreatTransfersAsIncomeExpense(val transfersAsIncomeExpense: Boolean) :
        ReportScreenEvent()
}
