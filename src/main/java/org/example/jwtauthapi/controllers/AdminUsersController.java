package org.example.jwtauthapi.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.jwtauthapi.common.dto.ApiResponse;
import org.example.jwtauthapi.dtos.requests.CreateAgentRequest;
import org.example.jwtauthapi.dtos.requests.CreateManagerRequest;
import org.example.jwtauthapi.dtos.responses.UserResponse;
import org.example.jwtauthapi.security.PermissionConstants;
import org.example.jwtauthapi.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/users")
@RequiredArgsConstructor
@Tag(name = "Admin Users", description = "Endpoints for user management by admins")
public class AdminUsersController {

    private final UserService userService;

    @PostMapping("/managers")
    @PreAuthorize("hasAuthority('" + PermissionConstants.USER_CREATE + "') or hasRole('SUPER_ADMIN')")
    @Operation(summary = "Create a manager account", description = "Creates a new user account with role MANAGER.")
    public ResponseEntity<ApiResponse<UserResponse>> create(@Valid @RequestBody CreateManagerRequest request) {
        UserResponse response = userService.createManager(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(response, "Manager created successfully", HttpStatus.CREATED.value()));
    }

    @PostMapping("/agents")
    @PreAuthorize("hasAuthority('" + PermissionConstants.USER_CREATE + "') or hasRole('SUPER_ADMIN')")
    @Operation(summary = "Create an agent account", description = "Creates a new user account with role Agent.")
    public ResponseEntity<ApiResponse<UserResponse>> createAgent(@Valid @RequestBody CreateAgentRequest request) {
        UserResponse response = userService.createAgent(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(response, "Agent created successfully", HttpStatus.CREATED.value()));
    }
}
