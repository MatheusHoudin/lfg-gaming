package com.houdin.datasource_contracts.result

sealed interface DataResult<out T> {

    data class Success<T>(
        val data: T
    ) : DataResult<T>

    data class Error(
        val error: DataError
    ) : DataResult<Nothing>
}
