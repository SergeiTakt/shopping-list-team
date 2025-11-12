package com.example.shoppinglist.feature.product.domain.impl

import com.example.shoppinglist.core.model.Failure
import com.example.shoppinglist.core.model.Resource
import com.example.shoppinglist.feature.product.domain.api.interactor.ProductInteractor
import com.example.shoppinglist.feature.product.domain.api.repository.ProductRepository
import com.example.shoppinglist.feature.product.domain.model.Product
import com.example.shoppinglist.feature.product.domain.model.ProductOrder
import kotlinx.coroutines.flow.Flow

class ProductInteractorImpl(
    private val productRepository: ProductRepository
) : ProductInteractor {

    override suspend fun insertProduct(product: Product) {
        productRepository.updateProduct(product)
    }

    override suspend fun deleteProduct(product: Product) {
        productRepository.deleteProduct(product)
    }

    override suspend fun updateProduct(product: Product) {
        productRepository.updateProduct(product)
    }

    override suspend fun deleteAllProducts() {
        productRepository.deleteAllProducts()
    }

    override suspend fun cleanPurchasedProducts() {
        productRepository.cleanPurchasedProducts()
    }

    override fun getAllProducts(order: ProductOrder): Flow<Resource<List<Product>, Failure>> {
        return productRepository.getAllProducts(order)
    }
}
