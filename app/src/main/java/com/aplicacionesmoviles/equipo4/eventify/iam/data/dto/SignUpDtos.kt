package com.aplicacionesmoviles.equipo4.eventify.iam.data.dto

data class SignUpRequestDto(
    val username: String,
    val password: String,
    val roles: List<String>
)

data class CreateProfileRequestDto(
    val firstName: String,
    val lastName: String,
    val email: String,
    val street: String,
    val number: String,
    val city: String,
    val state: String,
    val zipCode: String,
    val country: String
)

data class ProfileResponseDto(
    val id: Int,
    val fullName: String,
    val email: String,
    val address: String
)
