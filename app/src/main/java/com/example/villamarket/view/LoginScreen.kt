package com.example.villamarket.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.villamarket.model.ProductoElectronico
import kotlin.collections.sorted



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminScreen(
    productos: List<ProductoElectronico>,
    onAgregarProducto: (ProductoElectronico) -> Unit,
    onModificarProducto: (ProductoElectronico) -> Unit,
    onEliminarProducto: (ProductoElectronico) -> Unit,
) {
    var nombreNuevo by remember { mutableStateOf("") }
    var descripcionNueva by remember { mutableStateOf("") }
    var precioNuevo by remember { mutableStateOf("") }
    var stockNuevo by remember { mutableStateOf("") }
    var categoriaNueva by remember { mutableStateOf("") }
    var imagenNueva by remember { mutableStateOf("") }
    val categoriasExistentes = productos.map { it.categoria }.filter { it.isNotEmpty() }.distinct().sorted()
    var expanded by remember { mutableStateOf(false) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Panel de Administración", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = nombreNuevo,
            onValueChange = { nombreNuevo = it },
            label = { Text("Nombre producto") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = descripcionNueva,
            onValueChange = { descripcionNueva = it },
            label = { Text("Descripción") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = precioNuevo,
            onValueChange = { precioNuevo = it },
            label = { Text("Precio") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = stockNuevo,
            onValueChange = { stockNuevo = it },
            label = { Text("Stock") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                value = categoriaNueva,
                onValueChange = { categoriaNueva = it },
                label = { Text("Categoría") },
                modifier = Modifier.menuAnchor().fillMaxWidth(),
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) }
            )
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                categoriasExistentes.forEach { categoria ->
                    DropdownMenuItem(
                        text = { Text(categoria) },
                        onClick = {
                            categoriaNueva = categoria
                            expanded = false
                        }
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = imagenNueva,
            onValueChange = { imagenNueva = it },
            label = { Text("URL Imagen") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = {
                val precio = precioNuevo.toDoubleOrNull()
                val stock = stockNuevo.toIntOrNull()
                if (
                    nombreNuevo.isNotBlank() &&
                    descripcionNueva.isNotBlank() &&
                    precio != null &&
                    stock != null &&
                    categoriaNueva.isNotBlank()
                ) {
                    val nuevoId = (productos.maxOfOrNull { it.id } ?: 0) + 1
                    onAgregarProducto(
                        ProductoElectronico(
                            id = nuevoId,
                            nombre = nombreNuevo,
                            descripcion = descripcionNueva,
                            precio = precio,
                            imagenRes = 0,
                            cantidad = stock,
                            imagen = if (imagenNueva.isNotBlank()) imagenNueva else null,
                            categoria = categoriaNueva
                        )
                    )
                    nombreNuevo = ""
                    descripcionNueva = ""
                    precioNuevo = ""
                    stockNuevo = ""
                    categoriaNueva = ""
                    imagenNueva = ""
                }
            }) { Text("Agregar") }
            Button(onClick = {
                val precio = precioNuevo.toDoubleOrNull()
                val stock = stockNuevo.toIntOrNull()
                val productoExistente = productos.find { it.nombre == nombreNuevo }
                if (productoExistente != null && precio != null && stock != null) {
                    onModificarProducto(
                        productoExistente.copy(
                            descripcion = descripcionNueva,
                            precio = precio,
                            cantidad = stock,
                            imagen = if (imagenNueva.isNotBlank()) imagenNueva else null,
                            categoria = categoriaNueva
                        )
                    )
                    nombreNuevo = ""
                    descripcionNueva = ""
                    precioNuevo = ""
                    stockNuevo = ""
                    categoriaNueva = ""
                    imagenNueva = ""
                }
            }) { Text("Modificar") }
            Button(onClick = {
                val productoExistente = productos.find { it.nombre == nombreNuevo }
                if (productoExistente != null) {
                    onEliminarProducto(productoExistente)
                    nombreNuevo = ""
                    descripcionNueva = ""
                    precioNuevo = ""
                    stockNuevo = ""
                    categoriaNueva = ""
                    imagenNueva = ""
                }
            }) { Text("Eliminar") }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Text("Catálogo actual:", style = MaterialTheme.typography.titleMedium)
        LazyColumn(modifier = Modifier.fillMaxHeight(0.5f)) {
            items(productos) { producto ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            nombreNuevo = producto.nombre
                            descripcionNueva = producto.descripcion
                            precioNuevo = producto.precio.toString()
                            stockNuevo = producto.cantidad.toString()
                            categoriaNueva = producto.categoria
                            imagenNueva = producto.imagen ?: ""
                        }
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        producto.nombre + " - ${producto.categoria}",
                        modifier = Modifier.weight(1f)
                    )
                    Text("$${producto.precio}", modifier = Modifier.padding(start = 8.dp))
                }
            }
        }
    }
}
