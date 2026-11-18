package com.fieldkit.fakes

import com.fieldkit.data.local.dao.EvidenceDao
import com.fieldkit.data.local.entity.EvidenceEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeEvidenceDao : EvidenceDao {
    private val evidencesState = MutableStateFlow<List<EvidenceEntity>>(emptyList())

    override fun getEvidencesForInspection(inspectionId: String): Flow<List<EvidenceEntity>> {
        return evidencesState.map { list -> list.filter { it.inspectionId == inspectionId } }
    }

    override fun getEvidencesForRoom(roomId: String): Flow<List<EvidenceEntity>> {
        return evidencesState.map { list -> list.filter { it.roomId == roomId } }
    }

    override suspend fun insertEvidence(evidence: EvidenceEntity): Long {
        val current = evidencesState.value.toMutableList()
        current.removeAll { it.id == evidence.id }
        current.add(evidence)
        evidencesState.value = current
        return 1L
    }

    override suspend fun deleteEvidence(id: String): Int {
        val current = evidencesState.value.toMutableList()
        val removed = current.removeAll { it.id == id }
        evidencesState.value = current
        return if (removed) 1 else 0
    }
}
