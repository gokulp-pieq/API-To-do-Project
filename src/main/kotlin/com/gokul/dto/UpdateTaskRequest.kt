package com.gokul.dto

import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.constraints.NotBlank

data class UpdateTaskRequest(
    @get:NotBlank(message = "Task title cannot be empty")
    @JsonProperty("title") val title: String,

    @get:NotBlank(message = "Task description cannot be empty")
    @JsonProperty("description") val description: String,

    @JsonProperty("status") val status: Boolean
)
