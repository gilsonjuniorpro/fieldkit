package com.fieldkit.domain.model

data class VoiceNote(
    val id: String,
    val inspectionId: String,
    val roomId: String,
    val audioFilePath: String,
    val durationMs: Long = 0L,
    val createdAt: Long = System.currentTimeMillis()
)
