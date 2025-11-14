package com.example.shoppinglist.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.shoppinglist.feature.products.presentation.ProductsScreen
import kotlinx.serialization.Serializable

@Serializable
data class Product(val shoppingListId: Long)

fun NavGraphBuilder.productsScreen(onNavigateToShoppingList: () -> Unit) {
    composable<Product> { navBackStackEntry ->
        val route = navBackStackEntry.toRoute<Product>()
        ProductsScreen(
            shoppingListId = route.shoppingListId,
            onBackClick = onNavigateToShoppingList
        )
    }
}

fun NavController.navigateToProduct(shoppingListId: Long) {
    navigate(route = Product(shoppingListId = shoppingListId))
}
