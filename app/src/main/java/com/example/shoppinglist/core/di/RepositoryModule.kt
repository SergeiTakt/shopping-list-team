package com.example.shoppinglist.core.di

import com.example.shoppinglist.feature.product.data.impl.ProductRepositoryImpl
import com.example.shoppinglist.feature.product.domain.api.repository.ProductRepository
import com.example.shoppinglist.feature.shoppinglist.data.impl.ShoppingListRepositoryImpl
import com.example.shoppinglist.feature.shoppinglist.domain.api.repository.ShoppingListRepository
import org.koin.dsl.module

val repositoryModule = module {
    factory<ShoppingListRepository> {
        ShoppingListRepositoryImpl(
            shopDao = get(),
            shopConverter = get()
        )
    }

    factory<ProductRepository> {
        ProductRepositoryImpl(
            productDao = get(),
            productConverter = get()
        )
    }
}
