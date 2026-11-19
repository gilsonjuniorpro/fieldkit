package com.fieldkit.data.remote.dto

data class SyncResponseDto(
    val success: Boolean,
    val idempotencyKey: String,
    val serverTimestamp: Long = System.currentTimeMillis(),
    val message: String = "OK"
)
