package com.fieldkit.ui.adaptive

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class AdaptiveLayoutHelperTest {

    private lateinit var helper: AdaptiveLayoutHelper

    @Before
    fun setUp() {
        helper = AdaptiveLayoutHelper()
    }

    @Test
    fun getWindowSizeClass_returnsCompact_forPhoneWidth() {
        val sizeClass = helper.getWindowSizeClass(411)
        assertEquals(WindowSizeClass.COMPACT, sizeClass)
        assertFalse(helper.shouldShowTwoPaneLayout(411))
    }

    @Test
    fun getWindowSizeClass_returnsExpanded_forTabletWidth() {
        val sizeClass = helper.getWindowSizeClass(900)
        assertEquals(WindowSizeClass.EXPANDED, sizeClass)
        assertTrue(helper.shouldShowTwoPaneLayout(900))
    }
}
