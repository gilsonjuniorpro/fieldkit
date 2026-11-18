package com.fieldkit.domain.model

data class InspectionRoom(
    val id: String,
    val name: String,
    val totalItems: Int = 0,
    val completedItems: Int = 0,
    val hasIssues: Boolean = false
)
