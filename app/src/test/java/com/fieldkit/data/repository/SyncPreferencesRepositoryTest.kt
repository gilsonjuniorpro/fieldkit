package com.fieldkit.data.repository

import com.fieldkit.domain.model.SyncPreferences
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class SyncPreferencesRepositoryTest {

    private lateinit var repository: SyncPreferencesRepositoryImpl

    @Before
    fun setUp() {
        repository = SyncPreferencesRepositoryImpl()
    }

    @Test
    fun getSyncPreferences_returnsDefaultWifiOnly() = runTest {
        val prefs = repository.getSyncPreferences().first()
        assertTrue(prefs.onlyOnWifi)
    }

    @Test
    fun updatePreferences_updatesPreferencesState() = runTest {
        val updated = SyncPreferences(onlyOnWifi = false, autoCleanLocalPhotos = true)
        repository.updatePreferences(updated)

        val prefs = repository.getSyncPreferences().first()
        assertEquals(false, prefs.onlyOnWifi)
        assertEquals(true, prefs.autoCleanLocalPhotos)
    }
}
