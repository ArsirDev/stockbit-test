package com.stockbit.hiring.core.di

//import com.stockbit.local.di.localModule
import com.stockbit.hiring.auth.di.authModule
import com.stockbit.remote.di.createRemoteModule
import com.stockbit.repository.di.repositoryModule

val appComponent= listOf(createRemoteModule("https://api.github.com/"), repositoryModule, authModule
//    , localModule
)