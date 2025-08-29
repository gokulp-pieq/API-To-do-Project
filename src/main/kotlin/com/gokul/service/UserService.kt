package com.gokul.service

import com.gokul.dao.UserDAO
import com.gokul.dto.CreateUserRequest
import com.gokul.dto.LogInRequest
import com.gokul.model.User
import jakarta.ws.rs.BadRequestException
import java.util.UUID

class UserService(
    private val userDao: UserDAO
) {

    fun registerUser(request: CreateUserRequest): User {
        // check if email already exists
        val existing = userDao.findByEmail(request.email)
        if (existing != null) {
            throw BadRequestException("Email ${request.email} is already registered")
        }

        val user = User(
            firstName = request.firstName,
            lastName = request.lastName,
            email = request.email,
            password = request.password
        )
        userDao.insertUser(user)
        return user
    }

    fun login(request: LogInRequest): User {
        val user = userDao.findByEmail(request.email)
            ?: throw BadRequestException("Invalid email or password")

        // verify password
        if (request.password!=user.password) {
            throw BadRequestException("Invalid email or password")
        }
        return user
    }

    fun getAllUsers(): List<User> {
        return userDao.getAll()
    }

    fun getUserById(empId: UUID): User {
        return userDao.findById(empId) ?: throw BadRequestException("User with id $empId not found")
    }

    fun deleteUser(empId: UUID) {
        val result = userDao.deleteUser(empId)
        if (result == 0) {
            throw BadRequestException("Failed to delete user. User id not found")
        }
    }
}
