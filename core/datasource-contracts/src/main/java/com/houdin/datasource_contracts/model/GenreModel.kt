package com.houdin.datasource_contracts.model

data class GenreModel(
    val id: String,
    val name: String,
    val slug: String,
    val gamesCount: Int? = null,
    val backgroundImage: String? = null,
)
