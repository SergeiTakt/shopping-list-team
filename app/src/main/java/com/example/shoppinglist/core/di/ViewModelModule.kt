package com.example.shoppinglist.core.di

import com.example.shoppinglist.feature.products.presentation.ProductsViewModel
import com.example.shoppinglist.feature.shoppinglist.ShoppingListViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel {
        ShoppingListViewModel()
    }

    viewModel {
        ProductsViewModel()
    }
}
