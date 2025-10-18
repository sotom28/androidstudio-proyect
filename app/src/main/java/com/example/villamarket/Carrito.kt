package com.example.villamarket

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Modifier
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.unit.dp
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.example.villamarket.model.ProductoElectronico


class Carrito {
    private val productosEnCarrito = mutableStateListOf<ProductoElectronico>()
    val productos: List<ProductoElectronico> get() = productosEnCarrito // Exponer lista pública

    fun agregarProducto(producto: ProductoElectronico) {
        val index = productosEnCarrito.indexOfFirst { it.nombre == producto.nombre }
        if (index >= 0) {
            val actual = productosEnCarrito[index]
            productosEnCarrito[index] = actual.copy(cantidad = actual.cantidad + 1)
        } else {
            productosEnCarrito.add(producto.copy(cantidad = 1))
        }
    }

    fun quitarProducto(producto: ProductoElectronico) {
        val index = productosEnCarrito.indexOfFirst { it.nombre == producto.nombre }
        if (index >= 0) {
            val actual = productosEnCarrito[index]
            if (actual.cantidad > 1) {
                productosEnCarrito[index] = actual.copy(cantidad = actual.cantidad - 1)
            } else {
                productosEnCarrito.removeAt(index)
            }
        }
    }

    fun comprarProducto(producto: ProductoElectronico) {
        val index = productosEnCarrito.indexOfFirst { it.nombre == producto.nombre }
        if (index >= 0) {
            val actual = productosEnCarrito[index]
            if (actual.cantidad > 1) {
                productosEnCarrito[index] = actual.copy(cantidad = actual.cantidad - 1)
            } else {
                productosEnCarrito.removeAt(index)
            }
        }
    }





    fun eliminarProducto(producto: ProductoElectronico) {
        productosEnCarrito.removeAll { it.nombre == producto.nombre }
    }

    fun limpiarCarrito() {
        productosEnCarrito.clear()
    }

    fun obtenerProductos(): List<ProductoElectronico> = productosEnCarrito

    fun total(): Double = productosEnCarrito.sumOf { it.precio * it.cantidad }
}


@Composable
fun ConfirmacionComprarScreen(total: Double, onVolver: () -> Unit) {
    val context = LocalContext.current
    LaunchedEffect(Unit) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://webpay3g.transbank.cl"))
        context.startActivity(intent)
    }
    androidx.compose.foundation.layout.Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
    ) {
        Text("COMPRA REALIZADA", style = androidx.compose.material3.MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(24.dp))
        Text("El total de su compra es: $${"%.2f".format(total)}")
        androidx.compose.material3.Button(onClick = onVolver) {
            Text("Volver al catálogo")
        }
    }
}

@Composable
fun Columnn() {
    TODO("Not yet implemented")
}

@Composable
fun PagoScreen(total: Double, onConfirmar: () -> Unit) {
    var nombre by remember { mutableStateOf("") }
    var numeroTarjeta by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var correoEnviado by remember { mutableStateOf(false) }

    androidx.compose.foundation.layout.Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
    ) {
        Text("Método de pago", style = androidx.compose.material3.MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre en la tarjeta") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = numeroTarjeta,
            onValueChange = { numeroTarjeta = it },
            label = { Text("Número de tarjeta") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = correo,
            onValueChange = { correo = it },
            label = { Text("Correo electrónico") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text("Total a pagar: $${"%.2f".format(total)}", style = androidx.compose.material3.MaterialTheme.typography.bodyLarge)
        Spacer(modifier = Modifier.height(24.dp))
        androidx.compose.material3.Button(
            onClick = {
                correoEnviado = true
                onConfirmar()
            },
            enabled = nombre.isNotBlank() && numeroTarjeta.isNotBlank() && correo.isNotBlank()
        ) {
            Text("Confirmar pago")
        }
        if (correoEnviado) {
            Spacer(modifier = Modifier.height(12.dp))
            Text("¡Correo de confirmación enviado a $correo!", color = androidx.compose.material3.MaterialTheme.colorScheme.primary)
        }
    }
}
