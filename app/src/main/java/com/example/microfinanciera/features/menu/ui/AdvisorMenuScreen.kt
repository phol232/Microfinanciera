package com.example.microfinanciera.features.menu.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.microfinanciera.navigation.Destinations

@Composable
fun AdvisorMenuScreen(onNavigate: (String) -> Unit) {
    val options = listOf(
        MenuOption("Clientes", Destinations.CLIENTS_LIST),
        MenuOption("Créditos", Destinations.LOAN_FORM),
        MenuOption("Pagos", Destinations.PAYMENTS_LIST),
        MenuOption("Tareas", Destinations.TASKS_LIST),
        MenuOption("Reportes", Destinations.REPORTS),
        MenuOption("Login", Destinations.LOGIN),
    )
    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("Menú del Asesor", style = MaterialTheme.typography.titleLarge)
            options.forEach { opt ->
                ListItem(
                    headlineContent = { Text(opt.title) },
                    modifier = Modifier.clickable { onNavigate(opt.route) }
                )
            }
        }
    }
}

