package com.aplicacionesmoviles.equipo4.eventify.iam.domain.model

data class Session(
    val token: String,
    val userId: String,
    val email: String
)
