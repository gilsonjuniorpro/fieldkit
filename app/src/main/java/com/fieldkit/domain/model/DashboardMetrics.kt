package com.fieldkit.domain.model

data class DashboardMetrics(
    val totalInspections: Int,
    val completedCount: Int,
    val pendingSyncCount: Int,
    val totalIssuesFound: Int
)
