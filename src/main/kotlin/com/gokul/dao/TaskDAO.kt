package com.gokul.dao

import com.gokul.model.Task
import org.jdbi.v3.sqlobject.customizer.Bind
import org.jdbi.v3.sqlobject.customizer.BindBean
import org.jdbi.v3.sqlobject.statement.SqlQuery
import org.jdbi.v3.sqlobject.statement.SqlUpdate
import java.util.UUID

interface TaskDAO {
    // Get all tasks of a specific user (one-to-many)
    @SqlQuery(
        """
        SELECT id, emp_id, title, description, checked 
        FROM tasks 
        WHERE emp_id = :empId
        """
    )
    fun getTasksByUser(@Bind("empId") empId: UUID): List<Task>

    // Get a task by ID
    @SqlQuery(
        """
        SELECT task_id, title, description, status, assigned_to
        FROM tasks
        WHERE task_id = :taskId
        """
    )
    fun findById(@Bind("taskId") taskId: UUID): Task?

    // Insert a new task
    @SqlUpdate(
        """
        INSERT INTO tasks (task_id, title, description, status, assigned_to) 
        VALUES (:taskId, :title, :description, :status, :assignedTo)
        """
    )
    fun insertTask(@BindBean task: Task): Int

    // Delete a task (only if it belongs to the user)
    @SqlUpdate("DELETE FROM tasks WHERE id = :id AND emp_id = :empId")
    fun deleteTask(@Bind("id") id: Int, @Bind("empId") empId: UUID): Int

    // Update a task (only if it belongs to the user)
    @SqlUpdate(
        """
        UPDATE tasks 
        SET title = :title, description = :lastName, checked = :checked 
        WHERE id = :id AND emp_id = :empId
        """
    )
    fun updateTask(@BindBean task: Task, @Bind("id") id: Int): Int
}