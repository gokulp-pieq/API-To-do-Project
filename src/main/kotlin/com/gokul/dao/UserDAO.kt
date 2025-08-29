package com.gokul.dao

import com.gokul.model.User
import org.jdbi.v3.sqlobject.customizer.Bind
import org.jdbi.v3.sqlobject.customizer.BindBean
import org.jdbi.v3.sqlobject.statement.SqlQuery
import org.jdbi.v3.sqlobject.statement.SqlUpdate
import java.util.UUID

interface UserDAO {
    // Get all users
    @SqlQuery(
        """
        SELECT emp_id, first_name, last_name, email, password
        FROM users
        """
    )
    fun getAll(): List<User>

    // Get a user by ID
    @SqlQuery(
        """
        SELECT emp_id, first_name, last_name, email, password
        FROM users
        WHERE emp_id = :empId
        """
    )
    fun findById(@Bind("empId") empId: UUID): User?

    // Get a user by EmailID
    @SqlQuery(
        """
        SELECT emp_id, first_name, last_name, email, password
        FROM users
        WHERE email = :email
        """
    )
    fun findByEmail(@Bind("email") email: String): User?

    // Insert a new user
    @SqlUpdate(
        """
        INSERT INTO users (emp_id, first_name, last_name, email, password) 
        VALUES (:empId, :firstName, :lastName, :email, :password)
        """
    )
    fun insertUser(@BindBean user: User): Int   // returns number of rows inserted

    // Delete user by ID
    @SqlUpdate("DELETE FROM users WHERE emp_id = :empId")
    fun deleteUser(@Bind("empId") empId: UUID): Int   // returns number of rows deleted
}