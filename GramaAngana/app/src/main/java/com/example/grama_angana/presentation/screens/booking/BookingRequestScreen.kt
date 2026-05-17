package com.example.grama_angana.presentation.screens.booking

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.grama_angana.presentation.viewmodel.AuthViewModel
import com.example.grama_angana.presentation.viewmodel.BookingViewModel
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingRequestScreen(
    onNavigateBack: () -> Unit,
    bookingViewModel: BookingViewModel = hiltViewModel(),
    authViewModel: AuthViewModel = hiltViewModel()
) {
    val currentUser by authViewModel.currentUser.collectAsState()
    
    var hallName by remember { mutableStateOf("") }
    var eventType by remember { mutableStateOf("") }
    var purpose by remember { mutableStateOf("") }
    var date by remember { mutableStateOf(System.currentTimeMillis()) }
    var startTime by remember { mutableStateOf(System.currentTimeMillis()) }
    var endTime by remember { mutableStateOf(System.currentTimeMillis() + 3600000) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Request Booking") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = hallName,
                onValueChange = { hallName = it },
                label = { Text("Hall Name") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = eventType,
                onValueChange = { eventType = it },
                label = { Text("Event Type (e.g., Wedding, Meeting)") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = purpose,
                onValueChange = { purpose = it },
                label = { Text("Purpose of Booking") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            // Simplification: In a real app, use Date/Time pickers
            Text(text = "Date & Time selection placeholders", style = MaterialTheme.typography.labelMedium)

            Button(
                onClick = {
                    currentUser?.let {
                        bookingViewModel.requestBooking(
                            hallName = hallName,
                            eventType = eventType,
                            date = date,
                            startTime = startTime,
                            endTime = endTime,
                            purpose = purpose,
                            userId = it.uid
                        )
                        onNavigateBack()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Submit Request")
            }
        }
    }
}