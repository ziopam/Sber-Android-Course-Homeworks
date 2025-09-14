package ru.sber.homework_1

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import ru.sber.homework_1.data.Repository
import ru.sber.homework_1.models.presentation.UserDetailsState

class MainViewModel : ViewModel() {

    val userDetailsState: StateFlow<UserDetailsState>
        get() = _userDetailsState.asStateFlow()
    private val _userDetailsState = MutableStateFlow<UserDetailsState>(UserDetailsState.Init)

    fun loadState() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val user = Repository.provideUser()
                val userDetails = Repository.provideUsersDetails()
                _userDetailsState.value = UserDetailsState.Details(
                    details = userDetails.first { it.userId == user.id }.data
                )
            } catch (e: RuntimeException) {
                _userDetailsState.value = UserDetailsState.Failed
            }
        }

    }

    fun loadStateWithFlow() {
        viewModelScope.launch(Dispatchers.IO) {
            val userFlow = Repository.provideUserByFlow()
            val detailsFlow = Repository.provideUsersDetailsByFlow()

            userFlow.combine(detailsFlow) { user, detailsList ->
                val userDetails = detailsList
                    .find { it.userId == user.id }
                    ?.data ?: "А ивана то и нету :("

                UserDetailsState.Details(userDetails)
            }.catch { e ->
                _userDetailsState.value = UserDetailsState.Failed
            }.collect { state ->
                _userDetailsState.value = state
            }
        }
    }

}
