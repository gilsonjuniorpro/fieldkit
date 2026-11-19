package com.fieldkit.data.repository

import com.fieldkit.domain.model.SyncPreferences
import com.fieldkit.domain.repository.SyncPreferencesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SyncPreferencesRepositoryImpl @Inject constructor() : SyncPreferencesRepository {

    private val preferencesFlow = MutableStateFlow(SyncPreferences(onlyOnWifi = true))

    override fun getSyncPreferences(): Flow<SyncPreferences> = preferencesFlow

    override suspend fun updatePreferences(preferences: SyncPreferences) {
        preferencesFlow.value = preferences
    }
}
