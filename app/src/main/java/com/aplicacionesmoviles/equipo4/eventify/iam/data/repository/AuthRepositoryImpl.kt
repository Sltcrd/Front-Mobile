package com.aplicacionesmoviles.equipo4.eventify.iam.data.repository

import com.aplicacionesmoviles.equipo4.eventify.core.network.ApiResult
import com.aplicacionesmoviles.equipo4.eventify.core.storage.DataStoreManager
import com.aplicacionesmoviles.equipo4.eventify.iam.data.dto.CreateProfileRequestDto
import com.aplicacionesmoviles.equipo4.eventify.iam.data.dto.SignInRequestDto
import com.aplicacionesmoviles.equipo4.eventify.iam.data.dto.SignUpRequestDto
import com.aplicacionesmoviles.equipo4.eventify.iam.data.remote.AuthApiService
import com.aplicacionesmoviles.equipo4.eventify.iam.domain.model.Session
import com.aplicacionesmoviles.equipo4.eventify.iam.domain.repository.IAuthRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val apiService: AuthApiService,
    private val dataStoreManager: DataStoreManager
) : IAuthRepository {

    override suspend fun signIn(email: String, password: String): ApiResult<Session> {
        return try {
            val response = apiService.signIn(SignInRequestDto(email, password))
            if (response.isSuccessful) {
                val body = response.body()!!
                dataStoreManager.saveSession(body.token, body.userId, body.email)
                ApiResult.Success(Session(body.token, body.userId, body.email))
            } else {
                ApiResult.Error(response.code(), response.message())
            }
        } catch (e: Exception) {
            ApiResult.Error(exception = e)
        }
    }

    override suspend fun signUp(email: String, password: String, role: String): ApiResult<Session> {
        return try {
            val response = apiService.signUp(SignUpRequestDto(email, password, listOf(role)))
            if (response.isSuccessful) {
                val body = response.body()!!
                dataStoreManager.saveSession(body.token, body.userId, body.email)
                ApiResult.Success(Session(body.token, body.userId, body.email))
            } else {
                ApiResult.Error(response.code(), response.message())
            }
        } catch (e: Exception) {
            ApiResult.Error(exception = e)
        }
    }

    override suspend fun createProfile(profile: CreateProfileRequestDto): ApiResult<Unit> {
        return try {
            val response = apiService.createProfile(profile)
            if (response.isSuccessful) {
                ApiResult.Success(Unit)
            } else {
                ApiResult.Error(response.code(), response.message())
            }
        } catch (e: Exception) {
            ApiResult.Error(exception = e)
        }
    }

    override fun getStoredToken(): Flow<String?> = dataStoreManager.token
}
