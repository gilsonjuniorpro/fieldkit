package com.fieldkit.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.fieldkit.domain.model.ChecklistItem
import com.fieldkit.domain.model.ChecklistItemType

@Entity(tableName = "checklist_items")
data class ChecklistItemEntity(
    @PrimaryKey
    val id: String,
    val sectionId: String,
    val inspectionId: String,
    val label: String,
    val type: ChecklistItemType,
    val value: String,
    val isRequired: Boolean,
    val hasIssue: Boolean,
    val issueDescription: String,
    val requiresPhotoOnIssue: Boolean
)

fun ChecklistItemEntity.toDomainModel(): ChecklistItem = ChecklistItem(
    id = id,
    sectionId = sectionId,
    inspectionId = inspectionId,
    label = label,
    type = type,
    value = value,
    isRequired = isRequired,
    hasIssue = hasIssue,
    issueDescription = issueDescription,
    requiresPhotoOnIssue = requiresPhotoOnIssue
)

fun ChecklistItem.toEntity(): ChecklistItemEntity = ChecklistItemEntity(
    id = id,
    sectionId = sectionId,
    inspectionId = inspectionId,
    label = label,
    type = type,
    value = value,
    isRequired = isRequired,
    hasIssue = hasIssue,
    issueDescription = issueDescription,
    requiresPhotoOnIssue = requiresPhotoOnIssue
)
