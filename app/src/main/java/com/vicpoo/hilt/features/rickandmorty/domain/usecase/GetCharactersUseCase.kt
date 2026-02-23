package com.vicpoo.hilt.features.rickandmorty.domain.usecase

import com.vicpoo.hilt.features.rickandmorty.domain.entities.Character
import com.vicpoo.hilt.features.rickandmorty.domain.repositories.CharacterRepository
import javax.inject.Inject

class GetCharactersUseCase @Inject constructor(
    private val repository: CharacterRepository
) {

    suspend operator fun invoke(page: Int = 1): Result<List<Character>> {
        return try {
            val characters = repository.getCharacters(page)

            val filteredCharacters = characters.filter { it.name.isNotBlank() }

            if (filteredCharacters.isEmpty()) {
                Result.failure(Exception("No se encontraron personajes válidos"))
            } else {
                Result.success(filteredCharacters)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}