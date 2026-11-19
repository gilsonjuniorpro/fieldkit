package com.fieldkit.util

import com.fieldkit.domain.model.DashboardMetrics
import com.fieldkit.domain.model.Inspection
import com.fieldkit.domain.model.InspectionStatus
import com.fieldkit.domain.model.SyncOperation
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DashboardMetricsCalculator @Inject constructor() {

    fun calculate(
        inspections: List<Inspection>,
        pendingSyncOps: List<SyncOperation>
    ): DashboardMetrics {
        val total = inspections.size
        val completed = inspections.count { it.status == InspectionStatus.CONCLUIDA }
        val issues = inspections.sumOf { inspection ->
            inspection.rooms.count { it.hasIssues }
        }

        return DashboardMetrics(
            totalInspections = total,
            completedCount = completed,
            pendingSyncCount = pendingSyncOps.size,
            totalIssuesFound = issues
        )
    }
}
