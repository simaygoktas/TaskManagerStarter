package edu.yeditepe.acm431.taskmanager.data

/**
 * PROVIDED MODEL – use this class as supplied.
 * 20231602047
 */
data class Task(
    val id: Int,
    val title: String,
    val description: String,
    val isCompleted: Boolean = false
)
