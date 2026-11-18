package com.fieldkit.domain.model

data class Signature(
    val id: String,
    val inspectionId: String,
    val signerName: String,
    val signerRole: String,
    val signerDocument: String,
    val signaturePath: String,
    val createdAt: Long = System.currentTimeMillis()
)
