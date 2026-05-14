package com.aplicacionesmoviles.equipo4.eventify.iam.domain.usecase

import com.aplicacionesmoviles.equipo4.eventify.core.network.ApiResult
import com.aplicacionesmoviles.equipo4.eventify.iam.domain.model.Session
import com.aplicacionesmoviles.equipo4.eventify.iam.domain.repository.IAuthRepository
import javax.inject.Inject

class SignUpUseCase @Inject constructor(
    private val repository: IAuthRepository
) {
    suspend operator fun invoke(email: String, password: String, role: String): ApiResult<Session> {
        return repository.signUp(email, password, role)
    }
}
