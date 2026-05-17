package com.example.grama_angana.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AiViewModel @Inject constructor(
    private val generativeModel: GenerativeModel
) : ViewModel() {

    private val _chatHistory = MutableStateFlow<List<Pair<String, Boolean>>>(emptyList())
    val chatHistory: StateFlow<List<Pair<String, Boolean>>> = _chatHistory.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun askAi(prompt: String) {
        viewModelScope.launch {
            _chatHistory.value = _chatHistory.value + (prompt to true)
            _isLoading.value = true
            try {
                val response = generativeModel.generateContent(
                    content {
                        text(prompt)
                    }
                )
                _chatHistory.value = _chatHistory.value + (response.text.orEmpty() to false)
            } catch (e: Exception) {
                _chatHistory.value = _chatHistory.value + ("Error: ${e.message}" to false)
            } finally {
                _isLoading.value = false
            }
        }
    }
}