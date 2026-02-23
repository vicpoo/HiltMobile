//PostsMapper.kt
package com.vicpoo.hilt.features.jsonplaceholder.data.datasources.remote.mapper

import com.vicpoo.hilt.features.jsonplaceholder.data.datasources.remote.models.PostsDto
import com.vicpoo.hilt.features.jsonplaceholder.domain.entities.Posts

fun PostsDto.toDomain(): Posts {
    return Posts(
        id = this.id,
        title = this.title,
        body = this.body
    )
}