package com.example.grama_angana.di

import com.example.grama_angana.data.repository.AuthRepositoryImpl
import com.example.grama_angana.data.repository.BookingRepositoryImpl
import com.example.grama_angana.data.repository.EventRepositoryImpl
import com.example.grama_angana.data.repository.MaintenanceRepositoryImpl
import com.example.grama_angana.domain.repository.AuthRepository
import com.example.grama_angana.domain.repository.BookingRepository
import com.example.grama_angana.domain.repository.EventRepository
import com.example.grama_angana.domain.repository.MaintenanceRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository

    @Binds
    @Singleton
    abstract fun bindBookingRepository(impl: BookingRepositoryImpl): BookingRepository

    @Binds
    @Singleton
    abstract fun bindEventRepository(impl: EventRepositoryImpl): EventRepository

    @Binds
    @Singleton
    abstract fun bindMaintenanceRepository(impl: MaintenanceRepositoryImpl): MaintenanceRepository
}