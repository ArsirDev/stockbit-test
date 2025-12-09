package com.stockbit.remote.repository.auth

import com.stockbit.remote.datasource.AuthDatasource

class LoginRepositoryImpl(
    private val remoteDatasource: AuthDatasource
): LoginRepository {

    override fun login(email: String, password: String): Flow<Resource<LoginResponseDto>>

}