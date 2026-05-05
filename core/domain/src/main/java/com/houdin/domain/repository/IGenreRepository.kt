package com.houdin.domain.repository

import com.houdin.domain.model.Genre
import com.houdin.domain.result.DomainResult
import kotlinx.coroutines.flow.Flow

interface IGenreRepository {
    suspend fun getAllGenres(): Flow<DomainResult<List<Genre>>>
}