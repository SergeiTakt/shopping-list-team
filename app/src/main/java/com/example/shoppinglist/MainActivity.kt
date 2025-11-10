package com.example.shoppinglist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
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
                Scaffold(
                    modifier = Modifier
                        .fillMaxSize(),
                    containerColor = SLTheme.colors.surface,
                ) { innerPadding ->
                    ShoppingListScreen(
                        modifier = Modifier.padding(innerPadding),
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}
