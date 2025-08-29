package com.gokul.dto

import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.constraints.NotBlank

data class LogInRequest(

    @get:NotBlank
    @JsonProperty("email") val email: String,

    @get:NotBlank
    @JsonProperty("password") val password: String
)
