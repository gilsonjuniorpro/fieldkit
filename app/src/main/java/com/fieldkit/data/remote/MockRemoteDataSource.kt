package com.fieldkit.data.remote

import kotlinx.coroutines.delay
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockRemoteDataSource @Inject constructor() {
    private val processedIdempotencyKeys = mutableSetOf<String>()

    suspend fun sendInspection(idempotencyKey: String, inspectionData: String): Boolean {
        delay(500) // Simular latência de rede
        if (processedIdempotencyKeys.contains(idempotencyKey)) {
            return true // Retorno idempotente imediato sem duplicar
        }
        processedIdempotencyKeys.add(idempotencyKey)
        return true
    }

    suspend fun uploadEvidence(idempotencyKey: String, filePath: String): Boolean {
        delay(800)
        if (processedIdempotencyKeys.contains(idempotencyKey)) {
            return true
        }
        processedIdempotencyKeys.add(idempotencyKey)
        return true
    }
}
