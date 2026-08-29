package org.example.jwtauthapi.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class ApiErrorResponse {
    private boolean success;
    private int status;
    private String error;
    private String message;
    private Object details;
    private String path;
    private String correlationId;
    private LocalDateTime timestamp;
}
