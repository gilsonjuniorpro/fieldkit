package com.fieldkit.ui.inspection.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fieldkit.domain.repository.InspectionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class InspectionDetailViewModel @Inject constructor(
    private val repository: InspectionRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val inspectionId: String = checkNotNull(savedStateHandle["inspectionId"])

    private val _uiState = MutableStateFlow(InspectionDetailUiState(isLoading = true))
    val uiState: StateFlow<InspectionDetailUiState> = _uiState.asStateFlow()

    init {
        loadInspection()
    }

    private fun loadInspection() {
        viewModelScope.launch {
            repository.getInspectionById(inspectionId).collect { inspection ->
                _uiState.value = if (inspection != null) {
                    InspectionDetailUiState(isLoading = false, inspection = inspection)
                } else {
                    InspectionDetailUiState(isLoading = false, errorMessage = "Vistoria não encontrada.")
                }
            }
        }
    }
}
