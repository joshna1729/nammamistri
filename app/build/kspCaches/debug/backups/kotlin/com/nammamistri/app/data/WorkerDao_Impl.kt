package com.nammamistri.app.`data`

import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import javax.`annotation`.processing.Generated
import kotlin.Double
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class WorkerDao_Impl(
  __db: RoomDatabase,
) : WorkerDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfWorkerEntity: EntityInsertAdapter<WorkerEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfWorkerEntity = object : EntityInsertAdapter<WorkerEntity>() {
      protected override fun createQuery(): String = "INSERT OR ABORT INTO `workers` (`id`,`siteId`,`name`,`phone`,`dailyWage`) VALUES (nullif(?, 0),?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: WorkerEntity) {
        statement.bindLong(1, entity.id)
        statement.bindLong(2, entity.siteId)
        statement.bindText(3, entity.name)
        statement.bindText(4, entity.phone)
        statement.bindDouble(5, entity.dailyWage)
      }
    }
  }

  public override suspend fun insert(worker: WorkerEntity): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfWorkerEntity.insertAndReturnId(_connection, worker)
    _result
  }

  public override fun workers(siteId: Long): Flow<List<WorkerEntity>> {
    val _sql: String = "SELECT * FROM workers WHERE siteId = ? ORDER BY name"
    return createFlow(__db, false, arrayOf("workers")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, siteId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfSiteId: Int = getColumnIndexOrThrow(_stmt, "siteId")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfPhone: Int = getColumnIndexOrThrow(_stmt, "phone")
        val _columnIndexOfDailyWage: Int = getColumnIndexOrThrow(_stmt, "dailyWage")
        val _result: MutableList<WorkerEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: WorkerEntity
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpSiteId: Long
          _tmpSiteId = _stmt.getLong(_columnIndexOfSiteId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpPhone: String
          _tmpPhone = _stmt.getText(_columnIndexOfPhone)
          val _tmpDailyWage: Double
          _tmpDailyWage = _stmt.getDouble(_columnIndexOfDailyWage)
          _item = WorkerEntity(_tmpId,_tmpSiteId,_tmpName,_tmpPhone,_tmpDailyWage)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
