package com.fieldkit.domain.model

data class Incident(
    val id: String,
    val inspectionId: String,
    val roomId: String,
    val title: String,
    val description: String,
    val severity: String = "MÉDIA", // LEVE, MÉDIA, GRAVE
    val estimatedCost: Double = 0.0,
    val status: String = "ABERTA"
)
