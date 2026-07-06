package com.isma.trackerrn.ui.dashboard

import androidx.lifecycle.ViewModel
import com.isma.trackerrn.data.dashboard.InMemoryDashboardRepository
import com.isma.trackerrn.domain.model.DashboardSnapshot
import com.isma.trackerrn.domain.model.MoneyAmount
import com.isma.trackerrn.domain.model.TransactionType
import com.isma.trackerrn.domain.usecase.GetDashboardOverviewUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class DashboardViewModel(
    getDashboardOverview: GetDashboardOverviewUseCase = GetDashboardOverviewUseCase(
        repository = InMemoryDashboardRepository(),
    ),
) : ViewModel() {
    private val _uiState = MutableStateFlow(getDashboardOverview().toUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()
}

private fun DashboardSnapshot.toUiState(): DashboardUiState =
    DashboardUiState(
        userName = userName,
        periodLabel = periodLabel,
        totalBalance = totalBalance.formatCurrency(),
        balanceChangeLabel = balanceChangeLabel,
        income = income.formatCurrency(),
        expense = expense.formatCurrency(),
        saved = saved.formatCurrency(),
        metrics = metrics.map { metric ->
            MetricCardUiModel(
                id = metric.id,
                title = metric.title,
                value = metric.value.formatCurrency(),
                changeLabel = metric.changeLabel,
                trend = metric.trend,
                tone = metric.tone,
            )
        },
        cashflow = cashflow.map { point ->
            CashflowUiModel(
                label = point.label,
                incomeAmount = point.income.amount,
                expenseAmount = point.expense.amount,
            )
        },
        budgets = budgets.map { budget ->
            BudgetUiModel(
                category = budget.category,
                amountLabel = "${budget.spent.formatCurrency()} / ${budget.limit.formatCurrency()}",
                progressLabel = "${(budget.progress.coerceIn(0f, 1f) * 100).toInt()}%",
                progress = budget.progress.coerceIn(0f, 1f),
                tone = budget.tone,
            )
        },
        transactions = transactions.map { transaction ->
            TransactionUiModel(
                merchant = transaction.merchant,
                description = transaction.description,
                amount = transaction.amount.formatSigned(transaction.type),
                type = transaction.type,
                timeLabel = transaction.timeLabel,
            )
        },
        goals = goals.map { goal ->
            GoalUiModel(
                title = goal.title,
                amountLabel = "${goal.current.formatCurrency()} / ${goal.target.formatCurrency()}",
                progress = goal.progress.coerceIn(0f, 1f),
            )
        },
        quickActions = listOf(
            QuickActionUiModel("Tambah", DashboardIcon.Add),
            QuickActionUiModel("Dompet", DashboardIcon.Wallet),
            QuickActionUiModel("Scan", DashboardIcon.Scan,),
            QuickActionUiModel("Laporan", DashboardIcon.Report),
        ),
    )

private fun MoneyAmount.formatSigned(type: TransactionType): String {
    val prefix = when (type) {
        TransactionType.Income -> "+"
        TransactionType.Expense -> "-"
    }
    return prefix + copy(amount = kotlin.math.abs(amount)).formatCurrency()
}

private fun MoneyAmount.formatCurrency(): String {
    val sign = if (amount < 0) "-" else ""
    val digits = amount.toString().removePrefix("-")
    val grouped = digits.reversed().chunked(3).joinToString(".").reversed()
    val prefix = if (currencyCode == "IDR") "Rp " else "$currencyCode "
    return "$sign$prefix$grouped"
}
