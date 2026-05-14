package com.aplicacionesmoviles.equipo4.eventify.iam.di

import com.aplicacionesmoviles.equipo4.eventify.iam.data.remote.AuthApiService
import com.aplicacionesmoviles.equipo4.eventify.iam.data.repository.AuthRepositoryImpl
import com.aplicacionesmoviles.equipo4.eventify.iam.domain.repository.IAuthRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class IamModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): IAuthRepository

    companion object {
        @Provides
        @Singleton
        fun provideAuthApiService(retrofit: Retrofit): AuthApiService {
            return retrofit.create(AuthApiService::class.java)
        }
    }
}
