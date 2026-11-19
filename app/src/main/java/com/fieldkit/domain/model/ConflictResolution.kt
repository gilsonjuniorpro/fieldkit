package com.fieldkit.domain.model

data class ConflictResolution(
    val fieldId: String,
    val localValue: String,
    val remoteValue: String,
    val resolvedValue: String,
    val hasConflict: Boolean
)
