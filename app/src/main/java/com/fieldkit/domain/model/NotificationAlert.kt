package com.fieldkit.domain.model

data class NotificationAlert(
    val id: String,
    val title: String,
    val message: String,
    val type: String,
    val timestamp: Long = System.currentTimeMillis()
)
