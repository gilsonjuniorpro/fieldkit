package com.fieldkit.ui.comparator

import com.fieldkit.domain.model.SideBySidePhotoComparison

data class SideBySidePhotoUiState(
    val isLoading: Boolean = true,
    val comparisons: List<SideBySidePhotoComparison> = emptyList()
)
