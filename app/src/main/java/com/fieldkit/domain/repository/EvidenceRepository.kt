package com.fieldkit.domain.repository

import com.fieldkit.domain.model.Evidence
import kotlinx.coroutines.flow.Flow

interface EvidenceRepository {
    fun getEvidencesForInspection(inspectionId: String): Flow<List<Evidence>>
    fun getEvidencesForRoom(roomId: String): Flow<List<Evidence>>
    suspend fun addEvidence(evidence: Evidence)
    suspend fun deleteEvidence(id: String)
}
