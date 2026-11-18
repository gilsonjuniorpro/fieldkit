package com.fieldkit.ui.signature

import com.fieldkit.domain.model.Signature

data class SignatureUiState(
    val isLoading: Boolean = true,
    val inspectionId: String = "",
    val signatures: List<Signature> = emptyList(),
    val errorMessage: String? = null
)
