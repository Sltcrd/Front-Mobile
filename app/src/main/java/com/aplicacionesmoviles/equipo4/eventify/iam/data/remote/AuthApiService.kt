package com.aplicacionesmoviles.equipo4.eventify.iam.data.remote

import com.aplicacionesmoviles.equipo4.eventify.iam.data.dto.AuthResponseDto
import com.aplicacionesmoviles.equipo4.eventify.iam.data.dto.SignInRequestDto
import com.aplicacionesmoviles.equipo4.eventify.iam.data.dto.SignUpRequestDto
import com.aplicacionesmoviles.equipo4.eventify.iam.data.dto.CreateProfileRequestDto
import com.aplicacionesmoviles.equipo4.eventify.iam.data.dto.ProfileResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApiService {
    @POST("api/v1/authentication/sign-in")
    suspend fun signIn(@Body request: SignInRequestDto): Response<AuthResponseDto>

    @POST("api/v1/authentication/sign-up")
    suspend fun signUp(@Body request: SignUpRequestDto): Response<AuthResponseDto>

    @POST("api/v1/profiles")
    suspend fun createProfile(@Body request: CreateProfileRequestDto): Response<ProfileResponseDto>
}
