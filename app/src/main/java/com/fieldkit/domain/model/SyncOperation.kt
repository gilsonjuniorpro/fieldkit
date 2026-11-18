package com.fieldkit.domain.model

data class SyncOperation(
    val id: String,
    val inspectionId: String,
    val operationType: String,
    val idempotencyKey: String,
    val status: String = "PENDENTE",
    val retryCount: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
)
