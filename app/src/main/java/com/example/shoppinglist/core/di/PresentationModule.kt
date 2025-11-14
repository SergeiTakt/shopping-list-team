package com.example.shoppinglist.core.di

import com.example.shoppinglist.feature.shoppinglist.presentation.converter.ShoppingListConverter
import org.koin.dsl.module

val presentationModule = module {
    factory<ShoppingListConverter> {
        ShoppingListConverter()
    }
}
