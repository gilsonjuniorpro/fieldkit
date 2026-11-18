package com.fieldkit.data.repository

import com.fieldkit.data.local.dao.EvidenceDao
import com.fieldkit.data.local.entity.toDomainModel
import com.fieldkit.data.local.entity.toEntity
import com.fieldkit.domain.model.Evidence
import com.fieldkit.domain.repository.EvidenceRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EvidenceRepositoryImpl @Inject constructor(
    private val evidenceDao: EvidenceDao
) : EvidenceRepository {

    override fun getEvidencesForInspection(inspectionId: String): Flow<List<Evidence>> {
        return evidenceDao.getEvidencesForInspection(inspectionId).map { list ->
            list.map { it.toDomainModel() }
        }
    }

    override fun getEvidencesForRoom(roomId: String): Flow<List<Evidence>> {
        return evidenceDao.getEvidencesForRoom(roomId).map { list ->
            list.map { it.toDomainModel() }
        }
    }

    override suspend fun addEvidence(evidence: Evidence) {
        evidenceDao.insertEvidence(evidence.toEntity())
    }

    override suspend fun deleteEvidence(id: String) {
        evidenceDao.deleteEvidence(id)
    }
}
