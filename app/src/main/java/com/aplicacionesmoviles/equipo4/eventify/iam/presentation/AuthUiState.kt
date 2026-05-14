package com.aplicacionesmoviles.equipo4.eventify.iam.presentation

data class AuthUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val isAuthenticated: Boolean = false
)
