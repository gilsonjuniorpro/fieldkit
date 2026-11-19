package com.fieldkit.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.fieldkit.domain.model.VoiceNote

@Entity(tableName = "voice_notes")
data class VoiceNoteEntity(
    @PrimaryKey
    val id: String,
    val inspectionId: String,
    val roomId: String,
    val audioFilePath: String,
    val durationMs: Long,
    val createdAt: Long
)

fun VoiceNoteEntity.toDomainModel(): VoiceNote = VoiceNote(
    id = id,
    inspectionId = inspectionId,
    roomId = roomId,
    audioFilePath = audioFilePath,
    durationMs = durationMs,
    createdAt = createdAt
)

fun VoiceNote.toEntity(): VoiceNoteEntity = VoiceNoteEntity(
    id = id,
    inspectionId = inspectionId,
    roomId = roomId,
    audioFilePath = audioFilePath,
    durationMs = durationMs,
    createdAt = createdAt
)
