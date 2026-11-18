package com.fieldkit.ui.sync

import app.cash.turbine.test
import com.fieldkit.data.local.dao.SyncOperationDao
import com.fieldkit.data.local.entity.SyncOperationEntity
import com.fieldkit.data.repository.SyncRepositoryImpl
import com.fieldkit.domain.model.SyncOperation
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class LocalFakeSyncOperationDao : SyncOperationDao {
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

@OptIn(ExperimentalCoroutinesApi::class)
class SyncCenterViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var dao: LocalFakeSyncOperationDao
    private lateinit var repository: SyncRepositoryImpl

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        dao = LocalFakeSyncOperationDao()
        repository = SyncRepositoryImpl(dao)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun uiState_loadsPendingSyncOperations() = runTest {
        val op = SyncOperation(id = "op-100", inspectionId = "insp-001", operationType = "UPLOAD_INSPECTION", idempotencyKey = "k-100")
        repository.enqueueOperation(op)

        val viewModel = SyncCenterViewModel(repository)

        viewModel.uiState.test {
            val initial = awaitItem()
            assertTrue(initial.isLoading)

            testDispatcher.scheduler.advanceUntilIdle()

            val loaded = awaitItem()
            assertFalse(loaded.isLoading)
            assertEquals(1, loaded.totalPendingCount)
        }
    }
}
