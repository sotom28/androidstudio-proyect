package com.example.villamarket

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import com.example.villamarket.model.ProductoElectronico
import com.example.villamarket.model.productosEjemplo
import com.example.villamarket.ui.theme.VillamarketTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VillamarketTheme {
                var isLoggedIn by remember { mutableStateOf(false) }
                var usuarioActual by remember { mutableStateOf<com.example.villamarket.model.Usuario?>(null) }
                val productos = remember { mutableStateListOf<ProductoElectronico>().apply { addAll(productosEjemplo) } }
                val navController = rememberNavController()

                if (!isLoggedIn) {
                    LoginScreen(onLoginSuccess = { usuario ->
                        usuarioActual = usuario
                        isLoggedIn = true
                        // Lanzar la Activity clientemenu al ingresar el cliente
                        val intent = Intent(this@MainActivity, Clientemenu::class.java)
                        startActivity(intent)
                    })
                } else if (usuarioActual != null) {
                    Navnavigation(
                        navController = navController,
                        isAdmin = usuarioActual!!.tipousuario == "admin",
                        productos = productos,
                        onAgregarProducto = { producto -> productos.add(producto) },
                        onModificarProducto = { producto ->
                            val idx = productos.indexOfFirst { it.id == producto.id }
                            if (idx != -1) productos[idx] = producto
                        },
                        onEliminarProducto = { producto -> productos.remove(producto) },
                        onCerrarSesion = {
                            isLoggedIn = false
                            usuarioActual = null
                        },
                        usuarioActual = usuarioActual!!,
                        onGuardarPerfil = { nuevoUsuario -> usuarioActual = nuevoUsuario }
                    )
                }
            }
        }
    }
}

// 🔹 Logo del encabezado
@Composable
fun LogoApp() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_foreground),
            contentDescription = "Logo Villamarket",
            modifier = Modifier.size(96.dp)
        )
    }
}

// 🔹 Pantalla simple de ejemplo para Trankbank
@Composable
fun TrankbankScreen(total: Double, onVolver: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Gracias por tu compra", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))
        Text("Total pagado: $${'$'}{total}", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = onVolver) {
            Text("Volver a la tienda")
        }
    }
}
