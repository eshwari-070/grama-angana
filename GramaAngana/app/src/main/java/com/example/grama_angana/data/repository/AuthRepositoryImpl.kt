package com.example.grama_angana.data.repository

import com.example.grama_angana.domain.model.User
import com.example.grama_angana.domain.model.UserRole
import com.example.grama_angana.domain.repository.AuthRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) : AuthRepository {

    override val currentUser: Flow<User?> = callbackFlow {
        val listener = FirebaseAuth.AuthStateListener { firebaseAuth ->
            val firebaseUser = firebaseAuth.currentUser
            if (firebaseUser == null) {
                trySend(null)
            } else {
                // Fetch user data from Firestore to get the role
                firestore.collection("users").document(firebaseUser.uid).get()
                    .addOnSuccessListener { document ->
                        if (document.exists()) {
                            val user = User(
                                uid = firebaseUser.uid,
                                email = firebaseUser.email ?: "",
                                displayName = document.getString("displayName") ?: "",
                                role = UserRole.valueOf(document.getString("role") ?: "CITIZEN")
                            )
                            trySend(user)
                        } else {
                            trySend(null)
                        }
                    }
                    .addOnFailureListener {
                        trySend(null)
                    }
            }
        }
        auth.addAuthStateListener(listener)
        awaitClose { auth.removeAuthStateListener(listener) }
    }

    override suspend fun login(email: String, pass: String): Result<User> {
        return try {
            val result = auth.signInWithEmailAndPassword(email, pass).await()
            val firebaseUser = result.user ?: throw Exception("Login failed")
            val document = firestore.collection("users").document(firebaseUser.uid).get().await()
            val user = User(
                uid = firebaseUser.uid,
                email = firebaseUser.email ?: "",
                displayName = document.getString("displayName") ?: "",
                role = UserRole.valueOf(document.getString("role") ?: "CITIZEN")
            )
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun signup(email: String, pass: String, name: String, role: UserRole): Result<User> {
        return try {
            val result = auth.createUserWithEmailAndPassword(email, pass).await()
            val firebaseUser = result.user ?: throw Exception("Signup failed")
            val user = User(
                uid = firebaseUser.uid,
                email = email,
                displayName = name,
                role = role
            )
            firestore.collection("users").document(firebaseUser.uid).set(
                mapOf(
                    "uid" to user.uid,
                    "email" to user.email,
                    "displayName" to user.displayName,
                    "role" to user.role.name
                )
            ).await()
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun logout() {
        auth.signOut()
    }

    override suspend fun guestLogin(): Result<User> {
        return try {
            val result = auth.signInAnonymously().await()
            val firebaseUser = result.user ?: throw Exception("Guest login failed")
            val user = User(
                uid = firebaseUser.uid,
                email = "guest@gramaangana.com",
                displayName = "Guest User",
                role = UserRole.CITIZEN
            )
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}