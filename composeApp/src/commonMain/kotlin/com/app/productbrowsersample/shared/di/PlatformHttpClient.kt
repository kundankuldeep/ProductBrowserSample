package com.app.productbrowsersample.shared.di

import io.ktor.client.HttpClient

expect fun createHttpClient(): HttpClient
