package com.example.microfinanciera.features.clients.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ClientsListScreen(onOpenDetail: () -> Unit) {
    Scaffold { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Clientes")
            repeat(5) { idx ->
                ListItem(
                    headlineContent = { Text("Cliente #$idx") },
                    modifier = Modifier.clickable { onOpenDetail() }
                )
            }
        }
    }
}

