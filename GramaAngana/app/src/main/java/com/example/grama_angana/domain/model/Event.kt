package com.example.grama_angana.domain.model

data class Event(
    val id: String,
    val title: String,
    val description: String,
    val date: Long,
    val imageUrl: String,
    val organizer: String
)