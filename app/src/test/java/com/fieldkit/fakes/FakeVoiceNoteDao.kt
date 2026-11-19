package com.fieldkit.fakes

import com.fieldkit.data.local.dao.VoiceNoteDao
import com.fieldkit.data.local.entity.VoiceNoteEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeVoiceNoteDao : VoiceNoteDao {
    private val state = MutableStateFlow<List<VoiceNoteEntity>>(emptyList())

    override fun getVoiceNotesForInspection(inspectionId: String): Flow<List<VoiceNoteEntity>> {
        return state.map { list -> list.filter { it.inspectionId == inspectionId } }
    }

    override suspend fun insertVoiceNote(voiceNote: VoiceNoteEntity): Long {
        val current = state.value.toMutableList()
        current.removeAll { it.id == voiceNote.id }
        current.add(voiceNote)
        state.value = current
        return 1L
    }

    override suspend fun deleteVoiceNote(id: String): Int {
        val current = state.value.toMutableList()
        val removed = current.removeAll { it.id == id }
        state.value = current
        return if (removed) 1 else 0
    }
}
