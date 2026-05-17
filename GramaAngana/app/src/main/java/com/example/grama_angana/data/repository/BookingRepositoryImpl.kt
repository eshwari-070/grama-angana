package com.example.grama_angana.data.repository

import com.example.grama_angana.data.local.dao.BookingDao
import com.example.grama_angana.data.local.entity.BookingEntity
import com.example.grama_angana.domain.model.Booking
import com.example.grama_angana.domain.model.BookingStatus
import com.example.grama_angana.domain.repository.BookingRepository
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class BookingRepositoryImpl @Inject constructor(
    private val bookingDao: BookingDao,
    private val firestore: FirebaseFirestore
) : BookingRepository {

    override fun getAllBookings(): Flow<List<Booking>> {
        return bookingDao.getAllBookings().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getBookingsByUser(userId: String): Flow<List<Booking>> {
        return bookingDao.getBookingsByUser(userId).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun requestBooking(booking: Booking) {
        val entity = booking.toEntity()
        bookingDao.insertBooking(entity)
        firestore.collection("bookings").document(booking.id).set(entity).await()
    }

    override suspend fun updateBookingStatus(bookingId: String, status: String) {
        firestore.collection("bookings").document(bookingId).update("status", status).await()
        // Local update will happen via sync or manual update
    }

    private fun BookingEntity.toDomain() = Booking(
        id = id,
        userId = userId,
        hallName = hallName,
        eventType = eventType,
        bookingDate = bookingDate,
        startTime = startTime,
        endTime = endTime,
        purpose = purpose,
        status = BookingStatus.valueOf(status)
    )

    private fun Booking.toEntity() = BookingEntity(
        id = id,
        userId = userId,
        hallName = hallName,
        eventType = eventType,
        bookingDate = bookingDate,
        startTime = startTime,
        endTime = endTime,
        purpose = purpose,
        status = status.name
    )
}