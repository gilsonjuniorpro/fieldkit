package com.fieldkit.data.repository

import com.fieldkit.domain.model.MeterReading
import com.fieldkit.fakes.FakeMeterReadingDao
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class MeterReadingRepositoryTest {

    private lateinit var dao: FakeMeterReadingDao
    private lateinit var repository: MeterReadingRepositoryImpl

    @Before
    fun setUp() {
        dao = FakeMeterReadingDao()
        repository = MeterReadingRepositoryImpl(dao)
    }

    @Test
    fun addReading_storesMeterReadingInDao() = runTest {
        val reading = MeterReading(
            id = "mr-1",
            inspectionId = "insp-100",
            meterType = "LUZ",
            value = "12450 kWh"
        )

        repository.addReading(reading)

        val list = repository.getReadingsForInspection("insp-100").first()
        assertEquals(1, list.size)
        assertEquals("LUZ", list[0].meterType)
        assertEquals("12450 kWh", list[0].value)
    }
}
