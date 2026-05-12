package com.nammamistri.app.`data`

import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import javax.`annotation`.processing.Generated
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
public class AttendanceDao_Impl(
  __db: RoomDatabase,
) : AttendanceDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfAttendanceEntity: EntityInsertAdapter<AttendanceEntity>

  private val __converters: Converters = Converters()
  init {
    this.__db = __db
    this.__insertAdapterOfAttendanceEntity = object : EntityInsertAdapter<AttendanceEntity>() {
      protected override fun createQuery(): String = "INSERT OR ABORT INTO `attendance` (`id`,`workerId`,`siteId`,`date`,`status`) VALUES (nullif(?, 0),?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: AttendanceEntity) {
        statement.bindLong(1, entity.id)
        statement.bindLong(2, entity.workerId)
        statement.bindLong(3, entity.siteId)
        statement.bindLong(4, entity.date)
        val _tmp: String = __converters.fromAttendanceStatus(entity.status)
        statement.bindText(5, _tmp)
      }
    }
  }

  public override suspend fun insert(attendance: AttendanceEntity): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfAttendanceEntity.insertAndReturnId(_connection, attendance)
    _result
  }

  public override fun attendanceForSite(siteId: Long): Flow<List<AttendanceEntity>> {
    val _sql: String = "SELECT * FROM attendance WHERE siteId = ?"
    return createFlow(__db, false, arrayOf("attendance")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, siteId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfWorkerId: Int = getColumnIndexOrThrow(_stmt, "workerId")
        val _columnIndexOfSiteId: Int = getColumnIndexOrThrow(_stmt, "siteId")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfStatus: Int = getColumnIndexOrThrow(_stmt, "status")
        val _result: MutableList<AttendanceEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: AttendanceEntity
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpWorkerId: Long
          _tmpWorkerId = _stmt.getLong(_columnIndexOfWorkerId)
          val _tmpSiteId: Long
          _tmpSiteId = _stmt.getLong(_columnIndexOfSiteId)
          val _tmpDate: Long
          _tmpDate = _stmt.getLong(_columnIndexOfDate)
          val _tmpStatus: AttendanceStatus
          val _tmp: String
          _tmp = _stmt.getText(_columnIndexOfStatus)
          _tmpStatus = __converters.toAttendanceStatus(_tmp)
          _item = AttendanceEntity(_tmpId,_tmpWorkerId,_tmpSiteId,_tmpDate,_tmpStatus)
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
