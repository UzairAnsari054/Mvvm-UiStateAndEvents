package com.example.uieventsuistates.myApp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {
    private val _state = MutableStateFlow(AuthUiState())
    val state = _state.asStateFlow()

    private val _eventChannel = Channel<AuthUiEvent>()
    val events = _eventChannel.receiveAsFlow()

    fun onUsernameChange(value: String) {
        _state.update { it.copy(userName = value) }
    }

    fun onPasswordChange(value: String) {
        _state.update { it.copy(password = value) }
    }

    fun signIn() {
        // Don't process sign-in if it's already loading
        if (_state.value.isLoading) {
            return
        }

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            delay(2000) // Simulate network request

            if (_state.value.userName == "test" && _state.value.password == "123") {
                _eventChannel.send(AuthUiEvent.NavigateHome)
            } else {
                _eventChannel.send(AuthUiEvent.ShowSnackBar(message = "Invalid Credentials"))
            }

            _state.update { it.copy(isLoading = false) }
        }
    }
}