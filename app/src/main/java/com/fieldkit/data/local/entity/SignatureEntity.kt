package com.fieldkit.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.fieldkit.domain.model.Signature

@Entity(tableName = "signatures")
data class SignatureEntity(
    @PrimaryKey
    val id: String,
    val inspectionId: String,
    val signerName: String,
    val signerRole: String,
    val signerDocument: String,
    val signaturePath: String,
    val createdAt: Long
)

fun SignatureEntity.toDomainModel(): Signature = Signature(
    id = id,
    inspectionId = inspectionId,
    signerName = signerName,
    signerRole = signerRole,
    signerDocument = signerDocument,
    signaturePath = signaturePath,
    createdAt = createdAt
)

fun Signature.toEntity(): SignatureEntity = SignatureEntity(
    id = id,
    inspectionId = inspectionId,
    signerName = signerName,
    signerRole = signerRole,
    signerDocument = signerDocument,
    signaturePath = signaturePath,
    createdAt = createdAt
)
