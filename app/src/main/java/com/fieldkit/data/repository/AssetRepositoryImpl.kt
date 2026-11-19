package com.fieldkit.data.repository

import com.fieldkit.domain.model.AssetIdentifier
import com.fieldkit.domain.repository.AssetRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AssetRepositoryImpl @Inject constructor() : AssetRepository {

    private val mockAssets = listOf(
        AssetIdentifier("ast-1", "QR-AC-101", "QR_CODE", "Ar Condicionado Inverter 12000 BTUs", "SN-99821-AC"),
        AssetIdentifier("ast-2", "BC-GEL-202", "BARCODE", "Geladeira Frost Free Inox", "SN-55412-REF"),
        AssetIdentifier("ast-3", "NFC-AQUEC-303", "NFC", "Aquecedor de Água a Gás 20L", "SN-11223-HEAT")
    )

    override suspend fun findAssetByCode(code: String): AssetIdentifier? {
        return mockAssets.find { it.code.equals(code, ignoreCase = true) }
    }
}
