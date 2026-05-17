package com.example.grama_angana.domain.model

data class Maintenance(
    val id: String,
    val itemName: String,
    val description: String,
    val targetAmount: Double,
    val collectedAmount: Double,
    val priority: MaintenancePriority,
    val status: MaintenanceStatus
)

enum class MaintenancePriority {
    LOW, MEDIUM, HIGH
}

enum class MaintenanceStatus {
    PENDING, IN_PROGRESS, COMPLETED
}