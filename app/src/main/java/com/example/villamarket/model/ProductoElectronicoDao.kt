package com.example.villamarket.model

import androidx.room.*


@Dao
interface ProductoElectronicoDao {
    @Query("SELECT * FROM ProductoElectronico")
    suspend fun getAll(): List<ProductoElectronico>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(producto: ProductoElectronico)

    @Update
    suspend fun update(producto: ProductoElectronico)

    @Delete
    suspend fun delete(producto: ProductoElectronico)
}

