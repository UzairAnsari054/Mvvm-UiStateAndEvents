package com.example.uieventsuistates.myApp

sealed interface AuthUiEvent {
    data object NavigateHome : AuthUiEvent
    data class ShowSnackBar(val message: String) : AuthUiEvent
}