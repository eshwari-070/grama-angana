package com.example.grama_angana.data.repository

import com.example.grama_angana.data.local.dao.EventDao
import com.example.grama_angana.data.local.entity.EventEntity
import com.example.grama_angana.domain.model.Event
import com.example.grama_angana.domain.repository.EventRepository
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class EventRepositoryImpl @Inject constructor(
    private val eventDao: EventDao,
    private val firestore: FirebaseFirestore
) : EventRepository {

    override fun getAllEvents(): Flow<List<Event>> {
        return eventDao.getAllEvents().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun addEvent(event: Event) {
        val entity = event.toEntity()
        eventDao.insertEvent(entity)
        firestore.collection("events").document(event.id).set(entity).await()
    }

    private fun EventEntity.toDomain() = Event(
        id = id,
        title = title,
        description = description,
        date = date,
        imageUrl = imageUrl,
        organizer = organizer
    )

    private fun Event.toEntity() = EventEntity(
        id = id,
        title = title,
        description = description,
        date = date,
        imageUrl = imageUrl,
        organizer = organizer
    )
}