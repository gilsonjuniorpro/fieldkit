package com.fieldkit.fakes

import com.fieldkit.data.local.dao.SignatureDao
import com.fieldkit.data.local.entity.SignatureEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeSignatureDao : SignatureDao {
    private val state = MutableStateFlow<List<SignatureEntity>>(emptyList())

    override fun getSignaturesForInspection(inspectionId: String): Flow<List<SignatureEntity>> {
        return state.map { list -> list.filter { it.inspectionId == inspectionId } }
    }

    override suspend fun insertSignature(signature: SignatureEntity): Long {
        val current = state.value.toMutableList()
        current.removeAll { it.id == signature.id }
        current.add(signature)
        state.value = current
        return 1L
    }

    override suspend fun deleteSignature(id: String): Int {
        val current = state.value.toMutableList()
        val removed = current.removeAll { it.id == id }
        state.value = current
        return if (removed) 1 else 0
    }
}
