package com.example.grama_angana.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.grama_angana.domain.repository.BookingRepository
import com.example.grama_angana.domain.repository.MaintenanceRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class AnalyticsViewModel @Inject constructor(
    private val bookingRepository: BookingRepository,
    private val maintenanceRepository: MaintenanceRepository
) : ViewModel() {

    val analyticsState: StateFlow<AnalyticsUiState> = combine(
        bookingRepository.getAllBookings(),
        maintenanceRepository.getAllMaintenanceTasks()
    ) { bookings, maintenance ->
        val totalBookings = bookings.size
        val approvedBookings = bookings.count { it.status.name == "APPROVED" }
        val totalMaintenanceFunds = maintenance.sumOf { it.collectedAmount }
        
        AnalyticsUiState(
            totalBookings = totalBookings,
            approvedBookings = approvedBookings,
            totalMaintenanceFunds = totalMaintenanceFunds,
            bookingFrequency = bookings.groupBy { it.eventType }.mapValues { it.value.size }
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = AnalyticsUiState()
    )
}

data class AnalyticsUiState(
    val totalBookings: Int = 0,
    val approvedBookings: Int = 0,
    val totalMaintenanceFunds: Double = 0.0,
    val bookingFrequency: Map<String, Int> = emptyMap()
)