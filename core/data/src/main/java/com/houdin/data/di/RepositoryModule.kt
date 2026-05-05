package com.houdin.data.di

import com.houdin.data.repository.GenreRepository
import com.houdin.domain.repository.IGenreRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Singleton
    @Binds
    abstract fun bindGenreRepository(
        impl: GenreRepository
    ): IGenreRepository
}