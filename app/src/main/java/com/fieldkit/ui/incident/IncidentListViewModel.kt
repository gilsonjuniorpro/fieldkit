package com.fieldkit.ui.incident

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fieldkit.domain.model.Incident
import com.fieldkit.domain.repository.IncidentRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class IncidentListViewModel @Inject constructor(
    private val repository: IncidentRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val inspectionId: String = checkNotNull(savedStateHandle["inspectionId"])

    private val _uiState = MutableStateFlow(IncidentListUiState(isLoading = true, inspectionId = inspectionId))
    val uiState: StateFlow<IncidentListUiState> = _uiState.asStateFlow()

    init {
        loadIncidents()
    }

    private fun loadIncidents() {
        viewModelScope.launch {
            repository.getIncidentsForInspection(inspectionId).collect { list ->
                val totalCost = list.sumOf { it.estimatedCost }
                _uiState.value = IncidentListUiState(
                    isLoading = false,
                    inspectionId = inspectionId,
                    incidents = list,
                    totalEstimatedCost = totalCost
                )
            }
        }
    }

    fun addIncident(title: String, description: String, severity: String, cost: Double) {
        viewModelScope.launch {
            val incident = Incident(
                id = UUID.randomUUID().toString(),
                inspectionId = inspectionId,
                roomId = "r1",
                title = title,
                description = description,
                severity = severity,
                estimatedCost = cost
            )
            repository.addIncident(incident)
        }
    }
}
