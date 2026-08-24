package org.example.jwtauthapi.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.jwtauthapi.common.dto.ApiResponse;
import org.example.jwtauthapi.dtos.responses.CustomerResponse;
import org.example.jwtauthapi.dtos.responses.UserResponse;
import org.example.jwtauthapi.security.CustomUserDetails;
import org.example.jwtauthapi.security.PermissionConstants;
import org.example.jwtauthapi.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RequestMapping("/users")
@RestController
@RequiredArgsConstructor
@Tag(name = "Users", description = "Endpoints for user profile and management")
public class UserController {

    private final UserService userService;

    @GetMapping
    @PreAuthorize("hasAuthority('" + PermissionConstants.USER_VIEW_ALL + "')")
    @Operation(summary = "Get all users", description = "Retrieves a list of all registered users. Only accessible by ADMIN/MANAGER.")
    public ResponseEntity<ApiResponse<List<UserResponse>>> allUsers() {
        List<UserResponse> response = userService.allUsers();
        return ResponseEntity.ok(ApiResponse.success(response, "User profile retrieved successfully"));
    }

    @GetMapping("/me")
    @PreAuthorize("hasAuthority('" + PermissionConstants.USER_VIEW_SELF + "')")
    @Operation(summary = "Get current user profile", description = "Retrieves the authenticated user's own profile.")
    public ResponseEntity<ApiResponse<UserResponse>> authenticatedUser(@AuthenticationPrincipal CustomUserDetails currentUser) {
        UserResponse response = userService.findById(currentUser.getCustomer().getId());

        return ResponseEntity.ok(ApiResponse.success(response, "User profile retrieved successfully"));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('" + PermissionConstants.USER_VIEW_ALL + "')")
    @Operation(summary = "Get user by ID", description = "Retrieves a specific user's profile. Only accessible by ADMIN/MANAGER.")
    public ResponseEntity<ApiResponse<UserResponse>> findById(@PathVariable Integer id) {
        UserResponse response = userService.findById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "User retrieved successfully"));
    }
}
