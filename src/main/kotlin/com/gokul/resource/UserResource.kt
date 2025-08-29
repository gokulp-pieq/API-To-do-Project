package com.gokul.resource

import com.gokul.dto.CreateUserRequest
import com.gokul.dto.LogInRequest
import com.gokul.model.User
import com.gokul.service.UserService
import jakarta.ws.rs.Consumes
import jakarta.ws.rs.POST
import jakarta.ws.rs.Path
import jakarta.ws.rs.Produces
import jakarta.ws.rs.core.MediaType
import jakarta.ws.rs.core.Response

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
class UserResource(private val userService: UserService) {

    @POST
    @Path("/signup")
    fun signUp(request: CreateUserRequest): Response {
        val user = userService.registerUser(request)
        return Response.ok(user).build()
    }

    @POST
    @Path("/login")
    fun login(request: LogInRequest): Response {
        val user=userService.login(request)
        return Response.ok(user).build()
    }
}
