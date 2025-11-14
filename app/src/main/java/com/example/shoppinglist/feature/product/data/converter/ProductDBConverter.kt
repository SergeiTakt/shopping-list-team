package com.example.shoppinglist.feature.product.data.converter

import com.example.shoppinglist.feature.product.data.entity.ProductEntity
import com.example.shoppinglist.feature.product.domain.model.Product
import com.example.shoppinglist.feature.product.domain.model.ProductUnit
import com.example.shoppinglist.feature.product.domain.model.Quantity

class ProductDBConverter {
    fun map(product: ProductEntity): Product {
        return Product(
            id = product.id,
            shopListId = product.shoppingListId,
            name = product.name,
            quantity = Quantity(
                count = product.quantity,
                unit = ProductUnit.entries.getOrNull(product.unit) ?: ProductUnit.PIECE
            ),
            isPurchased = product.isPurchased,
            createdAt = product.createdAt,
            userOrder = product.userOrder
        )
    }

    fun map(product: Product): ProductEntity {
        return ProductEntity(
            id = product.id,
            shoppingListId = product.shopListId,
            name = product.name,
            quantity = product.quantity.count,
            unit = product.quantity.unit.ordinal,
            isPurchased = product.isPurchased,
            createdAt = product.createdAt,
            userOrder = product.userOrder
        )
    }

    fun map(productList: List<ProductEntity>): List<Product> {
        return productList.map { map(it) }
    }
}
