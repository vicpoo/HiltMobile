//PostsRepository.kt
package com.vicpoo.hilt.features.jsonplaceholder.domain.repositories

import com.vicpoo.hilt.features.jsonplaceholder.domain.entities.Posts

interface PostsRepository {
    suspend fun getPosts(): List<Posts>
}