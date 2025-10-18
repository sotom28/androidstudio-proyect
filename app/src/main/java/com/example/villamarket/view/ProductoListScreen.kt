package com.example.villamarket.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.villamarket.model.ProductoElectronico

@Composable
fun ProductoListScreen(
    productos: List<ProductoElectronico>,
    onAgregarAlCarrito: (ProductoElectronico) -> Unit,
    onPerfil: () -> Unit // <-- Agregado el parámetro faltante
) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Catálogo de productos", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onPerfil, modifier = Modifier.fillMaxWidth()) {
            Text("Perfil")
        }
        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(productos) { producto ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(producto.nombre, style = MaterialTheme.typography.titleMedium)
                        Text(producto.descripcion)
                        Text("Precio: $${producto.precio}")
                        Text("Stock: ${producto.cantidad}")
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(onClick = { onAgregarAlCarrito(producto) }) {
                            Text("Agregar al carrito")
                        }
                    }
                }
            }
        }
    }
}
