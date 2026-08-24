package org.example.jwtauthapi.common.exception;

public class RegistrationExceptions extends RuntimeException{

    public RegistrationExceptions(String message){
        super(message);
    }

    public RegistrationExceptions(String message, Throwable cause){
        super(message, cause);
    }
}
