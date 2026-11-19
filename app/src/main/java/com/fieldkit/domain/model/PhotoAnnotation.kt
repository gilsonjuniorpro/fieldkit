package com.fieldkit.domain.model

data class PhotoAnnotation(
    val id: String,
    val evidenceId: String,
    val annotatedFilePath: String,
    val notes: String = "",
    val createdAt: Long = System.currentTimeMillis()
)
