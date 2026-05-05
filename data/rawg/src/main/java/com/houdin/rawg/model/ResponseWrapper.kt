package com.houdin.rawg.model

import kotlinx.serialization.Serializable

data class ResponseWrapper(
    val results: List<RawgGenre>
)