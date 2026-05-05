package com.houdin.datasource_contracts.result

sealed interface DataError {

    data object Network : DataError

    data class Http(
        val code: Int,
        val message: String?
    ) : DataError

    data object Serialization : DataError

    data class Unknown(
        val throwable: Throwable
    ) : DataError
}
