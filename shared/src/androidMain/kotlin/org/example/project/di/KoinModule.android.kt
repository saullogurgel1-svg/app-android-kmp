package org.example.project.di

import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttp
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

actual val ktorEngine: HttpClientEngine
    get() = OkHttp.create()
actual val platformModule: Module
    get() = module {
        singleOf(::ktorEngine)
    }
