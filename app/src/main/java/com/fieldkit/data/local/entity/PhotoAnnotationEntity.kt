package com.fieldkit.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.fieldkit.domain.model.PhotoAnnotation

@Entity(tableName = "photo_annotations")
data class PhotoAnnotationEntity(
    @PrimaryKey
    val id: String,
    val evidenceId: String,
    val annotatedFilePath: String,
    val notes: String,
    val createdAt: Long
)

fun PhotoAnnotationEntity.toDomainModel(): PhotoAnnotation = PhotoAnnotation(
    id = id,
    evidenceId = evidenceId,
    annotatedFilePath = annotatedFilePath,
    notes = notes,
    createdAt = createdAt
)

fun PhotoAnnotation.toEntity(): PhotoAnnotationEntity = PhotoAnnotationEntity(
    id = id,
    evidenceId = evidenceId,
    annotatedFilePath = annotatedFilePath,
    notes = notes,
    createdAt = createdAt
)
