package com.example.shoppinglist.base

sealed interface Failure {
    data object BadRequest : Failure
    data object NotFound : Failure
    data class Unknown(val cause: Throwable? = null) : Failure
}
