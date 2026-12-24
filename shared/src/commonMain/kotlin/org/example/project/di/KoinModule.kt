package org.example.project.di

import io.ktor.client.engine.HttpClientEngine
import org.example.project.dependencies.AuthRepository
import org.example.project.dependencies.AuthRepositoryImpl
import org.example.project.dependencies.AuthViewModel
import org.example.project.ktor.getKtorClient
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect val ktorEngine: HttpClientEngine

expect val platformModule: Module

val sharedModule = module {
    singleOf(::AuthRepositoryImpl).bind<AuthRepository>()
    singleOf(::getKtorClient)
    viewModelOf(::AuthViewModel)
}