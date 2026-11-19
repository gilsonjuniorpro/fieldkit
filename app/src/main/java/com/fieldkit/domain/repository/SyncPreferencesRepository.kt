package com.fieldkit.domain.repository

import com.fieldkit.domain.model.SyncPreferences
import kotlinx.coroutines.flow.Flow

interface SyncPreferencesRepository {
    fun getSyncPreferences(): Flow<SyncPreferences>
    suspend fun updatePreferences(preferences: SyncPreferences)
}
