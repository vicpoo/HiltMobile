package com.vicpoo.hilt.features.rickandmorty.data.repositories

import android.util.Log
import com.vicpoo.hilt.features.rickandmorty.data.datasources.remote.api.RickAndMortyApi
import com.vicpoo.hilt.features.rickandmorty.data.datasources.remote.mapper.toDomain
import com.vicpoo.hilt.features.rickandmorty.domain.entities.Character
import com.vicpoo.hilt.features.rickandmorty.domain.repositories.CharacterRepository
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val api: RickAndMortyApi
) : CharacterRepository {

    override suspend fun getCharacters(page: Int): List<Character> {
        val response = api.getCharacters(page)
        Log.d("RickAndMorty", response.toString())
        return response.results.map { it.toDomain() }
    }
}