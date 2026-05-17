package com.example.grama_angana.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.grama_angana.domain.model.User
import com.example.grama_angana.domain.model.UserRole
import com.example.grama_angana.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repository: AuthRepository
) : ViewModel() {

    val currentUser: StateFlow<User?> = repository.currentUser as StateFlow<User?>

    private val _authState = MutableSharedFlow<AuthEvent>()
    val authState: SharedFlow<AuthEvent> = _authState

    fun login(email: String, pass: String) {
        viewModelScope.launch {
            _authState.emit(AuthEvent.Loading)
            repository.login(email, pass).onSuccess {
                _authState.emit(AuthEvent.Success)
            }.onFailure {
                _authState.emit(AuthEvent.Error(it.message ?: "Login failed"))
            }
        }
    }

    fun signup(email: String, pass: String, name: String, role: UserRole) {
        viewModelScope.launch {
            _authState.emit(AuthEvent.Loading)
            repository.signup(email, pass, name, role).onSuccess {
                _authState.emit(AuthEvent.Success)
            }.onFailure {
                _authState.emit(AuthEvent.Error(it.message ?: "Signup failed"))
            }
        }
    }

    fun guestLogin() {
        viewModelScope.launch {
            _authState.emit(AuthEvent.Loading)
            repository.guestLogin().onSuccess {
                _authState.emit(AuthEvent.Success)
            }.onFailure {
                _authState.emit(AuthEvent.Error(it.message ?: "Guest login failed"))
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            repository.logout()
        }
    }

    sealed class AuthEvent {
        object Loading : AuthEvent()
        object Success : AuthEvent()
        data class Error(val message: String) : AuthEvent()
    }
}