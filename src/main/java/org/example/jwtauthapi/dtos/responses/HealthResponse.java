package org.example.jwtauthapi.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class HealthResponse {
    private String status; // UP or DOWN
    private LocalDateTime timestamp;
    private Map<String, String> components;
}
