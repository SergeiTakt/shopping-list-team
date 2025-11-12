package com.example.shoppinglist.base

sealed class Resource<out T, out E> {
    data class Success<T>(val data: T) : Resource<T, Nothing>()
    data class Error<E>(val error: E) : Resource<Nothing, E>()
}
