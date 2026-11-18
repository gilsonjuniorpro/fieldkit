package com.fieldkit.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.fieldkit.domain.model.Evidence

@Entity(tableName = "evidences")
data class EvidenceEntity(
    @PrimaryKey
    val id: String,
    val inspectionId: String,
    val roomId: String,
    val itemId: String?,
    val filePath: String,
    val caption: String,
    val category: String,
    val createdAt: Long
)

fun EvidenceEntity.toDomainModel(): Evidence = Evidence(
    id = id,
    inspectionId = inspectionId,
    roomId = roomId,
    itemId = itemId,
    filePath = filePath,
    caption = caption,
    category = category,
    createdAt = createdAt
)

fun Evidence.toEntity(): EvidenceEntity = EvidenceEntity(
    id = id,
    inspectionId = inspectionId,
    roomId = roomId,
    itemId = itemId,
    filePath = filePath,
    caption = caption,
    category = category,
    createdAt = createdAt
)
