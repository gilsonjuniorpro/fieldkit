package com.fieldkit.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.fieldkit.domain.model.InspectionSection

@Entity(tableName = "inspection_sections")
data class InspectionSectionEntity(
    @PrimaryKey
    val id: String,
    val inspectionId: String,
    val name: String,
    val order: Int
)

fun InspectionSectionEntity.toDomainModel(): InspectionSection = InspectionSection(
    id = id,
    inspectionId = inspectionId,
    name = name,
    order = order
)

fun InspectionSection.toEntity(): InspectionSectionEntity = InspectionSectionEntity(
    id = id,
    inspectionId = inspectionId,
    name = name,
    order = order
)
