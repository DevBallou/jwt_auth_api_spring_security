package org.example.jwtauthapi.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.example.jwtauthapi.common.dto.ApiResponse;
import org.example.jwtauthapi.dtos.LoginUserDto;
import org.example.jwtauthapi.dtos.RegisterUserDto;
import org.example.jwtauthapi.dtos.responses.CustomerResponse;
import org.example.jwtauthapi.dtos.responses.LoginResponse;
import org.example.jwtauthapi.security.CustomUserDetails;
import org.example.jwtauthapi.services.AuthenticationService;
import org.example.jwtauthapi.services.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/auth")
@RestController
public class AuthenticationController {
    private final JwtService jwtService;
    private final AuthenticationService authenticationService;

    public AuthenticationController(JwtService jwtService, AuthenticationService authenticationService) {
        this.jwtService = jwtService;
        this.authenticationService = authenticationService;
    }

    @PostMapping("/signup")
    @Operation(summary = "Register a new user", description = "Creates a new user account with default role USER.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "User registered successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input or email already exists")
    })
    public ResponseEntity<ApiResponse<CustomerResponse>> register(@RequestBody RegisterUserDto registerUserDto) {
        CustomerResponse response = authenticationService.signup(registerUserDto);
        return ResponseEntity.ok(ApiResponse.success(response, "User registered successfully"));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<CustomerResponse>> authenticate(@RequestBody LoginUserDto loginUserDto) {
        CustomerResponse response = authenticationService.authenticate(loginUserDto);

        return ResponseEntity.ok(ApiResponse.success(response, "Login successful"));
    }
}
