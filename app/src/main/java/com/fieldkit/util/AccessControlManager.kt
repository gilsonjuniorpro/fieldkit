package com.fieldkit.util

import com.fieldkit.domain.model.UserRole
import com.fieldkit.domain.model.UserSession
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AccessControlManager @Inject constructor() {

    fun canEditInspection(session: UserSession?): Boolean {
        if (session == null || !session.isLoggedIn) return false
        return session.role == UserRole.TECNICO || session.role == UserRole.ADMINISTRADOR
    }

    fun canApproveInspection(session: UserSession?): Boolean {
        if (session == null || !session.isLoggedIn) return false
        return session.role == UserRole.SUPERVISOR || session.role == UserRole.ADMINISTRADOR
    }
}
