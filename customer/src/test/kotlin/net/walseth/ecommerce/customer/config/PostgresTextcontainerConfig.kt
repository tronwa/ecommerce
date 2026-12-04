package net.walseth.ecommerce.customer.config

import org.springframework.boot.test.context.TestConfiguration
import org.springframework.boot.testcontainers.service.connection.ServiceConnection
import org.springframework.context.annotation.Bean
import org.testcontainers.postgresql.PostgreSQLContainer
import org.testcontainers.utility.DockerImageName

@TestConfiguration
class PostgresTextcontainerConfig {

    @Bean
    @ServiceConnection
    fun pgDatabase(): PostgreSQLContainer =
        PostgreSQLContainer(DockerImageName.parse("postgres:latest"))
            .withDatabaseName("test")


}