package com.fieldkit.ui.asset

import com.fieldkit.domain.model.AssetIdentifier

data class AssetScannerUiState(
    val isScanning: Boolean = false,
    val scannedCode: String = "",
    val foundAsset: AssetIdentifier? = null,
    val errorMessage: String? = null
)
