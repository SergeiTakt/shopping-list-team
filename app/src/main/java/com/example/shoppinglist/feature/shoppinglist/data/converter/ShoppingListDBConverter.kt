package com.example.shoppinglist.feature.shoppinglist.data.converter

import com.example.shoppinglist.feature.shoppinglist.data.entity.ShoppingListEntity
import com.example.shoppinglist.feature.shoppinglist.domain.model.ShoppingList

class ShoppingListDBConverter {
    fun map(shoppingList: ShoppingList): ShoppingListEntity {
        return ShoppingListEntity(
            id = shoppingList.id,
            name = shoppingList.name,
            iconId = shoppingList.iconId,
            createdAt = shoppingList.createdAt
        )
    }

    fun map(shoppingList: ShoppingListEntity): ShoppingList {
        return ShoppingList(
            id = shoppingList.id,
            name = shoppingList.name,
            iconId = shoppingList.iconId,
            createdAt = shoppingList.createdAt
        )
    }

    fun map(shops: List<ShoppingListEntity>): List<ShoppingList> {
        return shops.map { shopList -> map(shopList) }
    }
}
