package org.example.jwtauthapi.common.exception;

import io.jsonwebtoken.JwtException;

public class TokenException extends RuntimeException {

    public TokenException(String message) {
        super(message);
    }

    public TokenException(String message, JwtException ex) {
        super(message, ex);
    }
}
