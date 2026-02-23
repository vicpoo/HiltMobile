package com.vicpoo.hilt.features.rickandmorty.data.di

import com.vicpoo.hilt.features.rickandmorty.data.datasources.remote.api.RickAndMortyApi
import com.vicpoo.hilt.core.di.RickAndMortyRetrofit
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RickAndMortyNetworkModule {
    @Provides
    @Singleton
    fun provideRickAndMortyApi(@RickAndMortyRetrofit retrofit: Retrofit): RickAndMortyApi {
        return retrofit.create(RickAndMortyApi::class.java)
    }
}