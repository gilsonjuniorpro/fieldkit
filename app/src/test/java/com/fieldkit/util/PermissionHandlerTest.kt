package com.fieldkit.util

import org.junit.Assert.assertEquals
import org.junit.Test

class PermissionHandlerTest {

    @Test
    fun permissionStateEnum_hasExpectedValues() {
        val states = PermissionState.values()
        assertEquals(3, states.size)
        assertEquals(PermissionState.GRANTED, PermissionState.valueOf("GRANTED"))
    }
}
