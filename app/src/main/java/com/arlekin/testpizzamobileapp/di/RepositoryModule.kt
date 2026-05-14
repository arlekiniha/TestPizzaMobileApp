package com.arlekin.testpizzamobileapp.di

import com.arlekin.testpizzamobileapp.data.repository.PizzaRepositoryImpl
import com.arlekin.testpizzamobileapp.domain.repository.PizzaRepository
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
    abstract fun bindPizzaRepository(
        impl: PizzaRepositoryImpl
    ): PizzaRepository
}