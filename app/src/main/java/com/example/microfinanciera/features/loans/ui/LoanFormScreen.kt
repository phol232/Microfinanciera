package com.example.microfinanciera.features.loans.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LoanFormScreen(onSaved: () -> Unit) {
    val amount = remember { mutableStateOf("") }
    Scaffold { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Text("Nuevo crédito")
            OutlinedTextField(value = amount.value, onValueChange = { amount.value = it }, label = { Text("Monto") })
            Button(onClick = onSaved, modifier = Modifier.padding(top = 8.dp)) { Text("Guardar") }
        }
    }
}

