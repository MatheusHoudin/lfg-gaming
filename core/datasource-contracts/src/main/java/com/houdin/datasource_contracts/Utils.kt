package com.houdin.datasource_contracts

import com.houdin.datasource_contracts.result.DataError
import com.houdin.datasource_contracts.result.DataResult
import retrofit2.HttpException
import java.io.IOException

suspend fun <T> safeApiCall(
    call: suspend () -> T
): DataResult<T> {
    return try {
        DataResult.Success(call())
    } catch (e: IOException) {
        DataResult.Error(DataError.Network)
    } catch (e: HttpException) {
        DataResult.Error(
            DataError.Http(
                code = e.code(),
                message = e.message()
            )
        )
    } catch (e: Exception) {
        DataResult.Error(DataError.Unknown(e))
    }
}
