package com.nammamistri.app.`data`

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import javax.`annotation`.processing.Generated
import kotlin.Boolean
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class SiteDao_Impl(
  __db: RoomDatabase,
) : SiteDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfSiteEntity: EntityInsertAdapter<SiteEntity>

  private val __updateAdapterOfSiteEntity: EntityDeleteOrUpdateAdapter<SiteEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfSiteEntity = object : EntityInsertAdapter<SiteEntity>() {
      protected override fun createQuery(): String = "INSERT OR ABORT INTO `sites` (`id`,`name`,`location`,`archived`,`updatedAt`) VALUES (nullif(?, 0),?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: SiteEntity) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.name)
        statement.bindText(3, entity.location)
        val _tmp: Int = if (entity.archived) 1 else 0
        statement.bindLong(4, _tmp.toLong())
        statement.bindLong(5, entity.updatedAt)
      }
    }
    this.__updateAdapterOfSiteEntity = object : EntityDeleteOrUpdateAdapter<SiteEntity>() {
      protected override fun createQuery(): String = "UPDATE OR ABORT `sites` SET `id` = ?,`name` = ?,`location` = ?,`archived` = ?,`updatedAt` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: SiteEntity) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.name)
        statement.bindText(3, entity.location)
        val _tmp: Int = if (entity.archived) 1 else 0
        statement.bindLong(4, _tmp.toLong())
        statement.bindLong(5, entity.updatedAt)
        statement.bindLong(6, entity.id)
      }
    }
  }

  public override suspend fun insert(site: SiteEntity): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfSiteEntity.insertAndReturnId(_connection, site)
    _result
  }

  public override suspend fun update(site: SiteEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __updateAdapterOfSiteEntity.handle(_connection, site)
  }

  public override fun activeSites(): Flow<List<SiteEntity>> {
    val _sql: String = "SELECT * FROM sites WHERE archived = 0 ORDER BY updatedAt DESC"
    return createFlow(__db, false, arrayOf("sites")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfLocation: Int = getColumnIndexOrThrow(_stmt, "location")
        val _columnIndexOfArchived: Int = getColumnIndexOrThrow(_stmt, "archived")
        val _columnIndexOfUpdatedAt: Int = getColumnIndexOrThrow(_stmt, "updatedAt")
        val _result: MutableList<SiteEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: SiteEntity
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpLocation: String
          _tmpLocation = _stmt.getText(_columnIndexOfLocation)
          val _tmpArchived: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfArchived).toInt()
          _tmpArchived = _tmp != 0
          val _tmpUpdatedAt: Long
          _tmpUpdatedAt = _stmt.getLong(_columnIndexOfUpdatedAt)
          _item = SiteEntity(_tmpId,_tmpName,_tmpLocation,_tmpArchived,_tmpUpdatedAt)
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
