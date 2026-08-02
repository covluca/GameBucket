package org.covluca.gamebucket.di

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.covluca.gamebucket.data.GameRepository
import org.covluca.gamebucket.data.local.LocalDataSource
import org.covluca.gamebucket.data.remote.RemoteDataSource
import org.covluca.gamebucket.domain.services.BillingService
import org.covluca.gamebucket.domain.services.MockBillingService
import org.covluca.gamebucket.domain.services.RecommendationService
import org.covluca.gamebucket.presentation.BillingViewModel
import org.covluca.gamebucket.presentation.BucketListViewModel
import org.covluca.gamebucket.presentation.SearchViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.Module
import org.koin.dsl.module

val appModule = module {
    single {
        HttpClient {
            install(ContentNegotiation) {
                json(Json { ignoreUnknownKeys = true })
            }
            install(Logging) {
                level = LogLevel.ALL
            }
        }
    }

    single { RemoteDataSource(get(), "77f9c2d1591f4d938221882c091d311b") }
    single { LocalDataSource(get()) }
    single { GameRepository(get(), get()) }
    single { RecommendationService(get()) }
    single<BillingService> { MockBillingService() }

    viewModel { BucketListViewModel(get(), get()) }
    viewModel { SearchViewModel(get()) }
    viewModel { BillingViewModel(get()) }
}

expect fun platformModule(): Module
