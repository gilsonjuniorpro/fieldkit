package com.fieldkit.domain.model

data class Reinspection(
    val id: String,
    val originalInspectionId: String,
    val pendingItemIds: List<String>,
    val reinspectionDate: String = "10/03/2026",
    val notes: String = "",
    val status: String = "PENDENTE",
    val createdAt: Long = System.currentTimeMillis()
)
