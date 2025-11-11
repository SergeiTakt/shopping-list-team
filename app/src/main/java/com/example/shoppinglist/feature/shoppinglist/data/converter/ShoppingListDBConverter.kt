package com.example.shoppinglist.feature.shoppinglist.data.converter

import com.example.shoppinglist.feature.base.domainModels.ShoppingList
import com.example.shoppinglist.feature.shoppinglist.data.entity.ShoppingListEntity

class ShoppingListDBConverter {
    fun map(shoppingList: ShoppingList): ShoppingListEntity {
        return ShoppingListEntity(
            shopListId = shoppingList.id,
            name = shoppingList.name,
            iconId = shoppingList.iconId,
        )
    }

    fun map(shoppingList: ShoppingListEntity): ShoppingList {
        return ShoppingList(
            id = shoppingList.shopListId,
            name = shoppingList.name,
            iconId = shoppingList.iconId
        )
    }

    fun map(shops: List<ShoppingListEntity>): List<ShoppingList> {
        return shops.map { shopList ->  map(shopList) }
    }
}
