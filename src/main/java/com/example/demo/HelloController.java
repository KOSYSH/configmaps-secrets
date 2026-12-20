package com.example.demo;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class HelloController {
    @Value("${app.message:Configuration par défaut}")
    private String message;

    @Value("${app.environment:local}")
    private String environment;

    @Value("${spring.datasource.url:}")
    private String url;

    @Value("${spring.datasource.username:}")
    private String username;

    @Value("${spring.datasource.password:}")
    private String password;

    @GetMapping("/hello")
    Map<String, String> hello() {
        return Map.of("message", message, "environment", environment);
    }

    @GetMapping("/database")
    Map<String, String> database() throws SQLException {
        try (var connection = DriverManager.getConnection(url, username, password);
             var statement = connection.createStatement();
             var result = statement.executeQuery("SELECT DATABASE()")) {
            result.next();
            return Map.of("database", result.getString(1), "status", "connected");
        }
    }
}
