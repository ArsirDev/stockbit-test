package com.stockbit.hiring.auth.di

import com.stockbit.hiring.auth.login.presentation.LoginViewModel
import org.koin.android.viewmodel.dsl.viewModel
import org.koin.dsl.module

val authModule = module {
    viewModel { LoginViewModel() }
}