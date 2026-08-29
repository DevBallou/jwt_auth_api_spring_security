package org.example.jwtauthapi.dtos.responses;

import com.fasterxml.jackson.annotation.JsonProperty;

public record AuthResponse(
        @JsonProperty("access_token")  String accessToken,
        @JsonProperty("refresh_token") String refreshToken,
        @JsonProperty("token_type")    String tokenType,
        @JsonProperty("expires_in")    long   expiresIn
) {

    /** Convenience factory — always sets {@code token_type} to {@code "Bearer"}. */
    public static AuthResponse bearer(String accessToken,
                                      String refreshToken,
                                      long expiresInMs) {
        return new AuthResponse(
                accessToken,
                refreshToken,
                "Bearer",
                expiresInMs / 1000L   // ms → seconds
        );
    }
}