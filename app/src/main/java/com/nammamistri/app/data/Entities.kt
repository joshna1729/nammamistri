package com.nammamistri.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sites")
data class SiteEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val location: String = "",
    val archived: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "material_rates")
data class MaterialRateEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val unit: String,
    val price: Double
)

@Entity(tableName = "workers")
data class WorkerEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val siteId: Long,
    val name: String,
    val phone: String = "",
    val dailyWage: Double
)

@Entity(tableName = "attendance")
data class AttendanceEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val workerId: Long,
    val siteId: Long,
    val date: Long = System.currentTimeMillis(),
    val status: AttendanceStatus
)

enum class AttendanceStatus(val multiplier: Double) {
    PRESENT(1.0),
    HALF_DAY(0.5),
    ABSENT(0.0)
}

@Entity(tableName = "advances")
data class AdvanceEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val workerId: Long,
    val siteId: Long,
    val date: Long = System.currentTimeMillis(),
    val amount: Double,
    val note: String = ""
)

@Entity(tableName = "site_photos")
data class SitePhotoEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val siteId: Long,
    val uri: String,
    val caption: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "bom_records")
data class BomRecordEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val siteId: Long,
    val length: Double,
    val height: Double,
    val unit: String,
    val thicknessInches: Double,
    val bricks: Int,
    val cementBags: Double,
    val sandLoads: Double,
    val estimatedCost: Double,
    val createdAt: Long = System.currentTimeMillis()
)
