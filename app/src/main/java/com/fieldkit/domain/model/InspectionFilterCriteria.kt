package com.fieldkit.domain.model

data class InspectionFilterCriteria(
    val query: String = "",
    val status: InspectionStatus? = null,
    val type: InspectionType? = null
)
