package com.example.grama_angana.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.grama_angana.domain.model.Booking
import com.example.grama_angana.domain.model.BookingStatus
import com.example.grama_angana.domain.repository.BookingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.*
import javax.inject.Inject

@HiltViewModel
class BookingViewModel @Inject constructor(
    private val repository: BookingRepository
) : ViewModel() {

    private val _bookings = MutableStateFlow<List<Booking>>(emptyList())
    val bookings: StateFlow<List<Booking>> = _bookings

    init {
        repository.getAllBookings()
            .onEach { _bookings.value = it }
            .launchIn(viewModelScope)
    }

    fun requestBooking(
        hallName: String,
        eventType: String,
        date: Long,
        startTime: Long,
        endTime: Long,
        purpose: String,
        userId: String
    ) {
        viewModelScope.launch {
            val booking = Booking(
                id = UUID.randomUUID().toString(),
                userId = userId,
                hallName = hallName,
                eventType = eventType,
                bookingDate = date,
                startTime = startTime,
                endTime = endTime,
                purpose = purpose,
                status = BookingStatus.PENDING
            )
            repository.requestBooking(booking)
        }
    }

    fun updateStatus(bookingId: String, status: BookingStatus) {
        viewModelScope.launch {
            repository.updateBookingStatus(bookingId, status.name)
        }
    }
}