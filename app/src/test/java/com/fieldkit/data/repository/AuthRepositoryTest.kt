package com.fieldkit.data.repository

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

class AuthRepositoryTest {

    private lateinit var repository: AuthRepositoryImpl

    @Before
    fun setUp() {
        repository = AuthRepositoryImpl()
    }

    @Test
    fun getCurrentSession_returnsInitialMockSession() = runTest {
        val session = repository.getCurrentSession().first()
        assertNotNull(session)
        assertEquals("tecnico@fieldkit.com", session?.email)
    }

    @Test
    fun logout_clearsSession() = runTest {
        repository.logout()
        val session = repository.getCurrentSession().first()
        assertNull(session)
    }
}
