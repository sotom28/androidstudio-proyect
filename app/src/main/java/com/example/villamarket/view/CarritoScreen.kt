package com.example.villamarket.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.villamarket.Carrito
import com.example.villamarket.model.ProductoElectronico

@Composable
fun CarritoScreen(
    carrito: Carrito,
    onQuitar: (ProductoElectronico) -> Unit,
    onEliminar: (ProductoElectronico) -> Unit,
    onLimpiar: () -> Unit,
    onComprar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Carrito de compras", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))
        if (carrito.productos.isEmpty()) {
            Text("El carrito está vacío.")
        } else {
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(carrito.productos) { producto ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(producto.nombre, modifier = Modifier.weight(1f))
                        Text("x${producto.cantidad}", modifier = Modifier.padding(horizontal = 8.dp))
                        IconButton(onClick = { onQuitar(producto) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Quitar uno")
                        }
                        IconButton(onClick = { onEliminar(producto) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Eliminar producto")
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("Total: $${carrito.total()}", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                Button(onClick = onLimpiar) { Text("Limpiar carrito") }
                Button(onClick = onComprar) { Text("Comprar") }
            }
        }
    }
}
