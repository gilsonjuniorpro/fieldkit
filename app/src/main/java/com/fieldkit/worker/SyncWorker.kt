package com.fieldkit.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.fieldkit.data.remote.MockRemoteDataSource
import com.fieldkit.domain.repository.SyncRepository
import kotlinx.coroutines.flow.first

class SyncWorker(
    context: Context,
    params: WorkerParameters,
    private val syncRepository: SyncRepository,
    private val mockRemoteDataSource: MockRemoteDataSource
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        return try {
            val pendingOps = syncRepository.getPendingOperations().first()
            for (op in pendingOps) {
                val success = when (op.operationType) {
                    "UPLOAD_INSPECTION" -> mockRemoteDataSource.sendInspection(op.idempotencyKey, op.inspectionId)
                    "UPLOAD_EVIDENCE" -> mockRemoteDataSource.uploadEvidence(op.idempotencyKey, op.inspectionId)
                    else -> true
                }

                if (success) {
                    syncRepository.deleteOperation(op.id)
                } else {
                    val updated = op.copy(retryCount = op.retryCount + 1, status = "ERRO_RECUPERAVEL")
                    syncRepository.updateOperation(updated)
                }
            }
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }
}
