package com.example.grama_angana.domain.model

data class Booking(
    val id: String,
    val userId: String,
    val hallName: String,
    val eventType: String,
    val bookingDate: Long,
    val startTime: Long,
    val endTime: Long,
    val purpose: String,
    val status: BookingStatus
)

enum class BookingStatus {
    PENDING, APPROVED, REJECTED
}