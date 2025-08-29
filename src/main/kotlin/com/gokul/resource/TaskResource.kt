package com.gokul.resource

import com.gokul.model.Task
import com.gokul.service.TaskService
import jakarta.ws.rs.*
import jakarta.ws.rs.core.MediaType
import jakarta.ws.rs.core.Response
import java.util.UUID

@Path("/tasks")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
class TaskResource(private val taskService: TaskService) {

    @POST
    fun createTask(task: Task): Response {
        // later delegate to TaskService for validation + DB save
        return Response.ok(task).build()
    }

    @GET
    @Path("/{empId}")
    fun getTasksByUser(@PathParam("empId") empId: UUID): Response {
        // later fetch tasks for this empId
        val tasks = listOf<Task>()
        return Response.ok(tasks).build()
    }

    @PUT
    @Path("/{taskId}")
    fun updateTask(@PathParam("taskId") taskId: Int, task: Task): Response {
        // later update existing task
        return Response.ok(mapOf("message" to "Task updated", "taskId" to taskId)).build()
    }

    @DELETE
    @Path("/{taskId}")
    fun deleteTask(@PathParam("taskId") taskId: Int): Response {
        // later remove task
        return Response.ok(mapOf("message" to "Task deleted", "taskId" to taskId)).build()
    }
}
