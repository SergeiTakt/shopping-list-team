package com.example.shoppinglist.core.di

import com.example.shoppinglist.feature.shoppinglist.data.impl.ShoppingListRepositoryImpl
import com.example.shoppinglist.feature.shoppinglist.domain.api.repository.ShoppingListRepository
import org.koin.dsl.module

val repositoryModule = module {
    factory<ShoppingListRepository> {
        ShoppingListRepositoryImpl(
            dao = get(),
            shopConverter = get()
        )
    }
}
