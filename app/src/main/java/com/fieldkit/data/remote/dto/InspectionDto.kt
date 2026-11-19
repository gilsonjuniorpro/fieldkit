package com.fieldkit.data.remote.dto

data class InspectionDto(
    val id: String,
    val title: String,
    val address: String,
    val clientName: String,
    val type: String,
    val status: String,
    val scheduledDate: String,
    val templateVersion: Int
)
