package com.gokul.model

import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.constraints.NotBlank
import java.util.UUID

data class User(
    @JsonProperty("emp_id") val empId: UUID= UUID.randomUUID(),

    @get:JsonProperty("firstName")
    @get:NotBlank(message = "FirstName cannot be empty")
    val firstName: String,

    @get:JsonProperty("lastName")
    @get:NotBlank(message = "LastName cannot be empty")
    val lastName: String,

    @get:JsonProperty("email")
    @get:NotBlank("Email cannot be empty")
    val email: String,

    @get:JsonProperty("password")
    @get:NotBlank("Password cannot be empty")
    val password: String
)