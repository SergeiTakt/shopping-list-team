package com.example.shoppinglist.core.model

sealed class Resource<out T, out E> {
    data class Success<T, E>(val data: T) : Resource<T, E>()
    data class Error<T, E>(val data: T? = null, val error: E) : Resource<T, E>()
}
