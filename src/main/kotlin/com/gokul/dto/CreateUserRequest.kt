package com.gokul.dto

import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.constraints.NotBlank


data class CreateUserRequest(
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
