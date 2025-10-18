package com.example.villamarket

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Clientemenu : AppCompatActivity() {
    // Simulación de productos
    private val productos = listOf("Manzana", "Banana", "Leche", "Pan", "Queso")
    private val carrito = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_clientemenu)

        val listView = findViewById<ListView>(R.id.lvProductos)
        val btnCarrito = findViewById<Button>(R.id.btnCarrito)

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, productos)
        listView.adapter = adapter

        // Al hacer click en un producto, se agrega al carrito
        listView.setOnItemClickListener { _, _, position, _ ->
            val producto = productos[position]
            carrito.add(producto)
            Toast.makeText(this, "$producto agregado al carrito", Toast.LENGTH_SHORT).show()
        }

        btnCarrito.setOnClickListener {
            // Pasar los productos del carrito a la actividad del carrito
            val intent = Intent(this, CarritoActivity::class.java)
            intent.putStringArrayListExtra("carrito", ArrayList(carrito))
            startActivity(intent)
        }
    }
}
