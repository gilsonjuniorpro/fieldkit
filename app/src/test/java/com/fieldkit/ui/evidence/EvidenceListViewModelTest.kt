package com.fieldkit.ui.evidence

import androidx.lifecycle.SavedStateHandle
import app.cash.turbine.test
import com.fieldkit.domain.model.Evidence
import com.fieldkit.domain.repository.EvidenceRepository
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

class LocalFakeEvidenceRepository : EvidenceRepository {
    private val state = MutableStateFlow<List<Evidence>>(emptyList())

    override fun getEvidencesForInspection(inspectionId: String): Flow<List<Evidence>> {
        return state.map { list -> list.filter { it.inspectionId == inspectionId } }
    }

    override fun getEvidencesForRoom(roomId: String): Flow<List<Evidence>> {
        return state.map { list -> list.filter { it.roomId == roomId } }
    }

    override suspend fun addEvidence(evidence: Evidence) {
        val current = state.value.toMutableList()
        current.add(evidence)
        state.value = current
    }

    override suspend fun deleteEvidence(id: String) {
        val current = state.value.toMutableList()
        current.removeAll { it.id == id }
        state.value = current
    }
}

@OptIn(ExperimentalCoroutinesApi::class)
class EvidenceListViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: LocalFakeEvidenceRepository

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        repository = LocalFakeEvidenceRepository()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun uiState_loadsEvidencesForInspection() = runTest {
        repository.addEvidence(
            Evidence(id = "ev-10", inspectionId = "insp-001", roomId = "r1", filePath = "/file1.jpg", caption = "Legenda 1")
        )
        val savedStateHandle = SavedStateHandle(mapOf("inspectionId" to "insp-001"))
        val viewModel = EvidenceListViewModel(repository, savedStateHandle)

        viewModel.uiState.test {
            val initial = awaitItem()
            assertTrue(initial.isLoading)

            testDispatcher.scheduler.advanceUntilIdle()

            val loaded = awaitItem()
            assertFalse(loaded.isLoading)
            assertEquals(1, loaded.evidences.size)
            assertEquals("Legenda 1", loaded.evidences[0].caption)
        }
    }

    @Test
    fun addSimulatedEvidence_addsNewItem() = runTest {
        val savedStateHandle = SavedStateHandle(mapOf("inspectionId" to "insp-001"))
        val viewModel = EvidenceListViewModel(repository, savedStateHandle)

        viewModel.uiState.test {
            val initial = awaitItem()
            assertTrue(initial.isLoading)

            testDispatcher.scheduler.advanceUntilIdle()

            val emptyState = awaitItem()
            assertEquals(0, emptyState.evidences.size)

            viewModel.addSimulatedEvidence("Nova Foto", "OCORRÊNCIA")
            testDispatcher.scheduler.advanceUntilIdle()

            val updated = awaitItem()
            assertEquals(1, updated.evidences.size)
            assertEquals("Nova Foto", updated.evidences[0].caption)
        }
    }
}
