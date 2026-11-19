package com.fieldkit.domain.model

data class ReportRevision(
    val id: String,
    val inspectionId: String,
    val revisionNumber: Int,
    val pdfPath: String,
    val signedBy: String,
    val createdAt: Long = System.currentTimeMillis()
)
