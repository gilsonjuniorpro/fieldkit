package com.fieldkit.util

import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class FieldKitReleaseValidatorTest {

    private lateinit var validator: FieldKitReleaseValidator

    @Before
    fun setUp() {
        validator = FieldKitReleaseValidator()
    }

    @Test
    fun isReadyForRelease_returnsTrue() {
        assertTrue(validator.isReadyForRelease())
    }
}
