package com.fieldkit.domain.repository

import com.fieldkit.domain.model.AssetIdentifier

interface AssetRepository {
    suspend fun findAssetByCode(code: String): AssetIdentifier?
}
