package com.fieldkit.domain.model

data class UserSession(
    val userId: String,
    val userName: String,
    val email: String,
    val token: String,
    val role: UserRole = UserRole.TECNICO,
    val isLoggedIn: Boolean = true
)
