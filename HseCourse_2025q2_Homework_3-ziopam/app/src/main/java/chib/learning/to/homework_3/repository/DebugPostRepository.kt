package chib.learning.to.homework_3.repository

import chib.learning.to.homework_3.room.PostEntity
import javax.inject.Inject

class DebugPostRepository @Inject constructor() : IRepository {
    private val posts = mutableListOf(
        PostEntity(1, 1, "Debug Post 1", "This is a debug post body 1"),
        PostEntity(2, 1, "Debug Post 2", "This is a debug post body 2")
    )

    override suspend fun getAllPosts(): Result<List<PostEntity>> {
        return Result.success(posts)
    }

    override suspend fun deletePostById(postId: Int): Result<Unit> {
        return try {
            posts.removeIf { it.id == postId }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}