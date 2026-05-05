package com.houdin.domain.result

sealed interface DomainError {

    data object Network : DomainError

    data object NotFound : DomainError

    data object Unauthorized : DomainError

    data object Unknown : DomainError
}