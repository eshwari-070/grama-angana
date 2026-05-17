package com.example.grama_angana.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "maintenance")
data class MaintenanceEntity(
    @PrimaryKey val id: String,
    val itemName: String,
    val description: String,
    val targetAmount: Double,
    val collectedAmount: Double,
    val priority: String, // LOW, MEDIUM, HIGH
    val status: String // PENDING, IN_PROGRESS, COMPLETED
)