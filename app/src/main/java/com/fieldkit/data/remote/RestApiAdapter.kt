package com.fieldkit.data.remote

import com.fieldkit.data.remote.dto.InspectionDto
import com.fieldkit.data.remote.dto.SyncResponseDto
import kotlinx.coroutines.delay
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RestApiAdapter @Inject constructor() {
    suspend fun syncInspection(dto: InspectionDto, idempotencyKey: String): SyncResponseDto {
        delay(400) // Simulação de latência de rede HTTP REST
        return SyncResponseDto(
            success = true,
            idempotencyKey = idempotencyKey,
            message = "Vistoria ${dto.id} gravada com sucesso no servidor REST"
        )
    }
}
