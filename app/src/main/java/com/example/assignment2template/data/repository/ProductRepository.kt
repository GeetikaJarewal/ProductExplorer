
package com.example.assignment2template.data.repository

import com.example.assignment2template.data.local.dao.ProductDao
import com.example.assignment2template.data.local.entity.ProductEntity
import com.example.assignment2template.data.remote.api.ProductApiService
import com.example.assignment2template.data.remote.model.ProductResponse
import kotlinx.coroutines.flow.Flow

class ProductRepository(
    private val apiService: ProductApiService,
    private val productDao: ProductDao
) {

    // Get products from API
    suspend fun getProducts(): Result<ProductResponse> {
        return try {
            val response = apiService.getProducts()
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Search products through API
    suspend fun searchProducts(query: String): Result<ProductResponse> {
        return try {
            val response = apiService.searchProducts(query)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Save a favourite product
    suspend fun addFavourite(product: ProductEntity) {
        productDao.insertProduct(product)
    }

    // Get saved favourites
    fun getFavourites(): Flow<List<ProductEntity>> {
        return productDao.getAllProducts()
    }

    // Remove a favourite
    suspend fun removeFavourite(productId: Int) {
        productDao.deleteProductById(productId)
    }
}
