package com.isma.trackerrn.data.dashboard

import com.isma.trackerrn.domain.model.BudgetProgress
import com.isma.trackerrn.domain.model.CashflowPoint
import com.isma.trackerrn.domain.model.DashboardSnapshot
import com.isma.trackerrn.domain.model.GoalProgress
import com.isma.trackerrn.domain.model.MetricSummary
import com.isma.trackerrn.domain.model.MetricTone
import com.isma.trackerrn.domain.model.MoneyAmount
import com.isma.trackerrn.domain.model.RecentTransaction
import com.isma.trackerrn.domain.model.TransactionType
import com.isma.trackerrn.domain.model.TrendDirection
import com.isma.trackerrn.domain.repository.DashboardRepository

class InMemoryDashboardRepository : DashboardRepository {
    override fun getDashboardSnapshot(): DashboardSnapshot =
        DashboardSnapshot(
            userName = "Isma",
            periodLabel = "Juli 2026",
            totalBalance = MoneyAmount(128_450_000),
            balanceChangeLabel = "+12.8% dari bulan lalu",
            income = MoneyAmount(42_700_000),
            expense = MoneyAmount(19_380_000),
            saved = MoneyAmount(23_320_000),
            metrics = listOf(
                MetricSummary(
                    id = "income",
                    title = "Pemasukan",
                    value = MoneyAmount(42_700_000),
                    changeLabel = "+8.4%",
                    trend = TrendDirection.Up,
                    tone = MetricTone.Success,
                ),
                MetricSummary(
                    id = "expense",
                    title = "Pengeluaran",
                    value = MoneyAmount(19_380_000),
                    changeLabel = "-3.1%",
                    trend = TrendDirection.Down,
                    tone = MetricTone.Warning,
                ),
                MetricSummary(
                    id = "saving",
                    title = "Tabungan",
                    value = MoneyAmount(23_320_000),
                    changeLabel = "+18.6%",
                    trend = TrendDirection.Up,
                    tone = MetricTone.Primary,
                ),
                MetricSummary(
                    id = "pending",
                    title = "Tagihan",
                    value = MoneyAmount(4_850_000),
                    changeLabel = "2 jatuh tempo",
                    trend = TrendDirection.Stable,
                    tone = MetricTone.Danger,
                ),
            ),
            cashflow = listOf(
                CashflowPoint("Sen", MoneyAmount(7_500_000), MoneyAmount(3_100_000)),
                CashflowPoint("Sel", MoneyAmount(6_200_000), MoneyAmount(2_800_000)),
                CashflowPoint("Rab", MoneyAmount(8_800_000), MoneyAmount(4_300_000)),
                CashflowPoint("Kam", MoneyAmount(5_900_000), MoneyAmount(2_200_000)),
                CashflowPoint("Jum", MoneyAmount(9_400_000), MoneyAmount(3_700_000)),
                CashflowPoint("Sab", MoneyAmount(3_600_000), MoneyAmount(2_600_000)),
                CashflowPoint("Min", MoneyAmount(1_300_000), MoneyAmount(680_000)),
            ),
            budgets = listOf(
                BudgetProgress("Operasional", MoneyAmount(7_800_000), MoneyAmount(12_000_000), 0.65f, MetricTone.Primary),
                BudgetProgress("Marketing", MoneyAmount(4_600_000), MoneyAmount(7_500_000), 0.61f, MetricTone.Success),
                BudgetProgress("Langganan", MoneyAmount(2_900_000), MoneyAmount(3_200_000), 0.91f, MetricTone.Danger),
            ),
            transactions = listOf(
                RecentTransaction("Invoice Retainer", "Pembayaran klien utama", MoneyAmount(18_500_000), TransactionType.Income, "09.20"),
                RecentTransaction("Cloud Workspace", "Langganan tim bulanan", MoneyAmount(1_280_000), TransactionType.Expense, "10.45"),
                RecentTransaction("Ads Campaign", "Top up kampanye Q3", MoneyAmount(3_450_000), TransactionType.Expense, "13.10"),
                RecentTransaction("Project Sprint", "Termin tahap kedua", MoneyAmount(9_700_000), TransactionType.Income, "15.35"),
            ),
            goals = listOf(
                GoalProgress("Dana cadangan", MoneyAmount(64_000_000), MoneyAmount(90_000_000), 0.71f),
                GoalProgress("Upgrade perangkat", MoneyAmount(18_000_000), MoneyAmount(30_000_000), 0.60f),
            ),
        )
}
