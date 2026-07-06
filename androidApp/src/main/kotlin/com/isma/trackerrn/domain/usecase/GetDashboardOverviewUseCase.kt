package com.isma.trackerrn.domain.usecase

import com.isma.trackerrn.domain.model.DashboardSnapshot
import com.isma.trackerrn.domain.repository.DashboardRepository

class GetDashboardOverviewUseCase(
    private val repository: DashboardRepository,
) {
    operator fun invoke(): DashboardSnapshot = repository.getDashboardSnapshot()
}
