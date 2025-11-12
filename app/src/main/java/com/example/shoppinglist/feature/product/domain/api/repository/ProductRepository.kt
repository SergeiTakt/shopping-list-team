package com.example.shoppinglist.feature.product.domain.api.repository

import com.example.shoppinglist.core.model.Failure
import com.example.shoppinglist.core.model.Resource
import com.example.shoppinglist.feature.product.domain.model.Product
import com.example.shoppinglist.feature.product.domain.model.ProductOrder
import kotlinx.coroutines.flow.Flow

interface ProductRepository {

    suspend fun insertProduct(product: Product)

    suspend fun deleteProduct(product: Product)

    suspend fun updateProduct(product: Product)

    fun getAllProducts(order: ProductOrder = ProductOrder.DEFAULT): Flow<Resource<List<Product>, Failure>>

    suspend fun deleteAllProducts()

    suspend fun cleanPurchasedProducts()
}
