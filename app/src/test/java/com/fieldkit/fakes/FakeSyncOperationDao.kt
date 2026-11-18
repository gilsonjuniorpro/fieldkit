package com.fieldkit.fakes

import com.fieldkit.data.local.dao.SyncOperationDao
import com.fieldkit.data.local.entity.SyncOperationEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeSyncOperationDao : SyncOperationDao {
    private val state = MutableStateFlow<List<SyncOperationEntity>>(emptyList())

    override fun getPendingOperations(): Flow<List<SyncOperationEntity>> {
        return state.map { list -> list.filter { it.status == "PENDENTE" } }
    }

    override suspend fun insertOperation(operation: SyncOperationEntity): Long {
        val current = state.value.toMutableList()
        current.removeAll { it.id == operation.id }
        current.add(operation)
        state.value = current
        return 1L
    }

    override suspend fun updateOperation(operation: SyncOperationEntity): Int {
        val current = state.value.toMutableList()
        current.removeAll { it.id == operation.id }
        current.add(operation)
        state.value = current
        return 1
    }

    override suspend fun deleteOperation(id: String): Int {
        val current = state.value.toMutableList()
        val removed = current.removeAll { it.id == id }
        state.value = current
        return if (removed) 1 else 0
    }
}
