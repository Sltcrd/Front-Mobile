package com.aplicacionesmoviles.equipo4.eventify.iam.domain.usecase

import com.aplicacionesmoviles.equipo4.eventify.iam.domain.repository.IAuthRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetStoredTokenUseCase @Inject constructor(
    private val repository: IAuthRepository
) {
    operator fun invoke(): Flow<String?> = repository.getStoredToken()
}
