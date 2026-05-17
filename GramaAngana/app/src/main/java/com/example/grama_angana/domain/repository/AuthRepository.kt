package com.example.grama_angana.domain.repository

import com.example.grama_angana.domain.model.User
import com.example.grama_angana.domain.model.UserRole
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val currentUser: Flow<User?>
    suspend fun login(email: String, pass: String): Result<User>
    suspend fun signup(email: String, pass: String, name: String, role: UserRole): Result<User>
    suspend fun logout()
    suspend fun guestLogin(): Result<User>
}