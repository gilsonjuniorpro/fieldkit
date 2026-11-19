package com.fieldkit.ui.incident

import com.fieldkit.domain.model.Incident

data class IncidentListUiState(
    val isLoading: Boolean = true,
    val inspectionId: String = "",
    val incidents: List<Incident> = emptyList(),
    val totalEstimatedCost: Double = 0.0
)
