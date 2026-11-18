package com.fieldkit.ui.sync

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fieldkit.domain.repository.SyncRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SyncCenterViewModel @Inject constructor(
    private val syncRepository: SyncRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SyncCenterUiState(isLoading = true))
    val uiState: StateFlow<SyncCenterUiState> = _uiState.asStateFlow()

    init {
        loadPendingOperations()
    }

    private fun loadPendingOperations() {
        viewModelScope.launch {
            syncRepository.getPendingOperations().collect { list ->
                _uiState.value = SyncCenterUiState(
                    isLoading = false,
                    pendingOperations = list,
                    totalPendingCount = list.size
                )
            }
        }
    }

    fun triggerManualSync() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isSyncing = true)
            // Process sync queue
            val currentOps = _uiState.value.pendingOperations
            for (op in currentOps) {
                syncRepository.deleteOperation(op.id)
            }
            _uiState.value = _uiState.value.copy(isSyncing = false)
        }
    }
}
