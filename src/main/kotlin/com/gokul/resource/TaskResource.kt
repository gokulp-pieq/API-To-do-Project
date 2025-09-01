package com.gokul.resource

import com.gokul.dto.UpdateTaskRequest
import com.gokul.model.Task
import com.gokul.service.TaskService
import jakarta.validation.Valid
import jakarta.ws.rs.*
import jakarta.ws.rs.core.MediaType
import jakarta.ws.rs.core.Response
import java.util.*

@Path("/tasks")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
class TaskResource(
    private val taskService: TaskService
) {
    // ✅ Create a new task
    @POST
    fun createTask(@Valid task: Task): Response {
        val created = taskService.createTask(task)
        return Response.status(Response.Status.CREATED).entity(created).build()
    }

    // ✅ Get all tasks for an employee (Todo.tsx calls this)
    @GET
    @Path("/employee/{empId}")
    fun getTasksByEmployee(@PathParam("empId") empId: String): Response {
        val tasks = taskService.getTasksByEmployee(UUID.fromString(empId))
        return Response.ok(tasks).build()
    }

    // ✅ Get single task by id
    @GET
    @Path("/{id}")
    fun getTaskById(@PathParam("id") id: Int): Response {
        val task = taskService.getTaskById(id)
        return Response.ok(task).build()
    }

    // ✅ Update task (title, description, status)
    @PUT
    @Path("/{id}")
    fun updateTask(@PathParam("id") id: Int, @Valid request: UpdateTaskRequest): Response {
        val updated = taskService.updateTask(id, request)
        return Response.ok(updated).build()
    }

    // ✅ Delete task
    @DELETE
    @Path("/{id}")
    fun deleteTask(@PathParam("id") id: Int): Response {
        taskService.deleteTask(id)
        return Response.noContent().build()
    }
}
