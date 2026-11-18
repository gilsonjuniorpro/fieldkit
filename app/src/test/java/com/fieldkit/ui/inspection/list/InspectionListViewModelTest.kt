package com.fieldkit.ui.inspection.list

import app.cash.turbine.test
import com.fieldkit.domain.model.InspectionStatus
import com.fieldkit.fakes.FakeInspectionRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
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

@OptIn(ExperimentalCoroutinesApi::class)
class InspectionListViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: FakeInspectionRepository
    private lateinit var viewModel: InspectionListViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        repository = FakeInspectionRepository()
        viewModel = InspectionListViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun uiState_loadsInitialData() = runTest {
        viewModel.uiState.test {
            // First item is initial state
            val initial = awaitItem()
            assertTrue(initial.isLoading)

            // Advance dispatcher to run combine & seed
            testDispatcher.scheduler.advanceUntilIdle()

            val loaded = awaitItem()
            assertFalse(loaded.isLoading)
            assertEquals(2, loaded.inspections.size)
        }
    }

    @Test
    fun searchFilter_filtersByQuery() = runTest {
        viewModel.uiState.test {
            awaitItem() // Initial loading
            testDispatcher.scheduler.advanceUntilIdle()
            awaitItem() // Initial loaded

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
            awaitItem() // Initial loading
            testDispatcher.scheduler.advanceUntilIdle()
            awaitItem() // Initial loaded

            viewModel.onStatusFilterSelected(InspectionStatus.PENDENTE)
            testDispatcher.scheduler.advanceUntilIdle()

            val filtered = awaitItem()
            assertEquals(1, filtered.inspections.size)
            assertEquals(InspectionStatus.PENDENTE, filtered.inspections[0].status)
        }
    }
}
