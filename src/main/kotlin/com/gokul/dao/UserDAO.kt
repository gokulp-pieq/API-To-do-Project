package com.gokul.dao

import com.gokul.model.User
import org.jdbi.v3.sqlobject.customizer.Bind
import org.jdbi.v3.sqlobject.customizer.BindBean
import org.jdbi.v3.sqlobject.statement.SqlQuery
import org.jdbi.v3.sqlobject.statement.SqlUpdate
import java.util.UUID

interface UserDAO {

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
}