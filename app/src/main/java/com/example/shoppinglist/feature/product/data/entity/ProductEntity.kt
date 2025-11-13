package com.example.shoppinglist.feature.product.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.example.shoppinglist.feature.product.domain.model.ProductUnit
import com.example.shoppinglist.feature.shoppinglist.data.entity.ShoppingListEntity

@Entity(
    tableName = "product",
    foreignKeys = [
        ForeignKey(
            entity = ShoppingListEntity::class,
            parentColumns = ["id"],
            childColumns = ["shoppingListId"],
            onDelete = ForeignKey.CASCADE,
        )
    ],
    indices = [Index(value = ["shoppingListId"])]
)
data class ProductEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long,
    val shoppingListId: Long,
    val name: String,
    val quantity: Int = 0,
    val unit: Int = ProductUnit.PIECE.ordinal,
    val isPurchased: Boolean,
    val createdAt: Long = System.currentTimeMillis(),
    val userOrder: Long = createdAt,
)
