package com.fieldkit.domain.repository

import com.fieldkit.domain.model.UserSession
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    fun getCurrentSession(): Flow<UserSession?>
    suspend fun login(email: String, pass: String): UserSession
    suspend fun logout()
}
