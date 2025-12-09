package com.stockbit.remote.datasource

import retrofit2.Response

interface AuthService {
    fun login(email: String, password: String): Response<LoginRsponseDto>
}