package com.example.grama_angana.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.grama_angana.data.local.dao.BookingDao
import com.example.grama_angana.data.local.dao.EventDao
import com.example.grama_angana.data.local.dao.MaintenanceDao
import com.example.grama_angana.data.local.entity.BookingEntity
import com.example.grama_angana.data.local.entity.EventEntity
import com.example.grama_angana.data.local.entity.MaintenanceEntity

@Database(
    entities = [BookingEntity::class, EventEntity::class, MaintenanceEntity::class],
    version = 1,
    exportSchema = false
)
abstract class GramaAnganaDatabase : RoomDatabase() {
    abstract fun bookingDao(): BookingDao
    abstract fun eventDao(): EventDao
    abstract fun maintenanceDao(): MaintenanceDao
}