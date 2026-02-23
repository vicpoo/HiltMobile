package com.vicpoo.hilt.features.rickandmorty.data.datasources.remote.api

import com.vicpoo.hilt.features.rickandmorty.data.datasources.remote.models.CharacterResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface RickAndMortyApi {
    @GET("character")
    suspend fun getCharacters(
        @Query("page") page: Int = 1
    ): CharacterResponseDto
}