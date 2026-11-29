
package com.example.assignment2template

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.assignment2template.data.local.database.ProductDatabase
import com.example.assignment2template.data.remote.api.ProductApiService
import com.example.assignment2template.data.remote.api.RetrofitInstance
import com.example.assignment2template.data.repository.ProductRepository
import com.example.assignment2template.ui.screens.HomeScreen
import com.example.assignment2template.ui.theme.Assignment2TemplateTheme
import com.example.assignment2template.ui.viewmodel.ProductViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            Assignment2TemplateTheme {

                // Create repository
                val repository = remember {
                    val apiService = RetrofitInstance.retrofit
                        .create(ProductApiService::class.java)

                    val database =
                        ProductDatabase.getDatabase(applicationContext)

                    ProductRepository(
                        apiService = apiService,
                        productDao = database.productDao()
                    )
                }

                // Create ViewModel factory
                val factory = remember(repository) {
                    object : ViewModelProvider.Factory {
                        override fun <T : ViewModel> create(
                            modelClass: Class<T>
                        ): T {
                            if (modelClass.isAssignableFrom(
                                    ProductViewModel::class.java
                                )
                            ) {
                                @Suppress("UNCHECKED_CAST")
                                return ProductViewModel(repository) as T
                            }

                            throw IllegalArgumentException(
                                "Unknown ViewModel class"
                            )
                        }
                    }
                }

                // Get ViewModel
                val productViewModel: ProductViewModel = viewModel(
                    factory = factory
                )

                // Observe ViewModel data
                val products by productViewModel.products.collectAsState()
                val favouriteProducts by
                productViewModel.favouriteProducts.collectAsState()
                val isLoading by productViewModel.isLoading.collectAsState()
                val errorMessage by
                productViewModel.errorMessage.collectAsState()

                // Display HomeScreen
                HomeScreen(
                    modifier = Modifier.fillMaxSize(),
                    products = products,
                    isLoading = isLoading,
                    errorMessage = errorMessage,
                    favouriteProducts = favouriteProducts,
                    favouriteIds = favouriteProducts.map { it.id }.toSet(),
                    onFavouriteClick = { product ->
                        productViewModel.toggleFavourite(product)
                    }
                )
            }
        }
    }
}
