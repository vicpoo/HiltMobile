//JsonPlaceHolderApi.kt
package com.vicpoo.hilt.features.jsonplaceholder.data.datasources.remote.api

import com.vicpoo.hilt.features.jsonplaceholder.data.datasources.remote.models.PostsDto

import retrofit2.http.GET
import retrofit2.http.POST

interface JsonPlaceHolderApi {
    @GET("posts")
    suspend fun getPosts(): List<PostsDto>
}