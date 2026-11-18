package com.fieldkit.domain.model

data class InspectionSection(
    val id: String,
    val inspectionId: String,
    val name: String,
    val order: Int = 0,
    val items: List<ChecklistItem> = emptyList()
)
