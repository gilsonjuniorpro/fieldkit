package com.fieldkit.data.repository

import com.fieldkit.data.local.dao.SyncOperationDao
import com.fieldkit.data.local.entity.toDomainModel
import com.fieldkit.data.local.entity.toEntity
import com.fieldkit.domain.model.SyncOperation
import com.fieldkit.domain.repository.SyncRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SyncRepositoryImpl @Inject constructor(
    private val syncOperationDao: SyncOperationDao
) : SyncRepository {

    override fun getPendingOperations(): Flow<List<SyncOperation>> {
        return syncOperationDao.getPendingOperations().map { list ->
            list.map { it.toDomainModel() }
        }
    }

    override suspend fun enqueueOperation(operation: SyncOperation) {
        syncOperationDao.insertOperation(operation.toEntity())
    }

    override suspend fun updateOperation(operation: SyncOperation) {
        syncOperationDao.updateOperation(operation.toEntity())
    }

    override suspend fun deleteOperation(id: String) {
        syncOperationDao.deleteOperation(id)
    }
}
