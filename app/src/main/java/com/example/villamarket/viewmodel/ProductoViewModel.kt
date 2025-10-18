package com.example.villamarket.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.villamarket.model.ProductoElectronico

import com.example.villamarket.repository.ProductoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProductoViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = ProductoRepository(application)
    private val _productos = MutableStateFlow<List<ProductoElectronico>>(emptyList())
    val productos: StateFlow<List<ProductoElectronico>> = _productos

    init {
        cargarProductos()
    }

    fun cargarProductos() {
        viewModelScope.launch {
            _productos.value = repository.getAll()
        }
    }

    fun agregarProducto(producto: ProductoElectronico) {
        viewModelScope.launch {
            repository.insert(producto)
            cargarProductos()
        }
    }

    fun modificarProducto(producto: ProductoElectronico) {
        viewModelScope.launch {
            repository.update(producto)
            cargarProductos()
        }
    }

    fun eliminarProducto(producto: ProductoElectronico) {
        viewModelScope.launch {
            repository.delete(producto)
            cargarProductos()
        }
    }
}
