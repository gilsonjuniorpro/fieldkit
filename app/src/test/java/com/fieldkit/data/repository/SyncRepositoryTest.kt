package com.fieldkit.data.repository

import com.fieldkit.domain.model.SyncOperation
import com.fieldkit.fakes.FakeSyncOperationDao
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class SyncRepositoryTest {

    private lateinit var dao: FakeSyncOperationDao
    private lateinit var repository: SyncRepositoryImpl

    @Before
    fun setUp() {
        dao = FakeSyncOperationDao()
        repository = SyncRepositoryImpl(dao)
    }

    @Test
    fun enqueueOperation_storesPendingOperation() = runTest {
        val op = SyncOperation(
            id = "op-1",
            inspectionId = "insp-001",
            operationType = "UPLOAD_INSPECTION",
            idempotencyKey = "key-123"
        )

        repository.enqueueOperation(op)

        val pending = repository.getPendingOperations().first()
        assertEquals(1, pending.size)
        assertEquals("key-123", pending[0].idempotencyKey)
    }

    @Test
    fun updateOperation_changesStatusInDao() = runTest {
        val op = SyncOperation(
            id = "op-2",
            inspectionId = "insp-001",
            operationType = "UPLOAD_EVIDENCE",
            idempotencyKey = "key-456",
            status = "PENDENTE"
        )
        repository.enqueueOperation(op)

        val updated = op.copy(status = "CONCLUIDO")
        repository.updateOperation(updated)

        val pending = repository.getPendingOperations().first()
        assertEquals(0, pending.size)
    }
}
