package org.example.jwtauthapi.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.example.jwtauthapi.common.dto.ApiResponse;
import org.example.jwtauthapi.dtos.LoginUserDto;
import org.example.jwtauthapi.dtos.RegisterUserDto;
import org.example.jwtauthapi.dtos.requests.RefreshRequest;
import org.example.jwtauthapi.dtos.responses.AuthResponse;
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
@Tag(name = "Authentication", description = "Endpoints for user registration and login")
public class AuthenticationController {
    private final JwtService jwtService;
    private final AuthenticationService authenticationService;

    public AuthenticationController(JwtService jwtService, AuthenticationService authenticationService) {
        this.jwtService = jwtService;
        this.authenticationService = authenticationService;
    }

    @PostMapping("/register")
    @Operation(summary = "Register a new user", description = "Creates a new user account with default role USER.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "User registered successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input or email already exists")
    })
    public ResponseEntity<ApiResponse<AuthResponse>> register(@RequestBody RegisterUserDto registerUserDto) {
        AuthResponse response = authenticationService.signup(registerUserDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "User registered successfully", HttpStatus.CREATED.value()));
    }

    @PostMapping("/login")
    @Operation(summary = "Authenticate user", description = "Authenticates a user and returns a JWT token.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "User authenticated successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Invalid credentials")
    })
    public ResponseEntity<ApiResponse<AuthResponse>> authenticate(@Valid @RequestBody LoginUserDto loginUserDto) {
        AuthResponse response = authenticationService.authenticate(loginUserDto);

        return ResponseEntity.ok(ApiResponse.success(response, "Login successful"));
    }

    @PostMapping("/refresh")
    @Operation(summary = "Refresh Token", description = "Refreshes Token and return new Access and Refresh Tokens")
    public ResponseEntity<ApiResponse<AuthResponse>> refresh(@RequestBody RefreshRequest request) {
        AuthResponse response = authenticationService.refresh(request);

        return ResponseEntity.ok(ApiResponse.success(response,"Token Refreshed Successfully"));
    }
}
