package com.example.footballlc.di

import com.example.footballlc.BuildConfig
import com.example.footballlc.data.network.FootballApi
import com.example.footballlc.data.repository.FootballRepository
import com.example.footballlc.domain.usecase.GetMatchInformationUseCase
import com.example.footballlc.presentation.LiveViewModel
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import okhttp3.Interceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    single<Interceptor> {
        Interceptor { chain ->
            val newRequest = chain.request().newBuilder()
                .addHeader("X-API-KEY", BuildConfig.API_KEY)
                .build()
            chain.proceed(newRequest)
        }
    }

    single {
        HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }

    single {
        OkHttpClient.Builder()
            .addInterceptor(get<Interceptor>())
            .addInterceptor(get<HttpLoggingInterceptor>())
            .build()
    }

    single<FootballApi> {
        Retrofit.Builder()
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .baseUrl(BuildConfig.BASE_URL)
            .build()
            .create(FootballApi::class.java)
    }

    single { FootballRepository(get()) }

    factory { GetMatchInformationUseCase(get()) }

    viewModel { LiveViewModel(get()) }
}
