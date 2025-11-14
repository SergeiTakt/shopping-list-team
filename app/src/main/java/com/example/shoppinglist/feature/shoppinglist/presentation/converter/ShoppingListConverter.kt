package com.example.shoppinglist.feature.shoppinglist.presentation.converter

import com.example.shoppinglist.feature.shoppinglist.domain.model.ShoppingList
import com.example.shoppinglist.feature.shoppinglist.presentation.model.ShoppingListUI


class ShoppingListConverter {
    fun map(shoppingList: ShoppingList): ShoppingListUI{
        return ShoppingListUI(
            id = shoppingList.id,
            name = shoppingList.name,
            icon = shoppingList.iconId,
        )
    }

    fun map(shoppingList: ShoppingListUI): ShoppingList {
        return ShoppingList(
            id = shoppingList.id,
            name = shoppingList.name,
            iconId = shoppingList.icon
        )
    }

    fun map(shops: List<ShoppingList>): List<ShoppingListUI> {
        return shops.map { shopList -> map(shopList) }
    }

}