package com.fieldkit.ui.inspection.list

import com.fieldkit.domain.model.Inspection
import com.fieldkit.domain.model.InspectionStatus

data class InspectionListUiState(
    val isLoading: Boolean = true,
    val inspections: List<Inspection> = emptyList(),
    val searchQuery: String = "",
    val selectedStatusFilter: InspectionStatus? = null,
    val errorMessage: String? = null
)
