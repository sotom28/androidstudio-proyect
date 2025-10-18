package com.example.villamarket

import android.util.Log
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.villamarket.AdminMenu
import com.example.villamarket.view.PerfilScreen
import com.example.villamarket.view.ProductoListScreen
import com.example.villamarket.model.ProductoElectronico

import com.example.villamarket.model.Usuario

// funcion de navegacion loque hace es manejar las pantallas
@Composable
fun Navnavigation(
    navController: NavHostController,
    isAdmin: Boolean,
    productos: List<ProductoElectronico>,
    onAgregarProducto: (ProductoElectronico) -> Unit,
    onModificarProducto: (ProductoElectronico) -> Unit,
    onEliminarProducto: (ProductoElectronico) -> Unit,
    onCerrarSesion: () -> Unit,
    usuarioActual: Usuario, // <-- Nuevo parámetro
    onGuardarPerfil: (Usuario) -> Unit = {} // <-- Nuevo parámetro opcional
) {
    NavHost(
        navController = navController,
        startDestination = if (isAdmin) "adminMenu" else "clienteMenu"
    ) {
        composable("adminMenu") {
            val result = runCatching {
                AdminMenu(
                    productos = productos,
                    onAgregarProducto = onAgregarProducto,
                    onModificarProducto = onModificarProducto,
                    onEliminarProducto = onEliminarProducto,
                    onCerrarSesion = onCerrarSesion,
                    onPerfil = { navController.navigate("perfil") }
                )
            }
            result.onFailure { t ->
                Log.e("Villamarket", "Error en adminMenu", t)
                Text("Error cargando panel de administrador: ${t.message}")
            }
        }
        composable("clienteMenu") {
            val result = runCatching {
                ProductoListScreen(
                    productos = productos,
                    onAgregarAlCarrito = { /* Aquí va la lógica para agregar al carrito */ },
                    onPerfil = { navController.navigate("perfil") }
                )
            }
            result.onFailure { t ->
                Log.e("Villamarket", "Error en clienteMenu", t)
                Text("Error cargando catálogo: ${t.message}")
            }
        }
        composable("perfil") {
            val result = runCatching {
                PerfilScreen(
                    usuario = usuarioActual,
                    onCerrarSesion = onCerrarSesion,
                    onGuardar = onGuardarPerfil
                )
            }
            result.onFailure { t ->
                Log.e("Villamarket", "Error en perfil", t)
                Text("Error cargando perfil: ${t.message}")
            }
        }
        // Puedes agregar más rutas aquí según lo necesites
    }
}
