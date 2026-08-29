package org.example.jwtauthapi.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.jwtauthapi.configs.StripeProperties;
import org.example.jwtauthapi.dtos.responses.HealthResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/health")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Health", description = "Endpoints for monitoring application health")
public class HealthController {
    private final DataSource dataSource;
    private final StripeProperties stripeProperties;

    @GetMapping
    @Operation(summary = "Check application health", description = "verifies connectivity to critical services like the database and payment provider.")
    public ResponseEntity<HealthResponse> checkHealth() {
        Map<String, String> components = new HashMap<>();
        boolean isHealthy = true;

        // 1. Check Database
        try (Connection connection = dataSource.getConnection()) {
            if (connection.isValid(2)) {
                components.put("database", "UP");
            } else {
                components.put("database", "DOWN");
                isHealthy = false;
            }
        } catch (Exception e) {
            log.error("Database health check failed", e);
            components.put("database", "DOWN (Error : " + e.getMessage() + ")");
            isHealthy = false;
        }

        // 2. Check Stripe Readiness (Configuration Check)
        if (stripeProperties.getSecretKey() != null && !stripeProperties.getSecretKey().isBlank()) {
            components.put("stripe", "UP (Configured)");
        } else {
            components.put("stripe", "DOWN (Missing Secret Key)");
            isHealthy = false;
        }

        HealthResponse response = HealthResponse.builder()
                .status(isHealthy ? "UP" : "DOWN")
                .timestamp(LocalDateTime.now())
                .components(components)
                .build();

        if (isHealthy) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(response);
        }
    }
}
