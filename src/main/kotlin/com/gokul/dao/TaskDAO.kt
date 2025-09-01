package com.gokul.dao

import com.gokul.dto.TaskResponse
import com.gokul.model.Task
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper
import org.jdbi.v3.sqlobject.customizer.Bind
import org.jdbi.v3.sqlobject.customizer.BindBean
import org.jdbi.v3.sqlobject.statement.*
import java.util.*

@RegisterBeanMapper(Task::class)
interface TaskDAO {

    @SqlUpdate(
        "INSERT INTO tasks (emp_id, title, description, status) " +
                "VALUES (:empId, :title, :description, :status)"
    )
    fun insertTask(@BindBean task: Task): Int

    @SqlQuery("SELECT id,emp_id,title,description,status FROM tasks WHERE emp_id = :empId")
    fun findByEmployeeId(@Bind("empId") empId: UUID): List<TaskResponse>

    @SqlQuery("SELECT id,emp_id,title,description,status FROM tasks WHERE id = :id")
    fun findById(@Bind("id") id: Int): TaskResponse?

    @SqlUpdate(
        "UPDATE tasks SET title = :title, description = :description, status = :status " +
                "WHERE id = :id"
    )
    fun updateTask(@Bind("id") id: Int,@BindBean task: TaskResponse): Int

    @SqlUpdate("DELETE FROM tasks WHERE id = :id")
    fun deleteTask(@Bind("id") id: Int): Int
}
