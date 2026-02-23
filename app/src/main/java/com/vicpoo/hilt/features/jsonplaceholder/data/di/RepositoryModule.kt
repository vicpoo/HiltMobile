//RepositoryModule.kt
package com.vicpoo.hilt.features.jsonplaceholder.data.di

import com.vicpoo.hilt.features.jsonplaceholder.data.repositories.PostsRepositoryImpl
import com.vicpoo.hilt.features.jsonplaceholder.domain.repositories.PostsRepository

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindPostsRepository(
        postsRepositoryImpl: PostsRepositoryImpl
    ): PostsRepository
}