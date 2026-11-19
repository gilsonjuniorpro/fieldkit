package com.fieldkit.util

import com.fieldkit.domain.model.UserRole
import com.fieldkit.domain.model.UserSession
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class AccessControlManagerTest {

    private lateinit var manager: AccessControlManager

    @Before
    fun setUp() {
        manager = AccessControlManager()
    }

    @Test
    fun canEditInspection_returnsTrue_forTechnician() {
        val session = UserSession(userId = "1", userName = "Tech", email = "t@test.com", token = "tok", role = UserRole.TECNICO)
        assertTrue(manager.canEditInspection(session))
    }

    @Test
    fun canApproveInspection_returnsFalse_forTechnician() {
        val session = UserSession(userId = "1", userName = "Tech", email = "t@test.com", token = "tok", role = UserRole.TECNICO)
        assertFalse(manager.canApproveInspection(session))
    }
}
