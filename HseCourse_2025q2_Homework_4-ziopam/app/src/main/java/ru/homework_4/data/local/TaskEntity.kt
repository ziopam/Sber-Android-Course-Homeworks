package ru.homework_4.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import ru.homework_4.domain.entity.Task

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true) 
    val id: Int = 0,
    val text: String,
    val isDone: Boolean = false,
    val completedAt: Long? = null
)

// Mappers
fun TaskEntity.toDomain(): Task {
    return Task(
        id = id,
        text = text,
        isDone = isDone,
        completedAt = completedAt
    )
}

fun Task.toEntity(): TaskEntity {
    return TaskEntity(
        id = id,
        text = text,
        isDone = isDone,
        completedAt = completedAt
    )
}
