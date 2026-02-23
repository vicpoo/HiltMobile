package com.vicpoo.hilt.features.rickandmorty.data.di

import com.vicpoo.hilt.features.rickandmorty.data.repositories.CharacterRepositoryImpl
import com.vicpoo.hilt.features.rickandmorty.domain.repositories.CharacterRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RickAndMortyRepositoryModule {
    @Binds
    @Singleton
    abstract fun bindCharacterRepository(
        characterRepositoryImpl: CharacterRepositoryImpl
    ): CharacterRepository
}