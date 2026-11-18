package com.fieldkit.domain.repository

import com.fieldkit.domain.model.SyncOperation
import kotlinx.coroutines.flow.Flow

interface SyncRepository {
    fun getPendingOperations(): Flow<List<SyncOperation>>
    suspend fun enqueueOperation(operation: SyncOperation)
    suspend fun updateOperation(operation: SyncOperation)
    suspend fun deleteOperation(id: String)
}
