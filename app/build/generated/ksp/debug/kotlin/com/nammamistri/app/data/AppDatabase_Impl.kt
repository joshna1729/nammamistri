package com.nammamistri.app.`data`

import androidx.room.InvalidationTracker
import androidx.room.RoomOpenDelegate
import androidx.room.migration.AutoMigrationSpec
import androidx.room.migration.Migration
import androidx.room.util.TableInfo
import androidx.room.util.TableInfo.Companion.read
import androidx.room.util.dropFtsSyncTriggers
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import javax.`annotation`.processing.Generated
import kotlin.Lazy
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.Map
import kotlin.collections.MutableList
import kotlin.collections.MutableMap
import kotlin.collections.MutableSet
import kotlin.collections.Set
import kotlin.collections.mutableListOf
import kotlin.collections.mutableMapOf
import kotlin.collections.mutableSetOf
import kotlin.reflect.KClass

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class AppDatabase_Impl : AppDatabase() {
  private val _siteDao: Lazy<SiteDao> = lazy {
    SiteDao_Impl(this)
  }

  private val _materialRateDao: Lazy<MaterialRateDao> = lazy {
    MaterialRateDao_Impl(this)
  }

  private val _workerDao: Lazy<WorkerDao> = lazy {
    WorkerDao_Impl(this)
  }

  private val _attendanceDao: Lazy<AttendanceDao> = lazy {
    AttendanceDao_Impl(this)
  }

  private val _advanceDao: Lazy<AdvanceDao> = lazy {
    AdvanceDao_Impl(this)
  }

  private val _photoDao: Lazy<PhotoDao> = lazy {
    PhotoDao_Impl(this)
  }

  private val _bomDao: Lazy<BomDao> = lazy {
    BomDao_Impl(this)
  }

  protected override fun createOpenDelegate(): RoomOpenDelegate {
    val _openDelegate: RoomOpenDelegate = object : RoomOpenDelegate(1, "317f5c89bd73825cc6920c0f818ab269", "9fc95047e12264d98cc416e0f645b303") {
      public override fun createAllTables(connection: SQLiteConnection) {
        connection.execSQL("CREATE TABLE IF NOT EXISTS `sites` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `location` TEXT NOT NULL, `archived` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `material_rates` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `unit` TEXT NOT NULL, `price` REAL NOT NULL)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `workers` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `siteId` INTEGER NOT NULL, `name` TEXT NOT NULL, `phone` TEXT NOT NULL, `dailyWage` REAL NOT NULL)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `attendance` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `workerId` INTEGER NOT NULL, `siteId` INTEGER NOT NULL, `date` INTEGER NOT NULL, `status` TEXT NOT NULL)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `advances` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `workerId` INTEGER NOT NULL, `siteId` INTEGER NOT NULL, `date` INTEGER NOT NULL, `amount` REAL NOT NULL, `note` TEXT NOT NULL)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `site_photos` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `siteId` INTEGER NOT NULL, `uri` TEXT NOT NULL, `caption` TEXT NOT NULL, `createdAt` INTEGER NOT NULL)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `bom_records` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `siteId` INTEGER NOT NULL, `length` REAL NOT NULL, `height` REAL NOT NULL, `unit` TEXT NOT NULL, `thicknessInches` REAL NOT NULL, `bricks` INTEGER NOT NULL, `cementBags` REAL NOT NULL, `sandLoads` REAL NOT NULL, `estimatedCost` REAL NOT NULL, `createdAt` INTEGER NOT NULL)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)")
        connection.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '317f5c89bd73825cc6920c0f818ab269')")
      }

      public override fun dropAllTables(connection: SQLiteConnection) {
        connection.execSQL("DROP TABLE IF EXISTS `sites`")
        connection.execSQL("DROP TABLE IF EXISTS `material_rates`")
        connection.execSQL("DROP TABLE IF EXISTS `workers`")
        connection.execSQL("DROP TABLE IF EXISTS `attendance`")
        connection.execSQL("DROP TABLE IF EXISTS `advances`")
        connection.execSQL("DROP TABLE IF EXISTS `site_photos`")
        connection.execSQL("DROP TABLE IF EXISTS `bom_records`")
      }

      public override fun onCreate(connection: SQLiteConnection) {
      }

      public override fun onOpen(connection: SQLiteConnection) {
        internalInitInvalidationTracker(connection)
      }

      public override fun onPreMigrate(connection: SQLiteConnection) {
        dropFtsSyncTriggers(connection)
      }

      public override fun onPostMigrate(connection: SQLiteConnection) {
      }

      public override fun onValidateSchema(connection: SQLiteConnection): RoomOpenDelegate.ValidationResult {
        val _columnsSites: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsSites.put("id", TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSites.put("name", TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSites.put("location", TableInfo.Column("location", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSites.put("archived", TableInfo.Column("archived", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSites.put("updatedAt", TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysSites: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesSites: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoSites: TableInfo = TableInfo("sites", _columnsSites, _foreignKeysSites, _indicesSites)
        val _existingSites: TableInfo = read(connection, "sites")
        if (!_infoSites.equals(_existingSites)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |sites(com.nammamistri.app.data.SiteEntity).
              | Expected:
              |""".trimMargin() + _infoSites + """
              |
              | Found:
              |""".trimMargin() + _existingSites)
        }
        val _columnsMaterialRates: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsMaterialRates.put("id", TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsMaterialRates.put("name", TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsMaterialRates.put("unit", TableInfo.Column("unit", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsMaterialRates.put("price", TableInfo.Column("price", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysMaterialRates: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesMaterialRates: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoMaterialRates: TableInfo = TableInfo("material_rates", _columnsMaterialRates, _foreignKeysMaterialRates, _indicesMaterialRates)
        val _existingMaterialRates: TableInfo = read(connection, "material_rates")
        if (!_infoMaterialRates.equals(_existingMaterialRates)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |material_rates(com.nammamistri.app.data.MaterialRateEntity).
              | Expected:
              |""".trimMargin() + _infoMaterialRates + """
              |
              | Found:
              |""".trimMargin() + _existingMaterialRates)
        }
        val _columnsWorkers: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsWorkers.put("id", TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsWorkers.put("siteId", TableInfo.Column("siteId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsWorkers.put("name", TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsWorkers.put("phone", TableInfo.Column("phone", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsWorkers.put("dailyWage", TableInfo.Column("dailyWage", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysWorkers: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesWorkers: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoWorkers: TableInfo = TableInfo("workers", _columnsWorkers, _foreignKeysWorkers, _indicesWorkers)
        val _existingWorkers: TableInfo = read(connection, "workers")
        if (!_infoWorkers.equals(_existingWorkers)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |workers(com.nammamistri.app.data.WorkerEntity).
              | Expected:
              |""".trimMargin() + _infoWorkers + """
              |
              | Found:
              |""".trimMargin() + _existingWorkers)
        }
        val _columnsAttendance: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsAttendance.put("id", TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAttendance.put("workerId", TableInfo.Column("workerId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAttendance.put("siteId", TableInfo.Column("siteId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAttendance.put("date", TableInfo.Column("date", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAttendance.put("status", TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysAttendance: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesAttendance: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoAttendance: TableInfo = TableInfo("attendance", _columnsAttendance, _foreignKeysAttendance, _indicesAttendance)
        val _existingAttendance: TableInfo = read(connection, "attendance")
        if (!_infoAttendance.equals(_existingAttendance)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |attendance(com.nammamistri.app.data.AttendanceEntity).
              | Expected:
              |""".trimMargin() + _infoAttendance + """
              |
              | Found:
              |""".trimMargin() + _existingAttendance)
        }
        val _columnsAdvances: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsAdvances.put("id", TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAdvances.put("workerId", TableInfo.Column("workerId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAdvances.put("siteId", TableInfo.Column("siteId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAdvances.put("date", TableInfo.Column("date", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAdvances.put("amount", TableInfo.Column("amount", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAdvances.put("note", TableInfo.Column("note", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysAdvances: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesAdvances: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoAdvances: TableInfo = TableInfo("advances", _columnsAdvances, _foreignKeysAdvances, _indicesAdvances)
        val _existingAdvances: TableInfo = read(connection, "advances")
        if (!_infoAdvances.equals(_existingAdvances)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |advances(com.nammamistri.app.data.AdvanceEntity).
              | Expected:
              |""".trimMargin() + _infoAdvances + """
              |
              | Found:
              |""".trimMargin() + _existingAdvances)
        }
        val _columnsSitePhotos: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsSitePhotos.put("id", TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSitePhotos.put("siteId", TableInfo.Column("siteId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSitePhotos.put("uri", TableInfo.Column("uri", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSitePhotos.put("caption", TableInfo.Column("caption", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsSitePhotos.put("createdAt", TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysSitePhotos: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesSitePhotos: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoSitePhotos: TableInfo = TableInfo("site_photos", _columnsSitePhotos, _foreignKeysSitePhotos, _indicesSitePhotos)
        val _existingSitePhotos: TableInfo = read(connection, "site_photos")
        if (!_infoSitePhotos.equals(_existingSitePhotos)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |site_photos(com.nammamistri.app.data.SitePhotoEntity).
              | Expected:
              |""".trimMargin() + _infoSitePhotos + """
              |
              | Found:
              |""".trimMargin() + _existingSitePhotos)
        }
        val _columnsBomRecords: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsBomRecords.put("id", TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsBomRecords.put("siteId", TableInfo.Column("siteId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsBomRecords.put("length", TableInfo.Column("length", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsBomRecords.put("height", TableInfo.Column("height", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsBomRecords.put("unit", TableInfo.Column("unit", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsBomRecords.put("thicknessInches", TableInfo.Column("thicknessInches", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsBomRecords.put("bricks", TableInfo.Column("bricks", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsBomRecords.put("cementBags", TableInfo.Column("cementBags", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsBomRecords.put("sandLoads", TableInfo.Column("sandLoads", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsBomRecords.put("estimatedCost", TableInfo.Column("estimatedCost", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsBomRecords.put("createdAt", TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysBomRecords: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesBomRecords: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoBomRecords: TableInfo = TableInfo("bom_records", _columnsBomRecords, _foreignKeysBomRecords, _indicesBomRecords)
        val _existingBomRecords: TableInfo = read(connection, "bom_records")
        if (!_infoBomRecords.equals(_existingBomRecords)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |bom_records(com.nammamistri.app.data.BomRecordEntity).
              | Expected:
              |""".trimMargin() + _infoBomRecords + """
              |
              | Found:
              |""".trimMargin() + _existingBomRecords)
        }
        return RoomOpenDelegate.ValidationResult(true, null)
      }
    }
    return _openDelegate
  }

  protected override fun createInvalidationTracker(): InvalidationTracker {
    val _shadowTablesMap: MutableMap<String, String> = mutableMapOf()
    val _viewTables: MutableMap<String, Set<String>> = mutableMapOf()
    return InvalidationTracker(this, _shadowTablesMap, _viewTables, "sites", "material_rates", "workers", "attendance", "advances", "site_photos", "bom_records")
  }

  public override fun clearAllTables() {
    super.performClear(false, "sites", "material_rates", "workers", "attendance", "advances", "site_photos", "bom_records")
  }

  protected override fun getRequiredTypeConverterClasses(): Map<KClass<*>, List<KClass<*>>> {
    val _typeConvertersMap: MutableMap<KClass<*>, List<KClass<*>>> = mutableMapOf()
    _typeConvertersMap.put(SiteDao::class, SiteDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(MaterialRateDao::class, MaterialRateDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(WorkerDao::class, WorkerDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(AttendanceDao::class, AttendanceDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(AdvanceDao::class, AdvanceDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(PhotoDao::class, PhotoDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(BomDao::class, BomDao_Impl.getRequiredConverters())
    return _typeConvertersMap
  }

  public override fun getRequiredAutoMigrationSpecClasses(): Set<KClass<out AutoMigrationSpec>> {
    val _autoMigrationSpecsSet: MutableSet<KClass<out AutoMigrationSpec>> = mutableSetOf()
    return _autoMigrationSpecsSet
  }

  public override fun createAutoMigrations(autoMigrationSpecs: Map<KClass<out AutoMigrationSpec>, AutoMigrationSpec>): List<Migration> {
    val _autoMigrations: MutableList<Migration> = mutableListOf()
    return _autoMigrations
  }

  public override fun siteDao(): SiteDao = _siteDao.value

  public override fun materialRateDao(): MaterialRateDao = _materialRateDao.value

  public override fun workerDao(): WorkerDao = _workerDao.value

  public override fun attendanceDao(): AttendanceDao = _attendanceDao.value

  public override fun advanceDao(): AdvanceDao = _advanceDao.value

  public override fun photoDao(): PhotoDao = _photoDao.value

  public override fun bomDao(): BomDao = _bomDao.value
}
