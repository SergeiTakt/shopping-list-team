package com.example.shoppinglist.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.shoppinglist.feature.shoppinglist.ShoppingListScreen
import kotlinx.serialization.Serializable

@Serializable
object ShoppingList

fun NavGraphBuilder.shoppingListScreen(onNavigateToProduct: (Long) -> Unit) {
    composable<ShoppingList> {
        ShoppingListScreen(onNavigateToProduct = onNavigateToProduct)
    }
}

fun NavController.navigateToShoppingList() {
    navigate(route = ShoppingList)
}

