package com.example.villamarket.model

data class Usuario(
    val nombre: String,
    val usuario: String,
    val contrasena: String, // Cambiado de 'string' a 'contrasena' para claridad
    val correo: String,
    val tipousuario: String // "admin" o "cliente"
)

val usuarios = listOf(
    Usuario("juanperez", "admin", "admin", "admin@gmail.com", "admin"),
    Usuario("mariaignacia", "cliente", "cliente", "mariaignacia@gmail.com", "cliente")
)
