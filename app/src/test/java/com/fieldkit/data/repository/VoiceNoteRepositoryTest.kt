package com.fieldkit.data.repository

import com.fieldkit.domain.model.VoiceNote
import com.fieldkit.fakes.FakeVoiceNoteDao
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class VoiceNoteRepositoryTest {

    private lateinit var dao: FakeVoiceNoteDao
    private lateinit var repository: VoiceNoteRepositoryImpl

    @Before
    fun setUp() {
        dao = FakeVoiceNoteDao()
        repository = VoiceNoteRepositoryImpl(dao)
    }

    @Test
    fun addVoiceNote_storesVoiceNoteInDao() = runTest {
        val vn = VoiceNote(
            id = "vn-1",
            inspectionId = "insp-100",
            roomId = "r1",
            audioFilePath = "/path/note1.m4a",
            durationMs = 5000L
        )

        repository.addVoiceNote(vn)

        val list = repository.getVoiceNotesForInspection("insp-100").first()
        assertEquals(1, list.size)
        assertEquals(5000L, list[0].durationMs)
    }

    @Test
    fun deleteVoiceNote_removesVoiceNoteFromDao() = runTest {
        val vn = VoiceNote(
            id = "vn-2",
            inspectionId = "insp-100",
            roomId = "r1",
            audioFilePath = "/path/note2.m4a"
        )
        repository.addVoiceNote(vn)

        repository.deleteVoiceNote("vn-2")

        val list = repository.getVoiceNotesForInspection("insp-100").first()
        assertEquals(0, list.size)
    }
}
