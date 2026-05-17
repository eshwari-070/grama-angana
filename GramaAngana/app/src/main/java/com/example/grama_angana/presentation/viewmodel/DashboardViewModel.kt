package com.example.grama_angana.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.grama_angana.domain.model.Booking
import com.example.grama_angana.domain.model.Event
import com.example.grama_angana.domain.model.Maintenance
import com.example.grama_angana.domain.repository.BookingRepository
import com.example.grama_angana.domain.repository.EventRepository
import com.example.grama_angana.domain.repository.MaintenanceRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val bookingRepository: BookingRepository,
    private val eventRepository: EventRepository,
    private val maintenanceRepository: MaintenanceRepository
) : ViewModel() {

    val uiState: StateFlow<DashboardUiState> = combine(
        bookingRepository.getAllBookings(),
        eventRepository.getAllEvents(),
        maintenanceRepository.getAllMaintenanceTasks()
    ) { bookings, events, maintenance ->
        DashboardUiState(
            upcomingEvents = events.take(5),
            recentBookings = bookings.take(5),
            maintenanceAlerts = maintenance.filter { it.priority.name == "HIGH" }
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = DashboardUiState()
    )
}

data class DashboardUiState(
    val upcomingEvents: List<Event> = emptyList(),
    val recentBookings: List<Booking> = emptyList(),
    val maintenanceAlerts: List<Maintenance> = emptyList()
)