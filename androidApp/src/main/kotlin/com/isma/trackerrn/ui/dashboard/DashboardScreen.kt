package com.isma.trackerrn.ui.dashboard

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.isma.trackerrn.domain.model.MetricTone
import com.isma.trackerrn.domain.model.TransactionType
import com.isma.trackerrn.domain.model.TrendDirection

@Composable
fun DashboardScreen(
    state: DashboardUiState,
    onQuickActionClick: (QuickActionUiModel) -> Unit = {},
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .safeContentPadding(),
            contentPadding = PaddingValues(
                start = 10.dp,
                top = 18.dp,
                end = 10.dp,
                bottom = 112.dp
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item { DashboardHeader(state = state) }
            item { BalanceOverview(state = state) }
            item {
                QuickActions(
                    actions = state.quickActions,
                    onItemClick = onQuickActionClick,
                )
            }
            item { MetricCarousel(metrics = state.metrics) }
            item { CashflowCard(points = state.cashflow) }
            item { GoalsCard(goals = state.goals) }
            item { BudgetCard(budgets = state.budgets) }
            item { TransactionsCard(transactions = state.transactions) }
        }

        FloatingNavigation(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .safeContentPadding()
                .padding(horizontal = 20.dp, vertical = 12.dp),
        )
    }
}

@Composable
private fun DashboardHeader(state: DashboardUiState) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(
                text = "Halos, ${state.userName}",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = "Dashboards",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        Surface(
            modifier = Modifier.size(46.dp),
            shape = CircleShape,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            shadowElevation = 4.dp,
        ) {
            Box(contentAlignment = Alignment.Center) {
                LineIcon(
                    icon = DashboardIcon.Bell,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.size(22.dp),
                )
            }
        }
    }
}

@Composable
private fun BalanceOverview(state: DashboardUiState) {
    val shape = RoundedCornerShape(8.dp)
    val brush = Brush.linearGradient(
        colors = listOf(
            Color(0xFF13211E),
            Color(0xFF0F766E),
            Color(0xFFB86B35),
        ),
    )

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = shape,
        color = Color.Transparent,
        shadowElevation = 8.dp,
    ) {
        Column(
            modifier = Modifier
                .background(brush)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(
                        text = "Total saldo",
                        style = MaterialTheme.typography.labelLarge,
                        color = Color.White.copy(alpha = 0.74f),
                    )
                    Text(
                        text = state.totalBalance,
                        style = MaterialTheme.typography.headlineLarge,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                PeriodLabel(label = state.periodLabel)
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                LineIcon(
                    icon = DashboardIcon.ArrowUp,
                    color = Color(0xFFBDF2DF),
                    modifier = Modifier.size(18.dp),
                )
                Text(
                    text = state.balanceChangeLabel,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.86f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                BalanceStat("Masuk", state.income, Modifier.weight(1f))
                BalanceStat("Keluar", state.expense, Modifier.weight(1f))
                BalanceStat("Sisa", state.saved, Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun PeriodLabel(label: String) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(Color.White.copy(alpha = 0.14f))
            .padding(horizontal = 10.dp, vertical = 7.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = Color.White,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun BalanceStat(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = Color.White.copy(alpha = 0.64f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Text(
            text = value,
            style = MaterialTheme.typography.labelLarge,
            color = Color.White,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun QuickActions(
    actions: List<QuickActionUiModel>,
    onItemClick: (QuickActionUiModel) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        actions.forEach { action ->
            QuickActionTile(
                action = action,
                modifier = Modifier.weight(1f),
                onClick = { onItemClick(action) },
            )
        }
    }
}

@Composable
private fun QuickActionTile(
    action: QuickActionUiModel,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {

    },
) {
    Surface(
        modifier = modifier
            .height(78.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        shadowElevation = 2.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 11.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            LineIcon(
                icon = action.icon,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp),
            )
            Text(
                text = action.label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun MetricCarousel(metrics: List<MetricCardUiModel>) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(horizontal = 1.dp, vertical = 1.dp),
    ) {
        items(metrics, key = { it.id }) { metric ->
            MetricCard(metric = metric)
        }
    }
}

@Composable
private fun MetricCard(metric: MetricCardUiModel) {
    val palette = tonePalette(metric.tone)
    Surface(
        modifier = Modifier
            .width(166.dp)
            .height(132.dp),
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        shadowElevation = 2.dp,
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(palette.strong),
                )
                TrendBadge(
                    trend = metric.trend,
                    label = metric.changeLabel,
                    color = palette.strong,
                    background = palette.soft,
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = metric.title,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = metric.value,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
private fun TrendBadge(
    trend: TrendDirection,
    label: String,
    color: Color,
    background: Color,
) {
    val icon = when (trend) {
        TrendDirection.Up -> DashboardIcon.ArrowUp
        TrendDirection.Down -> DashboardIcon.ArrowDown
        TrendDirection.Stable -> DashboardIcon.Minus
    }
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(background)
            .padding(horizontal = 7.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(3.dp),
    ) {
        LineIcon(icon = icon, color = color, modifier = Modifier.size(12.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = color,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun CashflowCard(points: List<CashflowUiModel>) {
    val incomeColor = Color(0xFF0F766E)
    val expenseColor = Color(0xFFC94D3D)

    SectionCard(
        title = "Cashflow",
        trailing = "7 hari",
    ) {
        ChartLegend(incomeColor = incomeColor, expenseColor = expenseColor)
        CashflowChart(
            points = points,
            incomeColor = incomeColor,
            expenseColor = expenseColor,
        )
    }
}

@Composable
private fun ChartLegend(
    incomeColor: Color,
    expenseColor: Color,
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        LegendItem(label = "Masuk", color = incomeColor)
        LegendItem(label = "Keluar", color = expenseColor)
    }
}

@Composable
private fun LegendItem(
    label: String,
    color: Color,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Box(
            modifier = Modifier
                .size(9.dp)
                .clip(CircleShape)
                .background(color),
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun CashflowChart(
    points: List<CashflowUiModel>,
    incomeColor: Color,
    expenseColor: Color,
) {
    val maxAmount = (points.maxOfOrNull { maxOf(it.incomeAmount, it.expenseAmount) } ?: 1L)
        .coerceAtLeast(1L)
        .toFloat()

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp),
        ) {
            val groupWidth = size.width / points.size.coerceAtLeast(1)
            val barWidth = (groupWidth * 0.18f).coerceIn(7f, 16f)
            val gap = barWidth * 0.45f
            val chartHeight = size.height * 0.86f
            val baseline = size.height

            points.forEachIndexed { index, point ->
                val centerX = groupWidth * index + groupWidth / 2f
                val incomeHeight = chartHeight * (point.incomeAmount / maxAmount)
                val expenseHeight = chartHeight * (point.expenseAmount / maxAmount)
                val radius = CornerRadius(barWidth / 2f, barWidth / 2f)

                drawRoundRect(
                    color = incomeColor.copy(alpha = 0.18f),
                    topLeft = Offset(centerX - barWidth - gap, baseline - chartHeight),
                    size = Size(barWidth, chartHeight),
                    cornerRadius = radius,
                )
                drawRoundRect(
                    color = expenseColor.copy(alpha = 0.14f),
                    topLeft = Offset(centerX + gap, baseline - chartHeight),
                    size = Size(barWidth, chartHeight),
                    cornerRadius = radius,
                )
                drawRoundRect(
                    color = incomeColor,
                    topLeft = Offset(centerX - barWidth - gap, baseline - incomeHeight),
                    size = Size(barWidth, incomeHeight),
                    cornerRadius = radius,
                )
                drawRoundRect(
                    color = expenseColor,
                    topLeft = Offset(centerX + gap, baseline - expenseHeight),
                    size = Size(barWidth, expenseHeight),
                    cornerRadius = radius,
                )
            }
        }

        Row(modifier = Modifier.fillMaxWidth()) {
            points.forEach { point ->
                Text(
                    modifier = Modifier.weight(1f),
                    text = point.label,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                )
            }
        }
    }
}

@Composable
private fun GoalsCard(goals: List<GoalUiModel>) {
    SectionCard(
        title = "Target",
        trailing = "Aktif",
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            goals.forEach { goal ->
                GoalRow(goal = goal)
            }
        }
    }
}

@Composable
private fun GoalRow(goal: GoalUiModel) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                modifier = Modifier.weight(1f),
                text = goal.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = "${(goal.progress * 100).toInt()}%",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
            )
        }
        Text(
            text = goal.amountLabel,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        ProgressTrack(
            progress = goal.progress,
            color = MaterialTheme.colorScheme.primary,
        )
    }
}

@Composable
private fun BudgetCard(budgets: List<BudgetUiModel>) {
    SectionCard(
        title = "Budget",
        trailing = "Bulan ini",
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(15.dp)) {
            budgets.forEach { budget ->
                BudgetRow(budget = budget)
            }
        }
    }
}

@Composable
private fun BudgetRow(budget: BudgetUiModel) {
    val palette = tonePalette(budget.tone)

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                modifier = Modifier.weight(1f),
                text = budget.category,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = budget.progressLabel,
                style = MaterialTheme.typography.labelLarge,
                color = palette.strong,
            )
        }
        Text(
            text = budget.amountLabel,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        ProgressTrack(
            progress = budget.progress,
            color = palette.strong,
        )
    }
}

@Composable
private fun TransactionsCard(transactions: List<TransactionUiModel>) {
    SectionCard(
        title = "Transaksi",
        trailing = "Terbaru",
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            transactions.forEach { transaction ->
                TransactionRow(transaction = transaction)
            }
        }
    }
}

@Composable
private fun TransactionRow(transaction: TransactionUiModel) {
    val isIncome = transaction.type == TransactionType.Income
    val color = if (isIncome) Color(0xFF0F766E) else Color(0xFFC94D3D)
    val icon = if (isIncome) DashboardIcon.ArrowUp else DashboardIcon.ArrowDown

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(CircleShape)
                .background(color.copy(alpha = 0.12f)),
            contentAlignment = Alignment.Center,
        ) {
            LineIcon(icon = icon, color = color, modifier = Modifier.size(18.dp))
        }
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            Text(
                text = transaction.merchant,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = "${transaction.description} - ${transaction.timeLabel}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        Text(
            text = transaction.amount,
            style = MaterialTheme.typography.labelLarge,
            color = color,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun SectionCard(
    title: String,
    trailing: String,
    content: @Composable ColumnScope.() -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        shadowElevation = 2.dp,
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = trailing,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            content()
        }
    }
}

@Composable
private fun ProgressTrack(
    progress: Float,
    color: Color,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(8.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(progress.coerceIn(0f, 1f))
                .fillMaxHeight()
                .background(color),
        )
    }
}

@Composable
private fun FloatingNavigation(modifier: Modifier = Modifier) {
    val items = listOf(
        QuickActionUiModel("Home", DashboardIcon.Home),
        QuickActionUiModel("Analitik", DashboardIcon.Chart),
        QuickActionUiModel("Kartu", DashboardIcon.Card),
        QuickActionUiModel("Setelan", DashboardIcon.Settings),
    )

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .height(68.dp),
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        shadowElevation = 10.dp,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            items.forEachIndexed { index, item ->
                NavigationItem(
                    item = item,
                    selected = index == 0,
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Composable
private fun NavigationItem(
    item: QuickActionUiModel,
    selected: Boolean,
    modifier: Modifier = Modifier,
) {
    val color = if (selected) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        LineIcon(
            icon = item.icon,
            color = color,
            modifier = Modifier.size(21.dp),
        )
        Text(
            text = item.label,
            style = MaterialTheme.typography.labelMedium,
            color = color,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun LineIcon(
    icon: DashboardIcon,
    color: Color,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val s = minOf(w, h)
        val strokeWidth = s * 0.085f
        val stroke = Stroke(width = strokeWidth, cap = StrokeCap.Round)

        fun line(startX: Float, startY: Float, endX: Float, endY: Float) {
            drawLine(
                color = color,
                start = Offset(w * startX, h * startY),
                end = Offset(w * endX, h * endY),
                strokeWidth = strokeWidth,
                cap = StrokeCap.Round,
            )
        }

        when (icon) {
            DashboardIcon.Add -> {
                line(0.50f, 0.20f, 0.50f, 0.80f)
                line(0.20f, 0.50f, 0.80f, 0.50f)
            }

            DashboardIcon.Wallet -> {
                drawRoundRect(
                    color = color,
                    topLeft = Offset(w * 0.16f, h * 0.28f),
                    size = Size(w * 0.68f, h * 0.48f),
                    cornerRadius = CornerRadius(s * 0.11f, s * 0.11f),
                    style = stroke,
                )
                drawCircle(
                    color = color,
                    radius = s * 0.035f,
                    center = Offset(w * 0.68f, h * 0.52f)
                )
            }

            DashboardIcon.Scan -> {
                line(0.18f, 0.34f, 0.18f, 0.18f)
                line(0.18f, 0.18f, 0.34f, 0.18f)
                line(0.66f, 0.18f, 0.82f, 0.18f)
                line(0.82f, 0.18f, 0.82f, 0.34f)
                line(0.18f, 0.66f, 0.18f, 0.82f)
                line(0.18f, 0.82f, 0.34f, 0.82f)
                line(0.66f, 0.82f, 0.82f, 0.82f)
                line(0.82f, 0.66f, 0.82f, 0.82f)
                line(0.28f, 0.50f, 0.72f, 0.50f)
            }

            DashboardIcon.Report,
            DashboardIcon.Chart -> {
                drawRoundRect(
                    color = color,
                    topLeft = Offset(w * 0.20f, h * 0.54f),
                    size = Size(w * 0.12f, h * 0.26f),
                    cornerRadius = CornerRadius(s * 0.05f, s * 0.05f),
                )
                drawRoundRect(
                    color = color,
                    topLeft = Offset(w * 0.44f, h * 0.34f),
                    size = Size(w * 0.12f, h * 0.46f),
                    cornerRadius = CornerRadius(s * 0.05f, s * 0.05f),
                )
                drawRoundRect(
                    color = color,
                    topLeft = Offset(w * 0.68f, h * 0.22f),
                    size = Size(w * 0.12f, h * 0.58f),
                    cornerRadius = CornerRadius(s * 0.05f, s * 0.05f),
                )
            }

            DashboardIcon.Bell -> {
                val path = Path().apply {
                    moveTo(w * 0.28f, h * 0.62f)
                    lineTo(w * 0.28f, h * 0.44f)
                    quadraticTo(w * 0.50f, h * 0.18f, w * 0.72f, h * 0.44f)
                    lineTo(w * 0.72f, h * 0.62f)
                }
                drawPath(path = path, color = color, style = stroke)
                line(0.22f, 0.68f, 0.78f, 0.68f)
                drawCircle(
                    color = color,
                    radius = s * 0.035f,
                    center = Offset(w * 0.50f, h * 0.80f)
                )
            }

            DashboardIcon.Home -> {
                val roof = Path().apply {
                    moveTo(w * 0.18f, h * 0.48f)
                    lineTo(w * 0.50f, h * 0.20f)
                    lineTo(w * 0.82f, h * 0.48f)
                }
                drawPath(path = roof, color = color, style = stroke)
                drawRoundRect(
                    color = color,
                    topLeft = Offset(w * 0.28f, h * 0.46f),
                    size = Size(w * 0.44f, h * 0.34f),
                    cornerRadius = CornerRadius(s * 0.08f, s * 0.08f),
                    style = stroke,
                )
            }

            DashboardIcon.Card -> {
                drawRoundRect(
                    color = color,
                    topLeft = Offset(w * 0.14f, h * 0.28f),
                    size = Size(w * 0.72f, h * 0.48f),
                    cornerRadius = CornerRadius(s * 0.10f, s * 0.10f),
                    style = stroke,
                )
                line(0.20f, 0.44f, 0.80f, 0.44f)
            }

            DashboardIcon.Settings -> {
                drawCircle(
                    color = color,
                    radius = s * 0.30f,
                    center = Offset(w * 0.50f, h * 0.50f),
                    style = stroke,
                )
                drawCircle(color = color, radius = s * 0.08f, center = Offset(w * 0.50f, h * 0.50f))
            }

            DashboardIcon.ArrowUp -> {
                line(0.50f, 0.78f, 0.50f, 0.22f)
                line(0.28f, 0.42f, 0.50f, 0.20f)
                line(0.72f, 0.42f, 0.50f, 0.20f)
            }

            DashboardIcon.ArrowDown -> {
                line(0.50f, 0.22f, 0.50f, 0.78f)
                line(0.28f, 0.58f, 0.50f, 0.80f)
                line(0.72f, 0.58f, 0.50f, 0.80f)
            }

            DashboardIcon.Minus -> {
                line(0.24f, 0.50f, 0.76f, 0.50f)
            }
        }
    }
}

@Composable
private fun tonePalette(tone: MetricTone): TonePalette =
    when (tone) {
        MetricTone.Primary -> TonePalette(
            strong = Color(0xFF0F766E),
            soft = Color(0xFFE3F5F0),
        )

        MetricTone.Success -> TonePalette(
            strong = Color(0xFF16803A),
            soft = Color(0xFFEAF7EE),
        )

        MetricTone.Warning -> TonePalette(
            strong = Color(0xFFC07713),
            soft = Color(0xFFFFF3DF),
        )

        MetricTone.Danger -> TonePalette(
            strong = Color(0xFFC94D3D),
            soft = Color(0xFFFDECEA),
        )

        MetricTone.Neutral -> TonePalette(
            strong = MaterialTheme.colorScheme.onSurfaceVariant,
            soft = MaterialTheme.colorScheme.surfaceVariant,
        )
    }

private data class TonePalette(
    val strong: Color,
    val soft: Color,
)
