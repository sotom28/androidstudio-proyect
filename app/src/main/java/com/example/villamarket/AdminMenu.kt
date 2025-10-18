package com.example.villamarket

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


import com.example.villamarket.model.ProductoElectronico
import com.example.villamarket.view.AdminScreen

@Composable
fun AdminMenu(
    productos: List<ProductoElectronico>,
    onAgregarProducto: (ProductoElectronico) -> Unit,
    onModificarProducto: (ProductoElectronico) -> Unit,
    onEliminarProducto: (ProductoElectronico) -> Unit,
    onCerrarSesion: () -> Unit,
    onPerfil: () -> Unit // <-- Nuevo parámetro
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Menú de Administrador", modifier = Modifier.padding(bottom = 24.dp))
        AdminScreen(
            productos = productos,
            onAgregarProducto = onAgregarProducto,
            onModificarProducto = onModificarProducto,
            onEliminarProducto = onEliminarProducto
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onPerfil, modifier = Modifier.fillMaxWidth()) {
            Text("Perfil")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onCerrarSesion, modifier = Modifier.fillMaxWidth()) {
            Text("Cerrar sesión")
        }
    }
}
