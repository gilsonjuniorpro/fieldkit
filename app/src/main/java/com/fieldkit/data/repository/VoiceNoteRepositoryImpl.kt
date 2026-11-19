package com.fieldkit.data.repository

import com.fieldkit.data.local.dao.VoiceNoteDao
import com.fieldkit.data.local.entity.toDomainModel
import com.fieldkit.data.local.entity.toEntity
import com.fieldkit.domain.model.VoiceNote
import com.fieldkit.domain.repository.VoiceNoteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class VoiceNoteRepositoryImpl @Inject constructor(
    private val dao: VoiceNoteDao
) : VoiceNoteRepository {

    override fun getVoiceNotesForInspection(inspectionId: String): Flow<List<VoiceNote>> {
        return dao.getVoiceNotesForInspection(inspectionId).map { list ->
            list.map { entity -> entity.toDomainModel() }
        }
    }

    override suspend fun addVoiceNote(voiceNote: VoiceNote) {
        dao.insertVoiceNote(voiceNote.toEntity())
    }

    override suspend fun deleteVoiceNote(id: String) {
        dao.deleteVoiceNote(id)
    }
}
