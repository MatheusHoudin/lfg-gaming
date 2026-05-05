package com.houdin.domain.model

data class Genre(
    val id: String,
    val name: String,
    val slug: String,
    val gamesCount: Int,
    val cover: String,
    val description: String? = null
)
