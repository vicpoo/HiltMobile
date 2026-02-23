package com.vicpoo.hilt.features.rickandmorty.data.datasources.remote.mapper

import com.vicpoo.hilt.features.rickandmorty.data.datasources.remote.models.CharacterDto
import com.vicpoo.hilt.features.rickandmorty.domain.entities.Character
import com.vicpoo.hilt.features.rickandmorty.domain.entities.CharacterLocation
import com.vicpoo.hilt.features.rickandmorty.domain.entities.Origin

fun CharacterDto.toDomain(): Character {
    return Character(
        id = this.id,
        name = this.name,
        status = this.status,
        species = this.species,
        type = this.type,
        gender = this.gender,
        origin = Origin(
            name = this.origin.name,
            url = this.origin.url
        ),
        location = CharacterLocation(
            name = this.location.name,
            url = this.location.url
        ),
        image = this.image,
        episode = this.episode,
        url = this.url,
        created = this.created
    )
}