package com.example.microfinanciera.features.tasks.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TaskDetailScreen() {
    Scaffold { padding: PaddingValues ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Text("Detalle de tarea")
        }
    }
}
