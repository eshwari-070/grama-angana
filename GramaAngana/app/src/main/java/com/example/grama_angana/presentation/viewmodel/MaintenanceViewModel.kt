package com.example.grama_angana.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.grama_angana.domain.model.Maintenance
import com.example.grama_angana.domain.model.MaintenancePriority
import com.example.grama_angana.domain.model.MaintenanceStatus
import com.example.grama_angana.domain.repository.MaintenanceRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.*
import javax.inject.Inject

@HiltViewModel
class MaintenanceViewModel @Inject constructor(
    private val repository: MaintenanceRepository
) : ViewModel() {

    private val _maintenanceTasks = MutableStateFlow<List<Maintenance>>(emptyList())
    val maintenanceTasks: StateFlow<List<Maintenance>> = _maintenanceTasks.asStateFlow()

    init {
        loadMaintenanceTasks()
    }

    private fun loadMaintenanceTasks() {
        viewModelScope.launch {
            repository.getAllMaintenanceTasks().collect {
                _maintenanceTasks.value = it
            }
        }
    }

    fun addMaintenanceTask(name: String, description: String, targetAmount: Double, priority: MaintenancePriority) {
        viewModelScope.launch {
            val task = Maintenance(
                id = UUID.randomUUID().toString(),
                itemName = name,
                description = description,
                targetAmount = targetAmount,
                collectedAmount = 0.0,
                priority = priority,
                status = MaintenanceStatus.PENDING
            )
            repository.addMaintenanceTask(task)
        }
    }

    fun contribute(taskId: String, amount: Double) {
        viewModelScope.launch {
            val task = _maintenanceTasks.value.find { it.id == taskId }
            task?.let {
                val updatedTask = it.copy(collectedAmount = it.collectedAmount + amount)
                repository.updateMaintenanceTask(updatedTask)
            }
        }
    }
}