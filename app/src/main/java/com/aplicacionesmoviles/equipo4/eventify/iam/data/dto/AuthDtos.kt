package com.aplicacionesmoviles.equipo4.eventify.iam.data.dto

data class SignInRequestDto(
    val username: String,
    val password: String
)

data class AuthResponseDto(
    val token: String,
    val userId: String,
    val email: String
)
