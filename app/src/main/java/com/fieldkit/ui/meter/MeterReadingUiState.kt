package com.fieldkit.ui.meter

import com.fieldkit.domain.model.MeterReading

data class MeterReadingUiState(
    val isLoading: Boolean = true,
    val inspectionId: String = "",
    val readings: List<MeterReading> = emptyList()
)
