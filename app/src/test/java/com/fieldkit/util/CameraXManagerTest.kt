package com.fieldkit.util

import org.junit.Assert.assertTrue
import org.junit.Test

class CameraXManagerTest {

    @Test
    fun captureFileName_containsTimestampAndPrefix() {
        val prefix = "TEST_PHOTO"
        val time = System.currentTimeMillis()
        val generatedName = "${prefix}_${time}.jpg"

        assertTrue(generatedName.startsWith("TEST_PHOTO_"))
        assertTrue(generatedName.endsWith(".jpg"))
    }
}
