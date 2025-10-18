package com.example.villamarket.repository

import android.content.Context
import androidx.room.Room
import com.example.villamarket.model.ProductoElectronico
import com.example.villamarket.model.AppDatabase

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlin.getValue
import kotlin.lazy

class ProductoRepository(context: Context) {
    private val db: AppDatabase by lazy {
        Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            "villamarket-db"
        ).build()
    }
    private val productoDao = db.productoDao()

    suspend fun getAll(): List<ProductoElectronico> = withContext(Dispatchers.IO) {
        productoDao.getAll()
    }

    suspend fun insert(producto: ProductoElectronico) = withContext(Dispatchers.IO) {
        productoDao.insert(producto)
    }

    suspend fun update(producto: ProductoElectronico) = withContext(Dispatchers.IO) {
        productoDao.update(producto)
    }

    suspend fun delete(producto: ProductoElectronico) = withContext(Dispatchers.IO) {
        productoDao.delete(producto)
    }
}
