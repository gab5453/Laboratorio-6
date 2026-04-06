package com.example.myapplication

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun IMC() {
    // Variables de estado
    var pesoInput by remember { mutableStateOf("") }
    var alturaInput by remember { mutableStateOf("") }

    // Conversión
    val peso = pesoInput.toDoubleOrNull() ?: 0.0
    val altura = alturaInput.toDoubleOrNull() ?: 0.0

    val resultado = if (peso > 0.0 && altura > 0.0) {
        clasificarIMC(peso, altura)
    } else {
        "No se han ingresado datos validos"
    }

    // Interfaz
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "Bienvenido a la calculadora de IMC",
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Con esta aplicacion se mostrara los rangos de indice de Masa Corporal" ,
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = pesoInput,
            onValueChange = { pesoInput = it },
            label = { Text("Peso (kg)") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = alturaInput,
            onValueChange = { alturaInput = it },
            label = { Text("Altura (m)") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(32.dp))

        // Presenta el resultado
        Text(
            text = "Resultado: $resultado",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}