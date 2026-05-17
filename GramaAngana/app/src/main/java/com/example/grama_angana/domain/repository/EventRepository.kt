package com.example.grama_angana.domain.repository

import com.example.grama_angana.domain.model.Event
import kotlinx.coroutines.flow.Flow

interface EventRepository {
    fun getAllEvents(): Flow<List<Event>>
    suspend fun addEvent(event: Event)
}