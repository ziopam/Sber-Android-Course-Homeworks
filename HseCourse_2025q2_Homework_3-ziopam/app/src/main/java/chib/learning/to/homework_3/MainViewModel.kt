package chib.learning.to.homework_3

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import chib.learning.to.homework_3.repository.IRepository
import chib.learning.to.homework_3.room.PostEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor (
    private val repository: IRepository
) : ViewModel(){

    private val _posts = mutableStateOf<List<PostEntity>>(emptyList())
    val posts: State<List<PostEntity>> = _posts

    private val isLoading = mutableStateOf(false)
    val loading: State<Boolean> = isLoading

    private val error = mutableStateOf<String?>(null)
    val errorMessage: State<String?> = error

     fun loadPosts(){
        isLoading.value = true
        error.value = null

        viewModelScope.launch(Dispatchers.IO){
            val result = repository.getAllPosts()

            result.onSuccess { postList ->
                _posts.value = postList
                error.value = null
            }.onFailure { exception ->
                error.value = exception.message
            }

            isLoading.value = false
        }
    }

    fun deletePost(post: PostEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deletePostById(post.id)
            _posts.value = _posts.value.filter { it.id != post.id }
        }
    }
}