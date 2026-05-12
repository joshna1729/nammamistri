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
public class BomDao_Impl(
  __db: RoomDatabase,
) : BomDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfBomRecordEntity: EntityInsertAdapter<BomRecordEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfBomRecordEntity = object : EntityInsertAdapter<BomRecordEntity>() {
      protected override fun createQuery(): String = "INSERT OR ABORT INTO `bom_records` (`id`,`siteId`,`length`,`height`,`unit`,`thicknessInches`,`bricks`,`cementBags`,`sandLoads`,`estimatedCost`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: BomRecordEntity) {
        statement.bindLong(1, entity.id)
        statement.bindLong(2, entity.siteId)
        statement.bindDouble(3, entity.length)
        statement.bindDouble(4, entity.height)
        statement.bindText(5, entity.unit)
        statement.bindDouble(6, entity.thicknessInches)
        statement.bindLong(7, entity.bricks.toLong())
        statement.bindDouble(8, entity.cementBags)
        statement.bindDouble(9, entity.sandLoads)
        statement.bindDouble(10, entity.estimatedCost)
        statement.bindLong(11, entity.createdAt)
      }
    }
  }

  public override suspend fun insert(record: BomRecordEntity): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfBomRecordEntity.insertAndReturnId(_connection, record)
    _result
  }

  public override fun recentForSite(siteId: Long): Flow<List<BomRecordEntity>> {
    val _sql: String = "SELECT * FROM bom_records WHERE siteId = ? ORDER BY createdAt DESC LIMIT 10"
    return createFlow(__db, false, arrayOf("bom_records")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, siteId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfSiteId: Int = getColumnIndexOrThrow(_stmt, "siteId")
        val _columnIndexOfLength: Int = getColumnIndexOrThrow(_stmt, "length")
        val _columnIndexOfHeight: Int = getColumnIndexOrThrow(_stmt, "height")
        val _columnIndexOfUnit: Int = getColumnIndexOrThrow(_stmt, "unit")
        val _columnIndexOfThicknessInches: Int = getColumnIndexOrThrow(_stmt, "thicknessInches")
        val _columnIndexOfBricks: Int = getColumnIndexOrThrow(_stmt, "bricks")
        val _columnIndexOfCementBags: Int = getColumnIndexOrThrow(_stmt, "cementBags")
        val _columnIndexOfSandLoads: Int = getColumnIndexOrThrow(_stmt, "sandLoads")
        val _columnIndexOfEstimatedCost: Int = getColumnIndexOrThrow(_stmt, "estimatedCost")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _result: MutableList<BomRecordEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: BomRecordEntity
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpSiteId: Long
          _tmpSiteId = _stmt.getLong(_columnIndexOfSiteId)
          val _tmpLength: Double
          _tmpLength = _stmt.getDouble(_columnIndexOfLength)
          val _tmpHeight: Double
          _tmpHeight = _stmt.getDouble(_columnIndexOfHeight)
          val _tmpUnit: String
          _tmpUnit = _stmt.getText(_columnIndexOfUnit)
          val _tmpThicknessInches: Double
          _tmpThicknessInches = _stmt.getDouble(_columnIndexOfThicknessInches)
          val _tmpBricks: Int
          _tmpBricks = _stmt.getLong(_columnIndexOfBricks).toInt()
          val _tmpCementBags: Double
          _tmpCementBags = _stmt.getDouble(_columnIndexOfCementBags)
          val _tmpSandLoads: Double
          _tmpSandLoads = _stmt.getDouble(_columnIndexOfSandLoads)
          val _tmpEstimatedCost: Double
          _tmpEstimatedCost = _stmt.getDouble(_columnIndexOfEstimatedCost)
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          _item = BomRecordEntity(_tmpId,_tmpSiteId,_tmpLength,_tmpHeight,_tmpUnit,_tmpThicknessInches,_tmpBricks,_tmpCementBags,_tmpSandLoads,_tmpEstimatedCost,_tmpCreatedAt)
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
