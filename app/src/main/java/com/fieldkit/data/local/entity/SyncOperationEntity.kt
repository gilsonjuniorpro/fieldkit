package com.fieldkit.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.fieldkit.domain.model.SyncOperation

@Entity(tableName = "sync_operations")
data class SyncOperationEntity(
    @PrimaryKey
    val id: String,
    val inspectionId: String,
    val operationType: String,
    val idempotencyKey: String,
    val status: String,
    val retryCount: Int,
    val createdAt: Long
)

fun SyncOperationEntity.toDomainModel(): SyncOperation = SyncOperation(
    id = id,
    inspectionId = inspectionId,
    operationType = operationType,
    idempotencyKey = idempotencyKey,
    status = status,
    retryCount = retryCount,
    createdAt = createdAt
)

fun SyncOperation.toEntity(): SyncOperationEntity = SyncOperationEntity(
    id = id,
    inspectionId = inspectionId,
    operationType = operationType,
    idempotencyKey = idempotencyKey,
    status = status,
    retryCount = retryCount,
    createdAt = createdAt
)
