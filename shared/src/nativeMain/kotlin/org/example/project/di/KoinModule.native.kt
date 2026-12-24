package org.example.project.di

import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.darwin.Darwin
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

actual val ktorEngine: HttpClientEngine
    get() = Darwin.create()
actual val platformModule: org.koin.core.module.Module
    get() = module {
        singleOf(::ktorEngine)
    }