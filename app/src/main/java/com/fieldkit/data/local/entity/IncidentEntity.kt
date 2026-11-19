package com.fieldkit.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.fieldkit.domain.model.Incident

@Entity(tableName = "incidents")
data class IncidentEntity(
    @PrimaryKey
    val id: String,
    val inspectionId: String,
    val roomId: String,
    val title: String,
    val description: String,
    val severity: String,
    val estimatedCost: Double,
    val status: String
)

fun IncidentEntity.toDomainModel(): Incident = Incident(
    id = id,
    inspectionId = inspectionId,
    roomId = roomId,
    title = title,
    description = description,
    severity = severity,
    estimatedCost = estimatedCost,
    status = status
)

fun Incident.toEntity(): IncidentEntity = IncidentEntity(
    id = id,
    inspectionId = inspectionId,
    roomId = roomId,
    title = title,
    description = description,
    severity = severity,
    estimatedCost = estimatedCost,
    status = status
)
