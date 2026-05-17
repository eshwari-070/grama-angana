package com.example.grama_angana.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookings")
data class BookingEntity(
    @PrimaryKey val id: String,
    val userId: String,
    val hallName: String,
    val eventType: String,
    val bookingDate: Long,
    val startTime: Long,
    val endTime: Long,
    val purpose: String,
    val status: String // PENDING, APPROVED, REJECTED
)