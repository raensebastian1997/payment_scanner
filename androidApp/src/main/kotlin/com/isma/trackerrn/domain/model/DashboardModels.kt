package com.isma.trackerrn.domain.model

data class MoneyAmount(
    val amount: Long,
    val currencyCode: String = "IDR",
)

enum class MetricTone {
    Primary,
    Success,
    Warning,
    Danger,
    Neutral,
}

enum class TrendDirection {
    Up,
    Down,
    Stable,
}

data class MetricSummary(
    val id: String,
    val title: String,
    val value: MoneyAmount,
    val changeLabel: String,
    val trend: TrendDirection,
    val tone: MetricTone,
)

data class CashflowPoint(
    val label: String,
    val income: MoneyAmount,
    val expense: MoneyAmount,
)

data class BudgetProgress(
    val category: String,
    val spent: MoneyAmount,
    val limit: MoneyAmount,
    val progress: Float,
    val tone: MetricTone,
)

enum class TransactionType {
    Income,
    Expense,
}

data class RecentTransaction(
    val merchant: String,
    val description: String,
    val amount: MoneyAmount,
    val type: TransactionType,
    val timeLabel: String,
)

data class GoalProgress(
    val title: String,
    val current: MoneyAmount,
    val target: MoneyAmount,
    val progress: Float,
)

data class DashboardSnapshot(
    val userName: String,
    val periodLabel: String,
    val totalBalance: MoneyAmount,
    val balanceChangeLabel: String,
    val income: MoneyAmount,
    val expense: MoneyAmount,
    val saved: MoneyAmount,
    val metrics: List<MetricSummary>,
    val cashflow: List<CashflowPoint>,
    val budgets: List<BudgetProgress>,
    val transactions: List<RecentTransaction>,
    val goals: List<GoalProgress>,
)
