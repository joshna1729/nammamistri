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
public class PhotoDao_Impl(
  __db: RoomDatabase,
) : PhotoDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfSitePhotoEntity: EntityInsertAdapter<SitePhotoEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfSitePhotoEntity = object : EntityInsertAdapter<SitePhotoEntity>() {
      protected override fun createQuery(): String = "INSERT OR ABORT INTO `site_photos` (`id`,`siteId`,`uri`,`caption`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: SitePhotoEntity) {
        statement.bindLong(1, entity.id)
        statement.bindLong(2, entity.siteId)
        statement.bindText(3, entity.uri)
        statement.bindText(4, entity.caption)
        statement.bindLong(5, entity.createdAt)
      }
    }
  }

  public override suspend fun insert(photo: SitePhotoEntity): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfSitePhotoEntity.insertAndReturnId(_connection, photo)
    _result
  }

  public override fun photos(siteId: Long): Flow<List<SitePhotoEntity>> {
    val _sql: String = "SELECT * FROM site_photos WHERE siteId = ? ORDER BY createdAt DESC"
    return createFlow(__db, false, arrayOf("site_photos")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, siteId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfSiteId: Int = getColumnIndexOrThrow(_stmt, "siteId")
        val _columnIndexOfUri: Int = getColumnIndexOrThrow(_stmt, "uri")
        val _columnIndexOfCaption: Int = getColumnIndexOrThrow(_stmt, "caption")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _result: MutableList<SitePhotoEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: SitePhotoEntity
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpSiteId: Long
          _tmpSiteId = _stmt.getLong(_columnIndexOfSiteId)
          val _tmpUri: String
          _tmpUri = _stmt.getText(_columnIndexOfUri)
          val _tmpCaption: String
          _tmpCaption = _stmt.getText(_columnIndexOfCaption)
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          _item = SitePhotoEntity(_tmpId,_tmpSiteId,_tmpUri,_tmpCaption,_tmpCreatedAt)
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
