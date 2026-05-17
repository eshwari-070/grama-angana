package com.example.grama_angana.presentation.screens.maintenance

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.grama_angana.domain.model.Maintenance
import com.example.grama_angana.presentation.viewmodel.MaintenanceViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MaintenanceJarScreen(
    onNavigateBack: () -> Unit,
    viewModel: MaintenanceViewModel = hiltViewModel()
) {
    val tasks by viewModel.maintenanceTasks.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Maintenance Jar") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { /* Admin only: Add task */ }) {
                Icon(Icons.Default.Add, contentDescription = "Add Task")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(
                    text = "Village Infrastructure Needs",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Contribute to keep our community spaces beautiful.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            items(tasks) { task ->
                MaintenanceTaskItem(task, onContribute = { viewModel.contribute(task.id, 100.0) })
            }
        }
    }
}

@Composable
fun MaintenanceTaskItem(task: Maintenance, onContribute: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = task.itemName, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                PriorityChip(task.priority.name)
            }
            
            Text(text = task.description, style = MaterialTheme.typography.bodySmall)
            
            Spacer(modifier = Modifier.height(16.dp))
            
            val progress = (task.collectedAmount / task.targetAmount).toFloat().coerceIn(0f, 1f)
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth(),
            )
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "₹${task.collectedAmount.toInt()} collected", style = MaterialTheme.typography.labelSmall)
                Text(text = "Target: ₹${task.targetAmount.toInt()}", style = MaterialTheme.typography.labelSmall)
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Button(
                onClick = onContribute,
                modifier = Modifier.align(Alignment.End),
                enabled = task.status.name != "COMPLETED"
            ) {
                Text("Pledge Support (₹100)")
            }
        }
    }
}

@Composable
fun PriorityChip(priority: String) {
    val color = when (priority) {
        "HIGH" -> Color.Red
        "MEDIUM" -> Color(0xFFFF9800)
        else -> Color.Green
    }
    Surface(
        color = color.copy(alpha = 0.1f),
        shape = MaterialTheme.shapes.small
    ) {
        Text(
            text = priority,
            color = color,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold
        )
    }
}