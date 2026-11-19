package com.fieldkit.domain.model

import com.fieldkit.data.local.dao.InspectionDao
import com.fieldkit.data.local.entity.InspectionEntity
import com.fieldkit.data.repository.InspectionRepositoryImpl
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Before
import org.junit.Test

class LocalFakeInspectionDao : InspectionDao {
    private val state = MutableStateFlow<List<InspectionEntity>>(emptyList())

    override fun getInspections(): Flow<List<InspectionEntity>> = state

    override fun getInspectionById(id: String): Flow<InspectionEntity?> {
        return state.map { list -> list.find { it.id == id } }
    }

    override suspend fun getCount(): Int = state.value.size

    override suspend fun insertInspection(inspection: InspectionEntity): Long {
        val current = state.value.toMutableList()
        current.removeAll { it.id == inspection.id }
        current.add(inspection)
        state.value = current
        return 1L
    }

    override suspend fun insertInspections(inspections: List<InspectionEntity>): List<Long> {
        val current = state.value.toMutableList()
        inspections.forEach { newEntity ->
            current.removeAll { it.id == newEntity.id }
            current.add(newEntity)
        }
        state.value = current
        return inspections.map { 1L }
    }

    override suspend fun updateInspection(inspection: InspectionEntity): Int {
        insertInspection(inspection)
        return 1
    }

    override suspend fun deleteInspection(id: String): Int {
        val current = state.value.toMutableList()
        val removed = current.removeAll { it.id == id }
        state.value = current
        return if (removed) 1 else 0
    }
}

class ExitInspectionPairingTest {

    private lateinit var dao: LocalFakeInspectionDao
    private lateinit var repository: InspectionRepositoryImpl

    @Before
    fun setUp() {
        dao = LocalFakeInspectionDao()
        repository = InspectionRepositoryImpl(dao)
    }

    @Test
    fun createExitInspection_createsPairedExitInspection_withParentReference() = runTest {
        val entry = Inspection(
            id = "entry-100",
            title = "Vistoria de Entrada - Apto 50",
            address = "Rua A",
            clientName = "Cliente A",
            type = InspectionType.ENTRADA,
            status = InspectionStatus.CONCLUIDA,
            scheduledDate = "01/01/2026",
            templateVersion = 2
        )
        repository.insertInspection(entry)

        val exitInspection = repository.createExitInspection("entry-100")
        assertNotNull(exitInspection)
        assertEquals(InspectionType.SAIDA, exitInspection?.type)
        assertEquals("entry-100", exitInspection?.parentInspectionId)
        assertEquals(2, exitInspection?.templateVersion)
    }
}
