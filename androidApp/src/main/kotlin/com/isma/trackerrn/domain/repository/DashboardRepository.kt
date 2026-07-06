package com.isma.trackerrn.domain.repository

import com.isma.trackerrn.domain.model.DashboardSnapshot

interface DashboardRepository {
    fun getDashboardSnapshot(): DashboardSnapshot
}
