package com.fieldkit.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.fieldkit.domain.model.Reinspection

@Entity(tableName = "reinspections")
data class ReinspectionEntity(
    @PrimaryKey
    val id: String,
    val originalInspectionId: String,
    val pendingItemIds: String, // String delimitada por vírgula
    val reinspectionDate: String,
    val notes: String,
    val status: String,
    val createdAt: Long
)

fun ReinspectionEntity.toDomainModel(): Reinspection = Reinspection(
    id = id,
    originalInspectionId = originalInspectionId,
    pendingItemIds = if (pendingItemIds.isBlank()) emptyList() else pendingItemIds.split(","),
    reinspectionDate = reinspectionDate,
    notes = notes,
    status = status,
    createdAt = createdAt
)

fun Reinspection.toEntity(): ReinspectionEntity = ReinspectionEntity(
    id = id,
    originalInspectionId = originalInspectionId,
    pendingItemIds = pendingItemIds.joinToString(","),
    reinspectionDate = reinspectionDate,
    notes = notes,
    status = status,
    createdAt = createdAt
)
