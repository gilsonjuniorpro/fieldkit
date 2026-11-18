package com.fieldkit.domain.repository

import com.fieldkit.domain.model.Signature
import kotlinx.coroutines.flow.Flow

interface SignatureRepository {
    fun getSignaturesForInspection(inspectionId: String): Flow<List<Signature>>
    suspend fun addSignature(signature: Signature)
    suspend fun deleteSignature(id: String)
}
