package com.fieldkit.domain.model

data class AssetIdentifier(
    val id: String,
    val code: String,
    val type: String, // QR_CODE, BARCODE, NFC
    val assetName: String,
    val serialNumber: String
)
