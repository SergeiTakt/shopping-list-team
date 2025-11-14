package com.example.shoppinglist.core.di

import com.example.shoppinglist.feature.shoppinglist.presentation.ShoppingListViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {
    viewModelOf(::ShoppingListViewModel)
}
