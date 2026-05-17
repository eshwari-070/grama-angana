package com.example.grama_angana.presentation.screens.booking

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.grama_angana.domain.model.BookingStatus
import com.example.grama_angana.presentation.screens.calendar.formatDate
import com.example.grama_angana.presentation.screens.calendar.formatTime
import com.example.grama_angana.presentation.viewmodel.BookingViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingDetailsScreen(
    bookingId: String,
    onNavigateBack: () -> Unit,
    viewModel: BookingViewModel = hiltViewModel()
) {
    val bookings by viewModel.bookings.collectAsState()
    val booking = bookings.find { it.id == bookingId }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Booking Details") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        booking?.let {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                DetailItem("Hall Name", it.hallName)
                DetailItem("Event Type", it.eventType)
                DetailItem("Date", formatDate(it.bookingDate))
                DetailItem("Time", "${formatTime(it.startTime)} - ${formatTime(it.endTime)}")
                DetailItem("Purpose", it.purpose)
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(text = "Status", style = MaterialTheme.typography.labelLarge)
                StatusCard(it.status)

                if (it.status == BookingStatus.PENDING) {
                    Spacer(modifier = Modifier.weight(1f))
                    // Cancellation or modification logic could go here
                }
            }
        } ?: Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
            Text("Booking not found")
        }
    }
}

@Composable
fun DetailItem(label: String, value: String) {
    Column {
        Text(text = label, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
        Text(text = value, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
        HorizontalDivider(modifier = Modifier.padding(top = 8.dp))
    }
}

@Composable
fun StatusCard(status: BookingStatus) {
    val color = when (status) {
        BookingStatus.APPROVED -> Color(0xFF4CAF50)
        BookingStatus.PENDING -> Color(0xFFFF9800)
        BookingStatus.REJECTED -> Color(0xFFF44336)
    }
    Card(
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.1f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = status.name,
            color = color,
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
    }
}
