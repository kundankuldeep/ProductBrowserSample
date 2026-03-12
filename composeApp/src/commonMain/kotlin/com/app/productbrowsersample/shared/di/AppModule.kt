package com.app.productbrowsersample.shared.di

import com.app.productbrowsersample.shared.data.remote.ProductApiService
import com.app.productbrowsersample.shared.data.repository.ProductRepositoryImpl
import com.app.productbrowsersample.shared.domain.repository.ProductRepository
import com.app.productbrowsersample.shared.domain.usecase.GetCategoriesUseCase
import com.app.productbrowsersample.shared.domain.usecase.GetProductByIdUseCase
import com.app.productbrowsersample.shared.domain.usecase.GetProductsByCategoryUseCase
import com.app.productbrowsersample.shared.domain.usecase.GetProductsUseCase
import com.app.productbrowsersample.shared.domain.usecase.SearchProductsUseCase
import com.app.productbrowsersample.shared.presentation.viewmodel.ProductDetailViewModel
import com.app.productbrowsersample.shared.presentation.viewmodel.ProductListViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val appModule = module {

    single { createHttpClient() }

    single { ProductApiService(get()) }

    singleOf(::ProductRepositoryImpl) bind ProductRepository::class

    singleOf(::GetProductsUseCase)
    singleOf(::SearchProductsUseCase)
    singleOf(::GetProductByIdUseCase)
    singleOf(::GetCategoriesUseCase)
    singleOf(::GetProductsByCategoryUseCase)

    single<CoroutineScope> { CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate) }

    single { ProductListViewModel(get(), get(), get(), get(), get()) }
    factory { ProductDetailViewModel(get(), get()) }
}
