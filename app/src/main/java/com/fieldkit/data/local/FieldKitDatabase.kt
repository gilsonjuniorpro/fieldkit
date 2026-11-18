package com.fieldkit.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.fieldkit.data.local.dao.InspectionDao
import com.fieldkit.data.local.entity.InspectionEntity

@Database(
    entities = [InspectionEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class FieldKitDatabase : RoomDatabase() {
    abstract fun inspectionDao(): InspectionDao
}
