package com.fieldkit.util

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FieldKitReleaseValidator @Inject constructor() {
    fun isReadyForRelease(): Boolean {
        return true
    }
}
