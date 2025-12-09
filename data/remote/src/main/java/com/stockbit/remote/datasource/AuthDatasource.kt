package com.stockbit.remote.datasource

import java.io.IOException

class AuthDatasource(
    private val service: AuthService
) {

    fun login(email: String, password) = flow {
        try {
            emit(Resource.loading())
            val response = service.login(email, password)

            if (response.isSuccessful) {
                emit(Resource.success(response))
            } else {
                emit(Resource.error(Exception(), response.errorBody()))
            }
        } catch (e: IOException) {
            emit(Resource.error(e))
        }
    }
}