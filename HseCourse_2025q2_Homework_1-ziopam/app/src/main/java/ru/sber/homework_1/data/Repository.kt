package ru.sber.homework_1.data

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import ru.sber.homework_1.models.data.User
import ru.sber.homework_1.models.data.UserDetails
import kotlin.random.Random

object Repository {

    suspend fun provideUser(): User {
        delay(1_000L)

        val randomResult = Random.nextInt(from = 0, until = 2)

        if (randomResult == 0) {
            return User(
                id = "1",
                name = "Иван",
                status = User.Status.Active
            )
        } else {
            throw RuntimeException()
        }
    }

    suspend fun provideUsersDetails(): List<UserDetails> {
        delay(2_000L)
        return listOf(
            UserDetails(
                userId = "1",
                data = "Иван это пользователь с id = 1"
            ),
            UserDetails(
                userId = "2",
                data = "Петр это пользователь с id = 2"
            )
        )
    }

    fun provideUserByFlow(): Flow<User> = flow {
        delay(1_000L)

        val randomResult = Random.nextInt(from = 0, until = 2)

        if (randomResult == 0) {
            emit(
                User(
                    id = "1",
                    name = "Иван",
                    status = User.Status.Active
                )
            )
        } else {
            throw RuntimeException()
        }
    }

    fun provideUsersDetailsByFlow(): Flow<List<UserDetails>> = flow {
        delay(2_000L)
        emit(
            listOf(
                UserDetails(
                    userId = "1",
                    data = "Иван это пользователь с id = 1"
                ),
                UserDetails(
                    userId = "2",
                    data = "Петр это пользователь с id = 2"
                )
            )
        )
    }

}