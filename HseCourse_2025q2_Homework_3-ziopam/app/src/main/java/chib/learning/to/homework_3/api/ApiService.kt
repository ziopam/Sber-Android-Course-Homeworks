package chib.learning.to.homework_3.api

import chib.learning.to.homework_3.room.PostEntity
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    @GET("posts/")
    suspend fun getPostById(): Response<List<PostEntity>>
}