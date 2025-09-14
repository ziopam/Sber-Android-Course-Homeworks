package ru.sber.homework_1.models.presentation

sealed interface UserDetailsState {

    data object Init : UserDetailsState

    data class Details(
        val details: String
    ) : UserDetailsState

    data object Failed : UserDetailsState

}
