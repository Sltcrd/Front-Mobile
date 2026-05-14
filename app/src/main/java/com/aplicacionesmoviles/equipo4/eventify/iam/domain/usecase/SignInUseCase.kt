package com.aplicacionesmoviles.equipo4.eventify.iam.domain.usecase

import com.aplicacionesmoviles.equipo4.eventify.core.network.ApiResult
import com.aplicacionesmoviles.equipo4.eventify.iam.domain.model.Session
import com.aplicacionesmoviles.equipo4.eventify.iam.domain.repository.IAuthRepository
import javax.inject.Inject

class SignInUseCase @Inject constructor(
    private val repository: IAuthRepository
) {
    suspend operator fun invoke(email: String, password: String): ApiResult<Session> {
        return repository.signIn(email, password)
    }
}
