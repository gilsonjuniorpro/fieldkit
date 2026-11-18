package com.fieldkit.ui.signature

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fieldkit.domain.model.Signature
import com.fieldkit.domain.repository.SignatureRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class SignatureViewModel @Inject constructor(
    private val repository: SignatureRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val inspectionId: String = checkNotNull(savedStateHandle["inspectionId"])

    private val _uiState = MutableStateFlow(SignatureUiState(isLoading = true, inspectionId = inspectionId))
    val uiState: StateFlow<SignatureUiState> = _uiState.asStateFlow()

    init {
        loadSignatures()
    }

    private fun loadSignatures() {
        viewModelScope.launch {
            repository.getSignaturesForInspection(inspectionId).collect { list ->
                _uiState.value = SignatureUiState(
                    isLoading = false,
                    inspectionId = inspectionId,
                    signatures = list
                )
            }
        }
    }

    fun saveSignature(name: String, role: String, document: String) {
        viewModelScope.launch {
            val newSignature = Signature(
                id = UUID.randomUUID().toString(),
                inspectionId = inspectionId,
                signerName = name,
                signerRole = role,
                signerDocument = document,
                signaturePath = "/data/storage/signature_${System.currentTimeMillis()}.png"
            )
            repository.addSignature(newSignature)
        }
    }
}
