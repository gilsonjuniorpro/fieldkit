package com.fieldkit.domain.repository

import com.fieldkit.domain.model.VoiceNote
import kotlinx.coroutines.flow.Flow

interface VoiceNoteRepository {
    fun getVoiceNotesForInspection(inspectionId: String): Flow<List<VoiceNote>>
    suspend fun addVoiceNote(voiceNote: VoiceNote)
    suspend fun deleteVoiceNote(id: String)
}
