package com.gokul.service

import com.gokul.dao.TaskDAO
import com.gokul.model.Task
import jakarta.ws.rs.BadRequestException
import java.util.UUID

class TaskService(
    private val taskDao: TaskDAO
) {


    fun getTasksByUser(empId: UUID): List<Task> {
        return taskDao.getTasksByUser(empId)
    }

    fun addTask(task: Task): Task {
        taskDao.insertTask(task)
        return task
    }

    fun deleteTask(userId:UUID, taskId: Int) {
        val result = taskDao.deleteTask(taskId,userId)
        if (result == 0) {
            throw BadRequestException("Task with id $taskId not found")
        }
    }
}
