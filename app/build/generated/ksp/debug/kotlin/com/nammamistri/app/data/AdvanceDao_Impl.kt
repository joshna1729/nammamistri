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
public class AdvanceDao_Impl(
  __db: RoomDatabase,
) : AdvanceDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfAdvanceEntity: EntityInsertAdapter<AdvanceEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfAdvanceEntity = object : EntityInsertAdapter<AdvanceEntity>() {
      protected override fun createQuery(): String = "INSERT OR ABORT INTO `advances` (`id`,`workerId`,`siteId`,`date`,`amount`,`note`) VALUES (nullif(?, 0),?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: AdvanceEntity) {
        statement.bindLong(1, entity.id)
        statement.bindLong(2, entity.workerId)
        statement.bindLong(3, entity.siteId)
        statement.bindLong(4, entity.date)
        statement.bindDouble(5, entity.amount)
        statement.bindText(6, entity.note)
      }
    }
  }

  public override suspend fun insert(advance: AdvanceEntity): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfAdvanceEntity.insertAndReturnId(_connection, advance)
    _result
  }

  public override fun advancesForSite(siteId: Long): Flow<List<AdvanceEntity>> {
    val _sql: String = "SELECT * FROM advances WHERE siteId = ?"
    return createFlow(__db, false, arrayOf("advances")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, siteId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfWorkerId: Int = getColumnIndexOrThrow(_stmt, "workerId")
        val _columnIndexOfSiteId: Int = getColumnIndexOrThrow(_stmt, "siteId")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfAmount: Int = getColumnIndexOrThrow(_stmt, "amount")
        val _columnIndexOfNote: Int = getColumnIndexOrThrow(_stmt, "note")
        val _result: MutableList<AdvanceEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: AdvanceEntity
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpWorkerId: Long
          _tmpWorkerId = _stmt.getLong(_columnIndexOfWorkerId)
          val _tmpSiteId: Long
          _tmpSiteId = _stmt.getLong(_columnIndexOfSiteId)
          val _tmpDate: Long
          _tmpDate = _stmt.getLong(_columnIndexOfDate)
          val _tmpAmount: Double
          _tmpAmount = _stmt.getDouble(_columnIndexOfAmount)
          val _tmpNote: String
          _tmpNote = _stmt.getText(_columnIndexOfNote)
          _item = AdvanceEntity(_tmpId,_tmpWorkerId,_tmpSiteId,_tmpDate,_tmpAmount,_tmpNote)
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
