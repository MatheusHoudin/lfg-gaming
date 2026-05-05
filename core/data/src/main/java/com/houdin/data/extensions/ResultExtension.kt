package com.houdin.data.extensions

import com.houdin.datasource_contracts.result.DataError
import com.houdin.domain.result.DomainError

fun DataError.toDomain(): DomainError {
    return when (this) {
        DataError.Network -> DomainError.Network
        is DataError.Http -> when (code) {
            401 -> DomainError.Unauthorized
            404 -> DomainError.NotFound
            else -> DomainError.Unknown
        }
        else -> DomainError.Unknown
    }
}