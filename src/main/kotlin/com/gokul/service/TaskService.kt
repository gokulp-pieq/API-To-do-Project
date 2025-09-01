package com.gokul.service

import com.gokul.dao.TaskDAO
import com.gokul.dto.TaskResponse
import com.gokul.dto.UpdateTaskRequest
import com.gokul.model.Task
import jakarta.ws.rs.BadRequestException
import java.util.UUID

class TaskService(
    private val taskDao: TaskDAO
) {

    fun createTask(task: Task): Task {
        // Insert new task
        taskDao.insertTask(task)
        return task
    }

    fun getTasksByEmployee(empId: UUID): List<TaskResponse> {
        val tasks = taskDao.findByEmployeeId(empId)
        return tasks
    }

    fun getTaskById(id: Int): TaskResponse {
        return taskDao.findById(id) ?: throw BadRequestException("Task with id $id not found")
    }

    fun updateTask(id: Int, request: UpdateTaskRequest): TaskResponse {
        val existing = taskDao.findById(id) ?: throw BadRequestException("Task with id $id not found")

        val updatedTask= existing.copy(
            title = request.title,
            description = request.description,
            status = request.status
        )

        val result = taskDao.updateTask(id, updatedTask)
        if (result == 0) {
            throw BadRequestException("Failed to update task with id $id")
        }
        return updatedTask
    }

    fun deleteTask(id: Int) {
        val result = taskDao.deleteTask(id)
        if (result == 0) {
            throw BadRequestException("Failed to delete task. Task id $id not found")
        }
    }
}
