package com.example.shoppinglist.feature.products.presentation.model

sealed interface ProductsEvent {
    object OnFloatingAddButtonClick : ProductsEvent
    object OnFloatingOkButtonClick : ProductsEvent
    object OnOverflowMenuClick : ProductsEvent
    class OnProductClick(val id: Int) : ProductsEvent
    class OnProductDelete(val id: Int) : ProductsEvent
    class OnProductEdit(val id: Int) : ProductsEvent
    object OnBackClick : ProductsEvent
}
