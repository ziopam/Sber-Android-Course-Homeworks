package chib.learning.to.homework_3.repository

import chib.learning.to.homework_3.room.PostEntity

interface IRepository {
    suspend fun getAllPosts(): Result<List<PostEntity>>
    suspend fun deletePostById(postId: Int): Result<Unit>
}