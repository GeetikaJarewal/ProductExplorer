
package com.example.assignment2template.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.assignment2template.data.local.entity.ProductEntity
import com.example.assignment2template.data.remote.model.Product

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    products: List<Product> = emptyList(),
    isLoading: Boolean = false,
    errorMessage: String? = null,
    favouriteProducts: List<ProductEntity> = emptyList(),
    favouriteIds: Set<Int> = emptySet(),
    onFavouriteClick: (Product) -> Unit = {}
) {
    var searchText by remember { mutableStateOf("") }
    var selectedTab by remember { mutableIntStateOf(0) }

    val displayedProducts = if (selectedTab == 0) {
        products.filter {
            it.title.contains(searchText, ignoreCase = true)
        }
    } else {
        favouriteProducts.map { savedProduct ->
            Product(
                id = savedProduct.id,
                title = savedProduct.title,
                description = savedProduct.description,
                category = savedProduct.category,
                price = savedProduct.price,
                rating = savedProduct.rating,
                thumbnail = savedProduct.thumbnail
            )
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Product Explorer") }
            )
        },
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {

            Text(
                text = "Explore Products",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(12.dp))

            TabRow(selectedTabIndex = selectedTab) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = { Text("All Products") }
                )

                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = { Text("Favourites (${favouriteProducts.size})") }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            if (selectedTab == 0) {
                OutlinedTextField(
                    value = searchText,
                    onValueChange = { searchText = it },
                    label = { Text("Search products") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(12.dp))
            }

            when {
                isLoading -> {
                    CircularProgressIndicator()
                    Text("Loading products...")
                }

                errorMessage != null -> {
                    Text(
                        text = errorMessage,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                displayedProducts.isEmpty() -> {
                    Text(
                        if (selectedTab == 0) {
                            "No products found."
                        } else {
                            "No favourites saved yet. Add some from All Products."
                        }
                    )
                }

                else -> {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(
                            items = displayedProducts,
                            key = { it.id }
                        ) { product ->

                            Card(
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp)
                                ) {
                                    Text(
                                        text = product.title,
                                        style = MaterialTheme.typography.titleMedium
                                    )

                                    Text(
                                        text = product.category,
                                        style = MaterialTheme.typography.bodySmall
                                    )

                                    Spacer(modifier = Modifier.height(6.dp))

                                    Text("Price: \$${product.price}")
                                    Text("Rating: ${product.rating}")

                                    Text(
                                        text = product.description,
                                        style = MaterialTheme.typography.bodyMedium
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))

                                    Button(
                                        onClick = {
                                            onFavouriteClick(product)
                                        }
                                    ) {
                                        Text(
                                            if (product.id in favouriteIds) {
                                                "♥ Remove Favourite"
                                            } else {
                                                "♡ Add to Favourites"
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
