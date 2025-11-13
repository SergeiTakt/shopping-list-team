package com.example.shoppinglist.core.model

sealed interface Failure {
    data object BadRequest : Failure
    data object NotFound : Failure
    data class Unknown(val cause: Throwable? = null) : Failure
}
