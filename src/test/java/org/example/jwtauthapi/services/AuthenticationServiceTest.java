package org.example.jwtauthapi.services;

import org.example.jwtauthapi.dao.entities.User;
import org.example.jwtauthapi.dao.repositories.UserRepository;
import org.example.jwtauthapi.dtos.RegisterUserDto;
import org.example.jwtauthapi.dtos.responses.AuthResponse;
import org.example.jwtauthapi.dtos.responses.UserResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AuthenticationServiceTest {
    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private AuthenticationManager authenticationManager;

    @InjectMocks
    private AuthenticationService authenticationService;

    @Test
    void signup_shouldCreateUserAndReturnUserResponse() {
        // GIVEN
        RegisterUserDto dto = new RegisterUserDto();
        dto.setEmail("test@test.com");
        dto.setPassword("password");
        dto.setFullName("Test User");

        UUID UserId = UUID.randomUUID();

        User savedUser = User.builder()
                .id(UserId)
                .email(dto.getEmail())
                .password("encodedPassword")
                .fullName(dto.getFullName())
                .build();

        when(passwordEncoder.encode(dto.getPassword()))
                .thenReturn("encodedPassword");

        when(userRepository.save(any(User.class)))
                .thenReturn(savedUser);

        // WHEN
        AuthResponse result = authenticationService.signup(dto);

        // THEN
        assertNotNull(result);
        assertNotNull(result.accessToken());
        assertNotNull(result.refreshToken());
        assertEquals("Bearer", result.tokenType());
        assertTrue(result.expiresIn() > 0);

        verify(passwordEncoder).encode("password");
        verify(userRepository).save(any(User.class));
    }
}
