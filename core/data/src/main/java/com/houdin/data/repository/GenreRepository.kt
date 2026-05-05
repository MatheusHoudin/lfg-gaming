package com.houdin.data.repository

import com.houdin.data.extensions.toDomain
import com.houdin.datasource_contracts.datasource.GenresDatasource
import com.houdin.datasource_contracts.di.RAWGGenresDatasource
import com.houdin.datasource_contracts.result.DataResult
import com.houdin.domain.model.Genre
import com.houdin.domain.repository.IGenreRepository
import com.houdin.domain.result.DomainError
import com.houdin.domain.result.DomainResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GenreRepository @Inject constructor(
    @RAWGGenresDatasource
    private val genresDatasource: GenresDatasource
) : IGenreRepository {
    override suspend fun getAllGenres(): Flow<DomainResult<List<Genre>>> = flow {
        emit(DomainResult.Loading)
        val result = when (val genres = genresDatasource.getAllGenres()) {
            is DataResult.Success -> DomainResult.Success(data = genres.data.map { it.toDomain() })
            is DataResult.Error -> DomainResult.Error(error = genres.error.toDomain())
        }
        emit(result)
    }
}