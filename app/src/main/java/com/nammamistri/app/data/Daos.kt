package com.nammamistri.app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface SiteDao {
    @Query("SELECT * FROM sites WHERE archived = 0 ORDER BY updatedAt DESC")
    fun activeSites(): Flow<List<SiteEntity>>

    @Insert
    suspend fun insert(site: SiteEntity): Long

    @Update
    suspend fun update(site: SiteEntity)
}

@Dao
interface MaterialRateDao {
    @Query("SELECT * FROM material_rates ORDER BY name")
    fun rates(): Flow<List<MaterialRateEntity>>

    @Query("SELECT COUNT(*) FROM material_rates")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(rate: MaterialRateEntity): Long

    @Update
    suspend fun update(rate: MaterialRateEntity)
}

@Dao
interface WorkerDao {
    @Query("SELECT * FROM workers WHERE siteId = :siteId ORDER BY name")
    fun workers(siteId: Long): Flow<List<WorkerEntity>>

    @Insert
    suspend fun insert(worker: WorkerEntity): Long
}

@Dao
interface AttendanceDao {
    @Query("SELECT * FROM attendance WHERE siteId = :siteId")
    fun attendanceForSite(siteId: Long): Flow<List<AttendanceEntity>>

    @Insert
    suspend fun insert(attendance: AttendanceEntity): Long
}

@Dao
interface AdvanceDao {
    @Query("SELECT * FROM advances WHERE siteId = :siteId")
    fun advancesForSite(siteId: Long): Flow<List<AdvanceEntity>>

    @Insert
    suspend fun insert(advance: AdvanceEntity): Long
}

@Dao
interface PhotoDao {
    @Query("SELECT * FROM site_photos WHERE siteId = :siteId ORDER BY createdAt DESC")
    fun photos(siteId: Long): Flow<List<SitePhotoEntity>>

    @Insert
    suspend fun insert(photo: SitePhotoEntity): Long
}

@Dao
interface BomDao {
    @Query("SELECT * FROM bom_records WHERE siteId = :siteId ORDER BY createdAt DESC LIMIT 10")
    fun recentForSite(siteId: Long): Flow<List<BomRecordEntity>>

    @Insert
    suspend fun insert(record: BomRecordEntity): Long
}
