package com.example.shoppinglist.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.shoppinglist.ui.theme.SLTheme

@Composable
fun AppRoot() {
    val navController = rememberNavController()

    SLTheme {
        NavHost(
            navController = navController,
            startDestination = ShoppingList,
            modifier = Modifier.padding()
        ) {
            productsScreen { navController.popBackStack() }
            shoppingListScreen { shoppingListId -> navController.navigateToProduct(shoppingListId) }
        }
    }
}