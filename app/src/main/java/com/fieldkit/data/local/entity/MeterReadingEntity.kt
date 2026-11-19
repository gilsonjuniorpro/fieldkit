package com.fieldkit.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.fieldkit.domain.model.MeterReading

@Entity(tableName = "meter_readings")
data class MeterReadingEntity(
    @PrimaryKey
    val id: String,
    val inspectionId: String,
    val meterType: String,
    val value: String,
    val photoPath: String,
    val readingDate: String
)

fun MeterReadingEntity.toDomainModel(): MeterReading = MeterReading(
    id = id,
    inspectionId = inspectionId,
    meterType = meterType,
    value = value,
    photoPath = photoPath,
    readingDate = readingDate
)

fun MeterReading.toEntity(): MeterReadingEntity = MeterReadingEntity(
    id = id,
    inspectionId = inspectionId,
    meterType = meterType,
    value = value,
    photoPath = photoPath,
    readingDate = readingDate
)
