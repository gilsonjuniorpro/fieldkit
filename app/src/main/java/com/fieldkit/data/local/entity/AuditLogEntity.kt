package com.fieldkit.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.fieldkit.domain.model.AuditLogEntry

@Entity(tableName = "audit_logs")
data class AuditLogEntity(
    @PrimaryKey
    val id: String,
    val inspectionId: String,
    val action: String,
    val performedBy: String,
    val timestamp: Long
)

fun AuditLogEntity.toDomainModel(): AuditLogEntry = AuditLogEntry(
    id = id,
    inspectionId = inspectionId,
    action = action,
    performedBy = performedBy,
    timestamp = timestamp
)

fun AuditLogEntry.toEntity(): AuditLogEntity = AuditLogEntity(
    id = id,
    inspectionId = inspectionId,
    action = action,
    performedBy = performedBy,
    timestamp = timestamp
)
