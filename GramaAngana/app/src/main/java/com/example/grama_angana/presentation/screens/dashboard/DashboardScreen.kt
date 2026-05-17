package com.example.grama_angana.presentation.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.grama_angana.domain.model.Booking
import com.example.grama_angana.domain.model.Event
import com.example.grama_angana.domain.model.Maintenance
import com.example.grama_angana.presentation.viewmodel.DashboardViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    onNavigateToCalendar: () -> Unit,
    onNavigateToBooking: () -> Unit,
    onNavigateToMaintenance: () -> Unit,
    onNavigateToEvents: () -> Unit,
    onNavigateToAi: () -> Unit,
    onNavigateToSettings: () -> Unit,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Grama-Angana") },
                actions = {
                    IconButton(onClick = onNavigateToSettings) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onNavigateToAi) {
                Icon(Icons.Default.AutoAwesome, contentDescription = "AI Assistant")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            item {
                Text(
                    text = "Welcome back, Villager!",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            item {
                QuickActions(
                    onNavigateToCalendar = onNavigateToCalendar,
                    onNavigateToBooking = onNavigateToBooking,
                    onNavigateToMaintenance = onNavigateToMaintenance,
                    onNavigateToEvents = onNavigateToEvents
                )
            }

            if (uiState.maintenanceAlerts.isNotEmpty()) {
                item {
                    SectionHeader("Urgent Maintenance")
                    Spacer(modifier = Modifier.height(8.dp))
                    MaintenanceAlertList(uiState.maintenanceAlerts)
                }
            }

            item {
                SectionHeader("Upcoming Events")
                Spacer(modifier = Modifier.height(8.dp))
                EventList(uiState.upcomingEvents)
            }

            item {
                SectionHeader("Recent Bookings")
                Spacer(modifier = Modifier.height(8.dp))
                BookingList(uiState.recentBookings)
            }
        }
    }
}

@Composable
fun QuickActions(
    onNavigateToCalendar: () -> Unit,
    onNavigateToBooking: () -> Unit,
    onNavigateToMaintenance: () -> Unit,
    onNavigateToEvents: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        QuickActionItem("Calendar", Icons.Default.CalendarMonth, Color(0xFF4CAF50), onNavigateToCalendar)
        QuickActionItem("Book Hall", Icons.Default.AddBusiness, Color(0xFF2196F3), onNavigateToBooking)
        QuickActionItem("Maintain", Icons.Default.Build, Color(0xFFFF9800), onNavigateToMaintenance)
        QuickActionItem("Events", Icons.Default.Event, Color(0xFF9C27B0), onNavigateToEvents)
    }
}

@Composable
fun QuickActionItem(label: String, icon: ImageVector, color: Color, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Box(
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape)
                .background(color.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = label, tint = color)
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = label, style = MaterialTheme.typography.labelMedium)
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.SemiBold
    )
}

@Composable
fun MaintenanceAlertList(alerts: List<Maintenance>) {
    alerts.forEach { alert ->
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Warning, contentDescription = null, tint = MaterialTheme.colorScheme.error)
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(text = alert.itemName, fontWeight = FontWeight.Bold)
                    Text(text = alert.description, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
fun EventList(events: List<Event>) {
    if (events.isEmpty()) {
        Text("No upcoming events", style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
    } else {
        events.forEach { event ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = event.title, fontWeight = FontWeight.Bold)
                    Text(text = event.description, style = MaterialTheme.typography.bodySmall)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "Organizer: ${event.organizer}", style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }
}

@Composable
fun BookingList(bookings: List<Booking>) {
    if (bookings.isEmpty()) {
        Text("No recent bookings", style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
    } else {
        bookings.forEach { booking ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = booking.hallName, fontWeight = FontWeight.Bold)
                        Text(text = booking.eventType, style = MaterialTheme.typography.bodySmall)
                    }
                    StatusChip(booking.status.name)
                }
            }
        }
    }
}

@Composable
fun StatusChip(status: String) {
    val color = when (status) {
        "APPROVED" -> Color(0xFF4CAF50)
        "PENDING" -> Color(0xFFFF9800)
        "REJECTED" -> Color(0xFFF44336)
        else -> Color.Gray
    }
    Surface(
        color = color.copy(alpha = 0.1f),
        shape = RoundedCornerShape(16.dp)
    ) {
        Text(
            text = status,
            color = color,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold
        )
    }
}