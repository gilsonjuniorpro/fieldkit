package com.fieldkit.ui.inspection.detail

import com.fieldkit.domain.model.Inspection

data class InspectionDetailUiState(
    val isLoading: Boolean = true,
    val inspection: Inspection? = null,
    val errorMessage: String? = null
)
