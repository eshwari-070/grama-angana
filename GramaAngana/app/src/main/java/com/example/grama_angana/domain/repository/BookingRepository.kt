package com.example.grama_angana.domain.repository

import com.example.grama_angana.domain.model.Booking
import kotlinx.coroutines.flow.Flow

interface BookingRepository {
    fun getAllBookings(): Flow<List<Booking>>
    fun getBookingsByUser(userId: String): Flow<List<Booking>>
    suspend fun requestBooking(booking: Booking)
    suspend fun updateBookingStatus(bookingId: String, status: String)
}