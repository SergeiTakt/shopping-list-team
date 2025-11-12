package com.example.shoppinglist.feature.product.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.shoppinglist.feature.product.domain.model.ProductUnit

@Entity(
    tableName = "product"
)
data class ProductEntity(
    @PrimaryKey(autoGenerate = true)
    val productId: Int,
    val shoppingListId: Int,
    val name: String,
    val quantity: Int = 0,
    val unit: Int = ProductUnit.PIECE.ordinal,
    val isPurchased: Boolean,
    val addedTime: Long = System.currentTimeMillis(),
    val userOrder: Long = addedTime,
)
