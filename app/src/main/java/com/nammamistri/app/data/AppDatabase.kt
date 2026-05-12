package com.nammamistri.app.data

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
    entities = [
        SiteEntity::class,
        MaterialRateEntity::class,
        WorkerEntity::class,
        AttendanceEntity::class,
        AdvanceEntity::class,
        SitePhotoEntity::class,
        BomRecordEntity::class,
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun siteDao(): SiteDao
    abstract fun materialRateDao(): MaterialRateDao
    abstract fun workerDao(): WorkerDao
    abstract fun attendanceDao(): AttendanceDao
    abstract fun advanceDao(): AdvanceDao
    abstract fun photoDao(): PhotoDao
    abstract fun bomDao(): BomDao
}
