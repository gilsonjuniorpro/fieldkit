package com.fieldkit.data.repository

import com.fieldkit.domain.model.Signature
import com.fieldkit.fakes.FakeSignatureDao
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class SignatureRepositoryTest {

    private lateinit var dao: FakeSignatureDao
    private lateinit var repository: SignatureRepositoryImpl

    @Before
    fun setUp() {
        dao = FakeSignatureDao()
        repository = SignatureRepositoryImpl(dao)
    }

    @Test
    fun addSignature_storesSignatureInDao() = runTest {
        val sig = Signature(
            id = "sig-1",
            inspectionId = "insp-001",
            signerName = "João da Silva",
            signerRole = "Vistoriador",
            signerDocument = "123.456.789-00",
            signaturePath = "/path/sig.png"
        )

        repository.addSignature(sig)

        val list = repository.getSignaturesForInspection("insp-001").first()
        assertEquals(1, list.size)
        assertEquals("João da Silva", list[0].signerName)
    }

    @Test
    fun deleteSignature_removesSignatureFromDao() = runTest {
        val sig = Signature(
            id = "sig-2",
            inspectionId = "insp-001",
            signerName = "Maria Souza",
            signerRole = "Inquilino",
            signerDocument = "987.654.321-11",
            signaturePath = "/path/sig2.png"
        )
        repository.addSignature(sig)

        repository.deleteSignature("sig-2")

        val list = repository.getSignaturesForInspection("insp-001").first()
        assertEquals(0, list.size)
    }
}
