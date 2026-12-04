package com.example.SpringSecurity;

import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.containers.MySQLContainer;


@org.springframework.boot.test.context.TestConfiguration

public class TestConfiguration {

   /* @Bean
    @ServiceConnection
    MySQLContainer<?> mySQLContainer() {

        return new MySQLContainer<>("mysql:8.0.46")
                .withDatabaseName("testdb")
                .withUsername("testuser")
                .withPassword("testpwd");
    }*/



        static MySQLContainer<?> MYSQL =
                new MySQLContainer<>("mysql:8.0.46")
                        .withReuse(true);

        static {
            MYSQL.start();
        }

        @Bean
        @ServiceConnection
        MySQLContainer<?> mySQLContainer() {
            return MYSQL;
        }

}
