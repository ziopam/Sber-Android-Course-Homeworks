package ru.sber.homework_1.models.data

data class User(
    val id: String,
    val name: String,
    val status: Status
) {

    enum class Status {
        Active, Inactive
    }

}