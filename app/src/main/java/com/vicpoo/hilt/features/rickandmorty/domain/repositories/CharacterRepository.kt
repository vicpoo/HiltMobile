package com.vicpoo.hilt.features.rickandmorty.domain.repositories

import com.vicpoo.hilt.features.rickandmorty.domain.entities.Character

interface CharacterRepository {
    suspend fun getCharacters(page: Int): List<Character>
}