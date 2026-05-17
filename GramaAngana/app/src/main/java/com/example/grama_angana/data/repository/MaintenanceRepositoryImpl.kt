package com.example.grama_angana.data.repository

import com.example.grama_angana.data.local.dao.MaintenanceDao
import com.example.grama_angana.data.local.entity.MaintenanceEntity
import com.example.grama_angana.domain.model.Maintenance
import com.example.grama_angana.domain.model.MaintenancePriority
import com.example.grama_angana.domain.model.MaintenanceStatus
import com.example.grama_angana.domain.repository.MaintenanceRepository
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class MaintenanceRepositoryImpl @Inject constructor(
    private val maintenanceDao: MaintenanceDao,
    private val firestore: FirebaseFirestore
) : MaintenanceRepository {

    override fun getAllMaintenanceTasks(): Flow<List<Maintenance>> {
        return maintenanceDao.getAllMaintenanceTasks().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun addMaintenanceTask(maintenance: Maintenance) {
        val entity = maintenance.toEntity()
        maintenanceDao.insertMaintenance(entity)
        firestore.collection("maintenance").document(maintenance.id).set(entity).await()
    }

    override suspend fun updateMaintenanceTask(maintenance: Maintenance) {
        val entity = maintenance.toEntity()
        maintenanceDao.updateMaintenance(entity)
        firestore.collection("maintenance").document(maintenance.id).set(entity).await()
    }

    private fun MaintenanceEntity.toDomain() = Maintenance(
        id = id,
        itemName = itemName,
        description = description,
        targetAmount = targetAmount,
        collectedAmount = collectedAmount,
        priority = MaintenancePriority.valueOf(priority),
        status = MaintenanceStatus.valueOf(status)
    )

    private fun Maintenance.toEntity() = MaintenanceEntity(
        id = id,
        itemName = itemName,
        description = description,
        targetAmount = targetAmount,
        collectedAmount = collectedAmount,
        priority = priority.name,
        status = status.name
    )
}