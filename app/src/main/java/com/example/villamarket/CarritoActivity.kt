package com.example.villamarket

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class CarritoActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_carrito)

        val listView = findViewById<ListView>(R.id.lvCarrito)
        val productosCarrito = intent.getStringArrayListExtra("carrito") ?: arrayListOf()
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, productosCarrito)
        listView.adapter = adapter
    }
}
