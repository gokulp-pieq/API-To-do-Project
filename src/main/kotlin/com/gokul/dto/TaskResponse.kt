package com.gokul.dto

import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.constraints.NotBlank
import java.util.UUID

data class TaskResponse(
    @JsonProperty("id") val id: Int,
    @JsonProperty("emp_id") val empId: UUID,

    @get:JsonProperty("title")
    @get:NotBlank(message = "Task title cannot be empty")
    val title: String,

    @get:JsonProperty("description")
    @get:NotBlank(message = "Task description cannot be empty")
    val description: String,

    @get:JsonProperty("status")
    val status: Boolean = false
)
