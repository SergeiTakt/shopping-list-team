package com.example.shoppinglist.base

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shoppinglist.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

abstract class BaseViewModel<Event, Action, State>(
    state: State
) : ViewModel() {

    protected val _state = MutableStateFlow(state)
    val state: StateFlow<State> = _state.asStateFlow()

    protected val _action = MutableStateFlow<Action?>(null)
    val action: StateFlow<Action?> = _action.asStateFlow()

    abstract val tag: String

    abstract fun obtainEvent(event: Event)

    protected fun runSafely(
        block: suspend () -> Unit,
        onError: (suspend (Throwable) -> Unit)? = null,
        errorMessage: String
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            runCatching {
                block()
            }.onFailure { error ->
                if (error is CancellationException) {
                    throw error
                }
                if (BuildConfig.DEBUG) {
                    Log.e(tag, errorMessage, error)
                }
                onError?.invoke(error)
            }
        }
    }
}
