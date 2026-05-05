package com.houdin.data.extensions

import com.houdin.datasource_contracts.model.GenreModel
import com.houdin.domain.model.Genre

fun GenreModel.toDomain(): Genre = Genre(
    id = id,
    name = name,
    slug = slug,
    gamesCount = gamesCount ?: 0,
    cover = backgroundImage ?: "",
)