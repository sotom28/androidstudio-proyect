package com.example.villamarket

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MetodoPagoScreen(total: Double, onPagoConfirmado: () -> Unit) {
    var metodoSeleccionado by remember { mutableStateOf("") }
    var numeroTarjeta by remember { mutableStateOf("") }
    var nombreTitular by remember { mutableStateOf("") }
    var vencimiento by remember { mutableStateOf("") }
    var cvv by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Método de Pago", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))
        Text("Total a pagar: $${total}", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(24.dp))
        // Selección de método
        Text("Selecciona un método:")
        Row {
            Button(
                onClick = { metodoSeleccionado = "Tarjeta" },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (metodoSeleccionado == "Tarjeta") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
                )
            ) { Text("Tarjeta") }
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = { metodoSeleccionado = "Efectivo" },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (metodoSeleccionado == "Efectivo") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
                )
            ) { Text("Efectivo") }
        }
        Spacer(modifier = Modifier.height(16.dp))
        if (metodoSeleccionado == "Tarjeta") {
            OutlinedTextField(
                value = numeroTarjeta,
                onValueChange = { numeroTarjeta = it },
                label = { Text("Número de tarjeta") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = nombreTitular,
                onValueChange = { nombreTitular = it },
                label = { Text("Nombre del titular") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = vencimiento,
                onValueChange = { vencimiento = it },
                label = { Text("Vencimiento (MM/AA)") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = cvv,
                onValueChange = { cvv = it },
                label = { Text("CVV") },
                modifier = Modifier.fillMaxWidth()
            )
        }
        if (error.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(error, color = MaterialTheme.colorScheme.error)
        }
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = {
            if (metodoSeleccionado.isEmpty()) {
                error = "Selecciona un método de pago."
            } else if (metodoSeleccionado == "Tarjeta") {
                if (numeroTarjeta.length < 12 || nombreTitular.isBlank() || vencimiento.length != 5 || cvv.length < 3) {
                    error = "Completa todos los campos de la tarjeta correctamente."
                } else {
                    error = ""
                    onPagoConfirmado()
                }
            } else {
                error = ""
                onPagoConfirmado()
            }
        }) {
            Text("Confirmar pago")
        }
    }
}
