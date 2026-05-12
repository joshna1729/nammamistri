package com.nammamistri.app.`data`

import androidx.room.EntityDeleteOrUpdateAdapter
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
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class MaterialRateDao_Impl(
  __db: RoomDatabase,
) : MaterialRateDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfMaterialRateEntity: EntityInsertAdapter<MaterialRateEntity>

  private val __updateAdapterOfMaterialRateEntity: EntityDeleteOrUpdateAdapter<MaterialRateEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfMaterialRateEntity = object : EntityInsertAdapter<MaterialRateEntity>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `material_rates` (`id`,`name`,`unit`,`price`) VALUES (nullif(?, 0),?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: MaterialRateEntity) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.name)
        statement.bindText(3, entity.unit)
        statement.bindDouble(4, entity.price)
      }
    }
    this.__updateAdapterOfMaterialRateEntity = object : EntityDeleteOrUpdateAdapter<MaterialRateEntity>() {
      protected override fun createQuery(): String = "UPDATE OR ABORT `material_rates` SET `id` = ?,`name` = ?,`unit` = ?,`price` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: MaterialRateEntity) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.name)
        statement.bindText(3, entity.unit)
        statement.bindDouble(4, entity.price)
        statement.bindLong(5, entity.id)
      }
    }
  }

  public override suspend fun insert(rate: MaterialRateEntity): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfMaterialRateEntity.insertAndReturnId(_connection, rate)
    _result
  }

  public override suspend fun update(rate: MaterialRateEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __updateAdapterOfMaterialRateEntity.handle(_connection, rate)
  }

  public override fun rates(): Flow<List<MaterialRateEntity>> {
    val _sql: String = "SELECT * FROM material_rates ORDER BY name"
    return createFlow(__db, false, arrayOf("material_rates")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfUnit: Int = getColumnIndexOrThrow(_stmt, "unit")
        val _columnIndexOfPrice: Int = getColumnIndexOrThrow(_stmt, "price")
        val _result: MutableList<MaterialRateEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: MaterialRateEntity
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpUnit: String
          _tmpUnit = _stmt.getText(_columnIndexOfUnit)
          val _tmpPrice: Double
          _tmpPrice = _stmt.getDouble(_columnIndexOfPrice)
          _item = MaterialRateEntity(_tmpId,_tmpName,_tmpUnit,_tmpPrice)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun count(): Int {
    val _sql: String = "SELECT COUNT(*) FROM material_rates"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _result: Int
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp
        } else {
          _result = 0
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
