package com.fieldkit.data.repository

import com.fieldkit.data.local.dao.SignatureDao
import com.fieldkit.data.local.entity.toDomainModel
import com.fieldkit.data.local.entity.toEntity
import com.fieldkit.domain.model.Signature
import com.fieldkit.domain.repository.SignatureRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SignatureRepositoryImpl @Inject constructor(
    private val signatureDao: SignatureDao
) : SignatureRepository {

    override fun getSignaturesForInspection(inspectionId: String): Flow<List<Signature>> {
        return signatureDao.getSignaturesForInspection(inspectionId).map { list ->
            list.map { it.toDomainModel() }
        }
    }

    override suspend fun addSignature(signature: Signature) {
        signatureDao.insertSignature(signature.toEntity())
    }

    override suspend fun deleteSignature(id: String) {
        signatureDao.deleteSignature(id)
    }
}
