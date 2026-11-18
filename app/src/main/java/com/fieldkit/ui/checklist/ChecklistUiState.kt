package com.fieldkit.ui.checklist

import com.fieldkit.domain.model.ChecklistItem
import com.fieldkit.domain.model.InspectionSection

data class ChecklistUiState(
    val isLoading: Boolean = true,
    val inspectionId: String = "",
    val sections: List<InspectionSection> = emptyList(),
    val itemsBySection: Map<String, List<ChecklistItem>> = emptyMap(),
    val validationErrors: Map<String, String> = emptyMap(),
    val isDraftSaved: Boolean = true
)
