package com.fieldkit.ui.annotation

import com.fieldkit.domain.model.PhotoAnnotation

data class PhotoAnnotationUiState(
    val isLoading: Boolean = true,
    val evidenceId: String = "",
    val annotations: List<PhotoAnnotation> = emptyList()
)
