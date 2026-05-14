package com.aplicacionesmoviles.equipo4.eventify.iam.domain.usecase

import com.aplicacionesmoviles.equipo4.eventify.core.network.ApiResult
import com.aplicacionesmoviles.equipo4.eventify.iam.data.dto.CreateProfileRequestDto
import com.aplicacionesmoviles.equipo4.eventify.iam.domain.repository.IAuthRepository
import javax.inject.Inject

class CreateProfileUseCase @Inject constructor(
    private val repository: IAuthRepository
) {
    suspend operator fun invoke(profile: CreateProfileRequestDto): ApiResult<Unit> {
        return repository.createProfile(profile)
    }
}
