package com.fieldkit.ui.evidence

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fieldkit.domain.model.Evidence
import com.fieldkit.domain.repository.EvidenceRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class EvidenceListViewModel @Inject constructor(
    private val repository: EvidenceRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val inspectionId: String = checkNotNull(savedStateHandle["inspectionId"])

    private val _uiState = MutableStateFlow(EvidenceListUiState(isLoading = true, inspectionId = inspectionId))
    val uiState: StateFlow<EvidenceListUiState> = _uiState.asStateFlow()

    init {
        loadEvidences()
    }

    private fun loadEvidences() {
        viewModelScope.launch {
            repository.getEvidencesForInspection(inspectionId).collect { list ->
                _uiState.value = EvidenceListUiState(
                    isLoading = false,
                    inspectionId = inspectionId,
                    evidences = list
                )
            }
        }
    }

    fun addSimulatedEvidence(caption: String, category: String) {
        viewModelScope.launch {
            val newEvidence = Evidence(
                id = UUID.randomUUID().toString(),
                inspectionId = inspectionId,
                roomId = "r1",
                filePath = "/data/storage/simulated_${System.currentTimeMillis()}.jpg",
                caption = caption,
                category = category
            )
            repository.addEvidence(newEvidence)
        }
    }

    fun deleteEvidence(id: String) {
        viewModelScope.launch {
            repository.deleteEvidence(id)
        }
    }
}
