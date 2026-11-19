package com.fieldkit.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.fieldkit.domain.model.Inspection
import com.fieldkit.domain.model.InspectionRoom
import com.fieldkit.domain.model.InspectionStatus
import com.fieldkit.domain.model.InspectionType

@Entity(tableName = "inspections")
data class InspectionEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val address: String,
    val clientName: String,
    val type: InspectionType,
    val status: InspectionStatus,
    val scheduledDate: String,
    val templateVersion: Int = 1,
    val parentInspectionId: String? = null,
    val rooms: List<InspectionRoom>,
    val notes: String,
    val createdAt: Long,
    val updatedAt: Long
)

fun InspectionEntity.toDomainModel(): Inspection = Inspection(
    id = id,
    title = title,
    address = address,
    clientName = clientName,
    type = type,
    status = status,
    scheduledDate = scheduledDate,
    templateVersion = templateVersion,
    parentInspectionId = parentInspectionId,
    rooms = rooms,
    notes = notes,
    createdAt = createdAt,
    updatedAt = updatedAt
)

fun Inspection.toEntity(): InspectionEntity = InspectionEntity(
    id = id,
    title = title,
    address = address,
    clientName = clientName,
    type = type,
    status = status,
    scheduledDate = scheduledDate,
    templateVersion = templateVersion,
    parentInspectionId = parentInspectionId,
    rooms = rooms,
    notes = notes,
    createdAt = createdAt,
    updatedAt = updatedAt
)
