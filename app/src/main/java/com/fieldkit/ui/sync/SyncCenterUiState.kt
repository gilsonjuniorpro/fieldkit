package com.fieldkit.ui.sync

import com.fieldkit.domain.model.SyncOperation

data class SyncCenterUiState(
    val isLoading: Boolean = true,
    val pendingOperations: List<SyncOperation> = emptyList(),
    val totalPendingCount: Int = 0,
    val isSyncing: Boolean = false,
    val errorMessage: String? = null
)
