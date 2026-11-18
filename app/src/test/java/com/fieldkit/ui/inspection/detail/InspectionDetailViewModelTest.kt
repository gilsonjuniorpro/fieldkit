package com.fieldkit.ui.inspection.detail

import androidx.lifecycle.SavedStateHandle
import app.cash.turbine.test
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
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class InspectionDetailViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: FakeInspectionRepository

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        repository = FakeInspectionRepository()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun uiState_loadsExistingInspection() = runTest {
        repository.seedInitialData()
        val savedStateHandle = SavedStateHandle(mapOf("inspectionId" to "insp-001"))
        val viewModel = InspectionDetailViewModel(repository, savedStateHandle)

        viewModel.uiState.test {
            val initial = awaitItem()
            assertTrue(initial.isLoading)

            testDispatcher.scheduler.advanceUntilIdle()

            val loaded = awaitItem()
            assertFalse(loaded.isLoading)
            assertNotNull(loaded.inspection)
            assertEquals("Vistoria Apto 101", loaded.inspection?.title)
        }
    }

    @Test
    fun uiState_returnsError_whenInspectionNotFound() = runTest {
        val savedStateHandle = SavedStateHandle(mapOf("inspectionId" to "non-existing"))
        val viewModel = InspectionDetailViewModel(repository, savedStateHandle)

        viewModel.uiState.test {
            val initial = awaitItem()
            assertTrue(initial.isLoading)

            testDispatcher.scheduler.advanceUntilIdle()

            val loaded = awaitItem()
            assertFalse(loaded.isLoading)
            assertEquals("Vistoria não encontrada.", loaded.errorMessage)
        }
    }
}
