package org.example.jwtauthapi.dtos.responses;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;

public record CustomerResponse(
        @JsonProperty("access_token")  String accessToken,
        @JsonProperty("refresh_token") String refreshToken,
        @JsonProperty("token_type")    String tokenType,
        @JsonProperty("expires_in")    long   expiresIn
) {

    /** Convenience factory — always sets {@code token_type} to {@code "Bearer"}. */
    public static CustomerResponse bearer(String accessToken,
                                      String refreshToken,
                                      long expiresInMs) {
        return new CustomerResponse(
                accessToken,
                refreshToken,
                "Bearer",
                expiresInMs / 1000L   // ms → seconds
        );
    }
}