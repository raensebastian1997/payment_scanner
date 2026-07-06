package com.isma.trackerrn.ui.dashboard

import com.isma.trackerrn.domain.model.MetricTone
import com.isma.trackerrn.domain.model.TransactionType
import com.isma.trackerrn.domain.model.TrendDirection

data class DashboardUiState(
    val userName: String,
    val periodLabel: String,
    val totalBalance: String,
    val balanceChangeLabel: String,
    val income: String,
    val expense: String,
    val saved: String,
    val metrics: List<MetricCardUiModel>,
    val cashflow: List<CashflowUiModel>,
    val budgets: List<BudgetUiModel>,
    val transactions: List<TransactionUiModel>,
    val goals: List<GoalUiModel>,
    val quickActions: List<QuickActionUiModel>,
)

data class MetricCardUiModel(
    val id: String,
    val title: String,
    val value: String,
    val changeLabel: String,
    val trend: TrendDirection,
    val tone: MetricTone,
)

data class CashflowUiModel(
    val label: String,
    val incomeAmount: Long,
    val expenseAmount: Long,
)

data class BudgetUiModel(
    val category: String,
    val amountLabel: String,
    val progressLabel: String,
    val progress: Float,
    val tone: MetricTone,
)

data class TransactionUiModel(
    val merchant: String,
    val description: String,
    val amount: String,
    val type: TransactionType,
    val timeLabel: String,
)

data class GoalUiModel(
    val title: String,
    val amountLabel: String,
    val progress: Float,
)

data class QuickActionUiModel(
    val label: String,
    val icon: DashboardIcon,
    val onClick: () -> Unit = {},
)

enum class DashboardIcon {
    Add,
    Wallet,
    Scan,
    Report,
    Bell,
    Home,
    Chart,
    Card,
    Settings,
    ArrowUp,
    ArrowDown,
    Minus,
}
