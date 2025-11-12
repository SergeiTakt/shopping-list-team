package com.example.shoppinglist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.shoppinglist.feature.shoppinglist.ShoppingListScreen
import com.example.shoppinglist.feature.shoppinglist.ShoppingListViewModel
import com.example.shoppinglist.ui.theme.SLTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel = ShoppingListViewModel()

            SLTheme {
                ShoppingListScreen(
                    viewModel = viewModel
                )
            }
        }
    }
}
