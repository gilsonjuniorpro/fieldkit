package com.fieldkit.ui.comparator

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fieldkit.domain.model.SideBySidePhotoComparison
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SideBySidePhotoViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(SideBySidePhotoUiState(isLoading = true))
    val uiState: StateFlow<SideBySidePhotoUiState> = _uiState.asStateFlow()

    init {
        loadComparisons()
    }

    private fun loadComparisons() {
        viewModelScope.launch {
            val list = listOf(
                SideBySidePhotoComparison(
                    roomName = "Sala de Estar",
                    itemName = "Pintura da Parede Principal",
                    entryPhotoPath = "/data/storage/entry_p1.jpg",
                    exitPhotoPath = "/data/storage/exit_p1.jpg"
                )
            )
            _uiState.value = SideBySidePhotoUiState(isLoading = false, comparisons = list)
        }
    }
}
