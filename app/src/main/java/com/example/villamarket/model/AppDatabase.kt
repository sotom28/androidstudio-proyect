package com.example.villamarket.model

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [ProductoElectronico::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productoDao(): ProductoElectronicoDao
}

