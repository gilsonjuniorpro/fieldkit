package com.fieldkit.data.repository

import com.fieldkit.domain.model.UserRole
import com.fieldkit.domain.model.UserSession
import com.fieldkit.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor() : AuthRepository {

    private val sessionFlow = MutableStateFlow<UserSession?>(
        UserSession(
            userId = "user-100",
            userName = "Técnico Silva",
            email = "tecnico@fieldkit.com",
            token = "jwt-mock-token-12345",
            role = UserRole.TECNICO
        )
    )

    override fun getCurrentSession(): Flow<UserSession?> = sessionFlow

    override suspend fun login(email: String, pass: String): UserSession {
        val session = UserSession(
            userId = "user-100",
            userName = "Técnico Silva",
            email = email,
            token = "jwt-mock-token-12345",
            role = UserRole.TECNICO
        )
        sessionFlow.value = session
        return session
    }

    override suspend fun logout() {
        sessionFlow.value = null
    }
}
