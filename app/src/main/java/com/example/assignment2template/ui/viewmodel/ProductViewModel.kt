
package com.example.assignment2template.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.assignment2template.data.local.entity.ProductEntity
import com.example.assignment2template.data.remote.model.Product
import com.example.assignment2template.data.repository.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProductViewModel(
    private val repository: ProductRepository
) : ViewModel() {

    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products

    private val _favouriteProducts =
        MutableStateFlow<List<ProductEntity>>(emptyList())
    val favouriteProducts: StateFlow<List<ProductEntity>> = _favouriteProducts

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    init {
        loadProducts()
        observeFavourites()
    }

    // Load products from API
    private fun loadProducts() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            val result = repository.getProducts()

            result.onSuccess { response ->
                _products.value = response.products
                _isLoading.value = false
            }

            result.onFailure { error ->
                _errorMessage.value =
                    error.message ?: "Unable to load products"
                _isLoading.value = false
            }
        }
    }

    // Observe favourites saved in Room
    private fun observeFavourites() {
        viewModelScope.launch {
            repository.getFavourites().collect { savedProducts ->
                _favouriteProducts.value = savedProducts
            }
        }
    }

    // Add or remove a favourite
    fun toggleFavourite(product: Product) {
        viewModelScope.launch {

            val alreadyFavourite =
                _favouriteProducts.value.any {
                    it.id == product.id
                }

            if (alreadyFavourite) {
                repository.removeFavourite(product.id)
            } else {
                val savedProduct = ProductEntity(
                    id = product.id,
                    title = product.title,
                    description = product.description,
                    category = product.category,
                    price = product.price,
                    rating = product.rating,
                    thumbnail = product.thumbnail
                )

                repository.addFavourite(savedProduct)
            }
        }
    }
}
