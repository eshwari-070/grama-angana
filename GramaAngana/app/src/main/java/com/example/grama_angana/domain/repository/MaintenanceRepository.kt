package com.example.grama_angana.domain.repository

import com.example.grama_angana.domain.model.Maintenance
import kotlinx.coroutines.flow.Flow

interface MaintenanceRepository {
    fun getAllMaintenanceTasks(): Flow<List<Maintenance>>
    suspend fun addMaintenanceTask(maintenance: Maintenance)
    suspend fun updateMaintenanceTask(maintenance: Maintenance)
}