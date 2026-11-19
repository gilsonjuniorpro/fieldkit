package com.fieldkit.domain.model

data class Inspection(
    val id: String,
    val title: String,
    val address: String,
    val clientName: String,
    val type: InspectionType,
    val status: InspectionStatus,
    val scheduledDate: String,
    val templateVersion: Int = 1,
    val parentInspectionId: String? = null,
    val rooms: List<InspectionRoom> = emptyList(),
    val notes: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
