package com.stockbit.repository.auth

import java.util.concurrent.Flow

interface LoginRepository {
    fun login(email: String, password: String): Flow<Resource<LoginResponseDto>>
}