package com.example.onenzdataliteandroiddemo.repository.module

import com.example.onenzdataliteandroiddemo.repository.ScoreRepository
import com.example.onenzdataliteandroiddemo.repository.impl.ScoreRepositoryImpl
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
    abstract fun bindScoreRepository(
        impl: ScoreRepositoryImpl
    ): ScoreRepository
}

