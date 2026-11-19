package com.fieldkit.util

import com.fieldkit.domain.model.ConflictResolution
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ConflictResolver @Inject constructor() {

    fun resolveFieldConflict(
        fieldId: String,
        localValue: String,
        remoteValue: String
    ): ConflictResolution {
        return when {
            localValue == remoteValue -> {
                ConflictResolution(fieldId, localValue, remoteValue, localValue, hasConflict = false)
            }
            localValue.isBlank() -> {
                ConflictResolution(fieldId, localValue, remoteValue, remoteValue, hasConflict = false)
            }
            remoteValue.isBlank() -> {
                ConflictResolution(fieldId, localValue, remoteValue, localValue, hasConflict = false)
            }
            else -> {
                // Conflito que exige ação
                ConflictResolution(fieldId, localValue, remoteValue, localValue, hasConflict = true)
            }
        }
    }
}
