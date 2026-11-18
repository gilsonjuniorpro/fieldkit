package com.fieldkit.domain.model

data class ChecklistItem(
    val id: String,
    val sectionId: String,
    val inspectionId: String,
    val label: String,
    val type: ChecklistItemType,
    val value: String = "",
    val isRequired: Boolean = true,
    val hasIssue: Boolean = false,
    val issueDescription: String = "",
    val requiresPhotoOnIssue: Boolean = true
)
