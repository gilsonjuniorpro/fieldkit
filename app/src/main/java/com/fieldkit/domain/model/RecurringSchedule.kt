package com.fieldkit.domain.model

data class RecurringSchedule(
    val id: String,
    val propertyAddress: String,
    val frequencyDays: Int = 180,
    val nextDueDate: String = "01/09/2026"
)
