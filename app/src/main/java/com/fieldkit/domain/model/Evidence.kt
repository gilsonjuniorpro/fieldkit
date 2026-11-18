package com.fieldkit.domain.model

data class Evidence(
    val id: String,
    val inspectionId: String,
    val roomId: String,
    val itemId: String? = null,
    val filePath: String,
    val caption: String = "",
    val category: String = "GERAL",
    val createdAt: Long = System.currentTimeMillis()
)
