package com.example.shoppinglist.core.di

import com.example.shoppinglist.feature.product.domain.api.interactor.ProductInteractor
import com.example.shoppinglist.feature.product.domain.impl.ProductInteractorImpl
import com.example.shoppinglist.feature.shoppinglist.domain.api.interactor.ShoppingListInteractor
import com.example.shoppinglist.feature.shoppinglist.domain.impl.ShoppingListInteractorImpl
import org.koin.dsl.module

val interactorModule = module {
    factory<ShoppingListInteractor> {
        ShoppingListInteractorImpl(
            shoppingListRepository = get()
        )
    }

    factory<ProductInteractor> {
        ProductInteractorImpl(
            productRepository = get()
        )
    }
}
