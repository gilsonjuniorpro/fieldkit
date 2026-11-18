package com.fieldkit.ui.evidence

import com.fieldkit.domain.model.Evidence

data class EvidenceListUiState(
    val isLoading: Boolean = true,
    val inspectionId: String = "",
    val evidences: List<Evidence> = emptyList(),
    val errorMessage: String? = null
)
