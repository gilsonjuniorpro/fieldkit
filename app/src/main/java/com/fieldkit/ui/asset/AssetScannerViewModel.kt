package com.fieldkit.ui.asset

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fieldkit.domain.repository.AssetRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AssetScannerViewModel @Inject constructor(
    private val repository: AssetRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AssetScannerUiState())
    val uiState: StateFlow<AssetScannerUiState> = _uiState.asStateFlow()

    fun onCodeScanned(code: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isScanning = true, scannedCode = code)
            val asset = repository.findAssetByCode(code)
            if (asset != null) {
                _uiState.value = AssetScannerUiState(
                    isScanning = false,
                    scannedCode = code,
                    foundAsset = asset
                )
            } else {
                _uiState.value = AssetScannerUiState(
                    isScanning = false,
                    scannedCode = code,
                    errorMessage = "Ativo não encontrado para o código: $code"
                )
            }
        }
    }
}
