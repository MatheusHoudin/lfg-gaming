package com.houdin.domain.result

sealed interface DomainResult<out T> {

    data object Loading : DomainResult<Nothing>


    data class Success<T>(
        val data: T
    ) : DomainResult<T>

    data class Error(
        val error: DomainError
    ) : DomainResult<Nothing>
}