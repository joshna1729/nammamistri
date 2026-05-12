package com.nammamistri.app.data

import com.nammamistri.app.domain.BomResult
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class NammaMistriRepository @Inject constructor(
    private val database: AppDatabase
) {
    val activeSites: Flow<List<SiteEntity>> = database.siteDao().activeSites()
    val rates: Flow<List<MaterialRateEntity>> = database.materialRateDao().rates()

    fun workers(siteId: Long) = database.workerDao().workers(siteId)
    fun attendance(siteId: Long) = database.attendanceDao().attendanceForSite(siteId)
    fun advances(siteId: Long) = database.advanceDao().advancesForSite(siteId)
    fun photos(siteId: Long) = database.photoDao().photos(siteId)
    fun recentBom(siteId: Long) = database.bomDao().recentForSite(siteId)

    suspend fun ensureDefaults() {
        if (database.materialRateDao().count() == 0) {
            database.materialRateDao().insert(MaterialRateEntity(name = "ಇಟ್ಟಿಗೆ", unit = "ಪ್ರತಿ ಸಂಖ್ಯೆ", price = 8.0))
            database.materialRateDao().insert(MaterialRateEntity(name = "ಸಿಮೆಂಟ್", unit = "ಪ್ರತಿ ಚೀಲ", price = 420.0))
            database.materialRateDao().insert(MaterialRateEntity(name = "ಮರಳು", unit = "ಪ್ರತಿ ಲೋಡ್", price = 6000.0))
        }
    }

    suspend fun createSite(name: String, location: String = "") =
        database.siteDao().insert(SiteEntity(name = name.ifBlank { "ಹೊಸ ಸೈಟ್" }, location = location))

    suspend fun addWorker(siteId: Long, name: String, wage: Double, phone: String = "") =
        database.workerDao().insert(WorkerEntity(siteId = siteId, name = name, dailyWage = wage, phone = phone))

    suspend fun markAttendance(siteId: Long, workerId: Long, status: AttendanceStatus) =
        database.attendanceDao().insert(AttendanceEntity(siteId = siteId, workerId = workerId, status = status))

    suspend fun addAdvance(siteId: Long, workerId: Long, amount: Double, note: String = "") =
        database.advanceDao().insert(AdvanceEntity(siteId = siteId, workerId = workerId, amount = amount, note = note))

    suspend fun addPhoto(siteId: Long, uri: String, caption: String = "") =
        database.photoDao().insert(SitePhotoEntity(siteId = siteId, uri = uri, caption = caption))

    suspend fun updateRate(rate: MaterialRateEntity) = database.materialRateDao().update(rate)

    suspend fun saveBom(siteId: Long, result: BomResult) {
        database.bomDao().insert(
            BomRecordEntity(
                siteId = siteId,
                length = result.length,
                height = result.height,
                unit = result.unitLabel,
                thicknessInches = result.thicknessInches,
                bricks = result.bricks,
                cementBags = result.cementBags,
                sandLoads = result.sandLoads,
                estimatedCost = result.estimatedCost
            )
        )
    }
}
