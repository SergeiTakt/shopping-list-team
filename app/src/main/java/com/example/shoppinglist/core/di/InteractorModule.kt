package com.example.shoppinglist.core.di

import com.example.shoppinglist.feature.shoppinglist.domain.api.interactor.ShoppingListInteractor
import com.example.shoppinglist.feature.shoppinglist.domain.impl.ShoppingListInteractorImpl
import org.koin.dsl.module

val interactorModule = module {
    factory<ShoppingListInteractor> {
        ShoppingListInteractorImpl(
            shoppingListRepository = get()
        )
    }
}
