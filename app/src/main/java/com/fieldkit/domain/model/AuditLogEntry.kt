package com.fieldkit.domain.model

data class AuditLogEntry(
    val id: String,
    val inspectionId: String,
    val action: String,
    val performedBy: String,
    val timestamp: Long = System.currentTimeMillis()
)
