package com.app.productbrowsersample.shared.di

import org.koin.core.context.startKoin
import org.koin.core.module.Module

fun initKoin(module: Module = appModule) {
    try {
        startKoin {
            modules(module)
        }
    } catch (e: Exception) {
        if (!e.message.orEmpty().contains("already been started", ignoreCase = true)) {
            throw e
        }
        // Already started (e.g. from another init path); skip
    }
}
