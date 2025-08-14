package com.example.hw3456m6.data.serviceLocator

import androidx.room.Room
import com.example.hw3456m6.data.api.CharacterApiService
import com.example.hw3456m6.data.api.EpisodeApiService
import com.example.hw3456m6.data.api.LocationApiService
import com.example.hw3456m6.data.db.AppDatabase
import com.example.hw3456m6.data.repository.CharactersRepository
import com.example.hw3456m6.data.repository.EpisodesRepository
import com.example.hw3456m6.data.repository.FavoriteCharactersRepository
import com.example.hw3456m6.data.repository.LocationsRepository
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

const val BASE_URL = "https://rickandmortyapi.com/"

val dataModule = module {
    single { provideOkHttpClient() }
    single { provideRetrofit(get()) }

    single { Room.databaseBuilder(get(), AppDatabase::class.java, "app_database").build() }
    single { get<AppDatabase>().favoriteCharacterDao() }

    single { get<Retrofit>().create(CharacterApiService::class.java) }
    single { get<Retrofit>().create(LocationApiService::class.java) }
    single { get<Retrofit>().create(EpisodeApiService::class.java) }

    single { CharactersRepository(get()) }
    single { LocationsRepository(get()) }
    single { EpisodesRepository(get()) }
    single { FavoriteCharactersRepository(get()) }
}

fun provideOkHttpClient(): OkHttpClient {
    return OkHttpClient.Builder()
        .connectTimeout(1, TimeUnit.MINUTES)
        .writeTimeout(1, TimeUnit.MINUTES)
        .readTimeout(1, TimeUnit.MINUTES)
        .addInterceptor(HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY))
        .build()
}

fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
    return Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .client(okHttpClient)
        .build()
}