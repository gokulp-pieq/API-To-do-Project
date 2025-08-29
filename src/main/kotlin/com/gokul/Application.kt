package com.gokul

import com.fasterxml.jackson.databind.SerializationFeature
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule
import com.fasterxml.jackson.module.kotlin.kotlinModule
import com.gokul.dao.TaskDAO
import com.gokul.dao.UserDAO
import com.gokul.resource.TaskResource
import com.gokul.resource.UserResource
import com.gokul.service.TaskService
import com.gokul.service.UserService
import io.dropwizard.core.Application
import io.dropwizard.core.setup.Bootstrap
import io.dropwizard.core.setup.Environment
import io.dropwizard.jdbi3.JdbiFactory
import jakarta.servlet.DispatcherType
import jakarta.servlet.FilterRegistration
import org.jdbi.v3.core.Jdbi
import org.jdbi.v3.core.kotlin.KotlinPlugin
import org.jdbi.v3.sqlobject.SqlObjectPlugin
import java.util.EnumSet

class Application : Application<Configuration>() {
    override fun initialize(bootstrap: Bootstrap<Configuration>) {
        bootstrap.objectMapper.registerModule(kotlinModule())
        bootstrap.objectMapper.registerModule(JavaTimeModule())
        bootstrap.objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
    }

    override fun run(configuration: Configuration, environment: Environment) {
        // Enable CORS
        val cors: FilterRegistration.Dynamic = environment.servlets().addFilter("CORS", org.eclipse.jetty.servlets.CrossOriginFilter::class.java)

        cors.setInitParameter("allowedOrigins", "http://localhost:5173") // React dev server
        cors.setInitParameter("allowedHeaders", "X-Requested-With,Content-Type,Accept,Origin,Authorization")
        cors.setInitParameter("allowedMethods", "OPTIONS,GET,PUT,POST,DELETE,HEAD")
        cors.setInitParameter("allowCredentials", "true")

        cors.addMappingForUrlPatterns(EnumSet.allOf(DispatcherType::class.java), true, "/*")

        // Setup JDBI
        val factory = JdbiFactory()
        val jdbi: Jdbi = factory.build(environment, configuration.database, "postgresql")
        jdbi.installPlugin(SqlObjectPlugin())
        jdbi.installPlugin(KotlinPlugin())


        //Create your DAO class by passing Jdbi into it:
        val userDAO = jdbi.onDemand(UserDAO::class.java)
        val taskDAO = jdbi.onDemand(TaskDAO::class.java)

        val userService = UserService(userDAO)
        val taskService= TaskService(taskDAO)

        // 4. Register EmployeeResource
        environment.jersey().register(UserResource(userService))
        environment.jersey().register(TaskResource(taskService))

    }

}


fun main(args: Array<String>) {
    Application().run(*args)
}
