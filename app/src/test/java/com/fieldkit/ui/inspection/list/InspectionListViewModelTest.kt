package com.fieldkit.ui.inspection.list

import app.cash.turbine.test
import com.fieldkit.domain.model.Inspection
import com.fieldkit.domain.model.InspectionRoom
import com.fieldkit.domain.model.InspectionStatus
import com.fieldkit.domain.model.InspectionType
import com.fieldkit.domain.repository.InspectionRepository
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

class LocalInspectionRepo : InspectionRepository {
    private val state = MutableStateFlow<List<Inspection>>(emptyList())

    override fun getInspections(): Flow<List<Inspection>> = state
    override fun getInspectionById(id: String): Flow<Inspection?> = state.map { l -> l.find { it.id == id } }
    override suspend fun insertInspection(inspection: Inspection) {}
    override suspend fun updateInspection(inspection: Inspection) {}
    override suspend fun deleteInspection(id: String) {}
    override suspend fun createExitInspection(entryInspectionId: String): Inspection? = null
    override suspend fun seedInitialData() {
        state.value = listOf(
            Inspection(id = "1", title = "Vistoria Apto 101", address = "A", clientName = "B", type = InspectionType.ENTRADA, status = InspectionStatus.EM_ANDAMENTO, scheduledDate = "01/01/2026"),
            Inspection(id = "2", title = "Vistoria Casa", address = "C", clientName = "D", type = InspectionType.SAIDA, status = InspectionStatus.PENDENTE, scheduledDate = "02/01/2026")
        )
    }
}

@OptIn(ExperimentalCoroutinesApi::class)
class InspectionListViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: LocalInspectionRepo
    private lateinit var viewModel: InspectionListViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        repository = LocalInspectionRepo()
        viewModel = InspectionListViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun uiState_loadsInitialData() = runTest {
        viewModel.uiState.test {
            val initial = awaitItem()
            assertTrue(initial.isLoading)

            testDispatcher.scheduler.advanceUntilIdle()

            val loaded = awaitItem()
            assertFalse(loaded.isLoading)
            assertEquals(2, loaded.inspections.size)
        }
    }

    @Test
    fun searchFilter_filtersByQuery() = runTest {
        viewModel.uiState.test {
            awaitItem()
            testDispatcher.scheduler.advanceUntilIdle()
            awaitItem()

            viewModel.onSearchQueryChanged("Apto")
            testDispatcher.scheduler.advanceUntilIdle()

            val filtered = awaitItem()
            assertEquals(1, filtered.inspections.size)
            assertEquals("Vistoria Apto 101", filtered.inspections[0].title)
        }
    }

    @Test
    fun statusFilter_filtersByStatus() = runTest {
        viewModel.uiState.test {
            awaitItem()
            testDispatcher.scheduler.advanceUntilIdle()
            awaitItem()

            viewModel.onStatusFilterSelected(InspectionStatus.PENDENTE)
            testDispatcher.scheduler.advanceUntilIdle()

            val filtered = awaitItem()
            assertEquals(1, filtered.inspections.size)
            assertEquals(InspectionStatus.PENDENTE, filtered.inspections[0].status)
        }
    }

    @Test
    fun typeFilter_filtersByType() = runTest {
        viewModel.uiState.test {
            awaitItem()
            testDispatcher.scheduler.advanceUntilIdle()
            awaitItem()

            viewModel.onTypeFilterSelected(InspectionType.SAIDA)
            testDispatcher.scheduler.advanceUntilIdle()

            val filtered = awaitItem()
            assertEquals(1, filtered.inspections.size)
            assertEquals(InspectionType.SAIDA, filtered.inspections[0].type)
        }
    }
}
