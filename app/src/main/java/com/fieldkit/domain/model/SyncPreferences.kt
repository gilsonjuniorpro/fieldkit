package com.fieldkit.domain.model

data class SyncPreferences(
    val onlyOnWifi: Boolean = true,
    val autoCleanLocalPhotos: Boolean = false
)
