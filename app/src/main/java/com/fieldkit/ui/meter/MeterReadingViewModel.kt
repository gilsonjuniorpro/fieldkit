package com.fieldkit.ui.meter

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fieldkit.domain.model.MeterReading
import com.fieldkit.domain.repository.MeterReadingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class MeterReadingViewModel @Inject constructor(
    private val repository: MeterReadingRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val inspectionId: String = checkNotNull(savedStateHandle["inspectionId"])

    private val _uiState = MutableStateFlow(MeterReadingUiState(isLoading = true, inspectionId = inspectionId))
    val uiState: StateFlow<MeterReadingUiState> = _uiState.asStateFlow()

    init {
        loadReadings()
    }

    private fun loadReadings() {
        viewModelScope.launch {
            repository.getReadingsForInspection(inspectionId).collect { list ->
                _uiState.value = MeterReadingUiState(isLoading = false, inspectionId = inspectionId, readings = list)
            }
        }
    }

    fun addMeterReading(type: String, value: String) {
        viewModelScope.launch {
            val reading = MeterReading(
                id = UUID.randomUUID().toString(),
                inspectionId = inspectionId,
                meterType = type,
                value = value
            )
            repository.addReading(reading)
        }
    }
}
