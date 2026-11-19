package com.fieldkit.domain.model

data class MeterReading(
    val id: String,
    val inspectionId: String,
    val meterType: String, // LUZ, AGUA, GAS
    val value: String,
    val photoPath: String = "",
    val readingDate: String = "24/02/2026"
)
