package com.example.shoppinglist.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.shoppinglist.feature.products.presentation.ProductsScreen
import kotlinx.serialization.Serializable

@Serializable
data class Product(val id: Long)

fun NavGraphBuilder.productsScreen(onNavigateToShoppingList: () -> Unit) {
    composable<Product> { navBackStackEntry ->
        val route = navBackStackEntry.toRoute<Product>()
        ProductsScreen(
            id = route.id,
            onNavigateToShoppingList = onNavigateToShoppingList
        )
    }
}

fun NavController.navigateToProduct(id: Long) {
    navigate(route = Product(id = id))
}
