package com.fieldkit.domain.model

data class InspectionScore(
    val score: Double, // 0.0 to 100.0
    val isApproved: Boolean,
    val criticalIssuesCount: Int
)
