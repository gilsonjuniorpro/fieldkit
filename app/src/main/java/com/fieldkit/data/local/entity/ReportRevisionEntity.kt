package com.fieldkit.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.fieldkit.domain.model.ReportRevision

@Entity(tableName = "report_revisions")
data class ReportRevisionEntity(
    @PrimaryKey
    val id: String,
    val inspectionId: String,
    val revisionNumber: Int,
    val pdfPath: String,
    val signedBy: String,
    val createdAt: Long
)

fun ReportRevisionEntity.toDomainModel(): ReportRevision = ReportRevision(
    id = id,
    inspectionId = inspectionId,
    revisionNumber = revisionNumber,
    pdfPath = pdfPath,
    signedBy = signedBy,
    createdAt = createdAt
)

fun ReportRevision.toEntity(): ReportRevisionEntity = ReportRevisionEntity(
    id = id,
    inspectionId = inspectionId,
    revisionNumber = revisionNumber,
    pdfPath = pdfPath,
    signedBy = signedBy,
    createdAt = createdAt
)
