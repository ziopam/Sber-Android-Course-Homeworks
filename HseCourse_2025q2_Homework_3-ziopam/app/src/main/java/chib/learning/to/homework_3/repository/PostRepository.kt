package chib.learning.to.homework_3.repository

import android.content.SharedPreferences
import chib.learning.to.homework_3.api.ApiService
import chib.learning.to.homework_3.room.PostDao
import chib.learning.to.homework_3.room.PostEntity
import javax.inject.Inject

class PostRepository @Inject constructor(
    private val apiService: ApiService,
    private val dao: PostDao,
    private val sharedPreferences: SharedPreferences
) : IRepository {

    companion object {
        private const val KEY_TIME = "LAST_REQUEST_TIME"
        private const val TIMEOUT_MINUTES = 10
    }

    override suspend fun getAllPosts(): Result<List<PostEntity>> {
        val lastRequestTime = sharedPreferences.getLong(KEY_TIME, 0)
        val currentTime = System.currentTimeMillis()

        if (currentTime - lastRequestTime < TIMEOUT_MINUTES * 60 * 1000) {
            val cachedPosts = dao.getAllPosts()
            if (cachedPosts.isNotEmpty()){
                return Result.success(cachedPosts)
            }
        }

        return try {
            val response = apiService.getPostById()
            if (response.isSuccessful) {
                val posts = response.body() ?: emptyList()
                dao.insertPosts(posts)
                sharedPreferences.edit().putLong(KEY_TIME, currentTime).apply()
                Result.success(posts)
            } else {
                Result.failure(Exception("Ошибка при получении данных из Интернета"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deletePostById(postId: Int): Result<Unit> {
        return try {
            dao.deletePostById(postId)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}