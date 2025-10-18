package com.example.villamarket.model

data class ProductoElectronico(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val precio: Double,
    val cantidad: Int,
    val categoria: String, // Cambiado de List<String> a String
    val imagenRes: Int? = null, // Opcional, para recursos locales
    val imagen: String? = null  // Opcional, para URL de imagen
)

