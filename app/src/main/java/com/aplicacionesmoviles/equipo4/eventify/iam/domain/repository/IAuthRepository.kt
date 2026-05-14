package com.aplicacionesmoviles.equipo4.eventify.iam.domain.repository

import com.aplicacionesmoviles.equipo4.eventify.core.network.ApiResult
import com.aplicacionesmoviles.equipo4.eventify.iam.data.dto.CreateProfileRequestDto
import com.aplicacionesmoviles.equipo4.eventify.iam.domain.model.Session
import kotlinx.coroutines.flow.Flow

interface IAuthRepository {
    suspend fun signIn(email: String, password: String): ApiResult<Session>
    suspend fun signUp(email: String, password: String, role: String): ApiResult<Session>
    suspend fun createProfile(profile: CreateProfileRequestDto): ApiResult<Unit>
    fun getStoredToken(): Flow<String?>
}
