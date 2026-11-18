package com.fieldkit.ui.checklist

import androidx.lifecycle.SavedStateHandle
import app.cash.turbine.test
import com.fieldkit.domain.model.ChecklistItem
import com.fieldkit.domain.model.ChecklistItemType
import com.fieldkit.fakes.FakeChecklistRepository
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
class ChecklistViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: FakeChecklistRepository

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        repository = FakeChecklistRepository()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun uiState_loadsSectionsAndItems() = runTest {
        val savedStateHandle = SavedStateHandle(mapOf("inspectionId" to "insp-001"))
        val viewModel = ChecklistViewModel(repository, savedStateHandle)

        viewModel.uiState.test {
            val initial = awaitItem()
            assertTrue(initial.isLoading)

            testDispatcher.scheduler.advanceUntilIdle()

            val loaded = awaitItem()
            assertFalse(loaded.isLoading)
            assertEquals(1, loaded.sections.size)
        }
    }

    @Test
    fun conditionalRule_flagsError_whenIssueHasNoDescription() = runTest {
        val savedStateHandle = SavedStateHandle(mapOf("inspectionId" to "insp-001"))
        val viewModel = ChecklistViewModel(repository, savedStateHandle)
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.uiState.test {
            val state = awaitItem()
            val item = state.itemsBySection["sec-1"]?.firstOrNull()
            assertNotNull(item)

            // Toggle issue without description
            viewModel.onItemIssueToggled(item!!, true)
            testDispatcher.scheduler.advanceUntilIdle()

            val updatedState = awaitItem()
            assertTrue(updatedState.validationErrors.containsKey("item-1"))
        }
    }
}
