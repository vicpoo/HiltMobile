//PostsRepositoryImpl.kt
package com.vicpoo.hilt.features.jsonplaceholder.data.repositories

import javax.inject.Inject
import android.util.Log
import com.vicpoo.hilt.features.jsonplaceholder.data.datasources.remote.mapper.toDomain
import com.vicpoo.hilt.features.jsonplaceholder.data.datasources.remote.api.JsonPlaceHolderApi
import com.vicpoo.hilt.features.jsonplaceholder.domain.entities.Posts
import com.vicpoo.hilt.features.jsonplaceholder.domain.repositories.PostsRepository

class PostsRepositoryImpl @Inject constructor(
    private val api: JsonPlaceHolderApi
) : PostsRepository {

    override suspend fun getPosts(): List<Posts> {
        val response = api.getPosts()
        Log.d("JsonPlaceHolder",response.toString())
        return response.map { it.toDomain() }
    }
}