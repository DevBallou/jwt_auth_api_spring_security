package org.example.jwtauthapi.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import org.example.jwtauthapi.dao.entities.Customer;
import org.example.jwtauthapi.dao.repositories.CustomerRepository;
import org.example.jwtauthapi.dtos.LoginUserDto;
import org.example.jwtauthapi.dtos.RegisterUserDto;
import org.example.jwtauthapi.dtos.responses.LoginResponse;
import org.example.jwtauthapi.services.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class AuthenticationControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    void should_register_user_successfully() throws Exception {
        // GIVEN
        RegisterUserDto dto = new RegisterUserDto();
        dto.setFullName("John Doe");
        dto.setEmail("john.doe@test.com");
        dto.setPassword("password123");

        // WHEN / THEN
        mockMvc.perform(post("/auth/signup")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.customer.email")
                        .value("john.doe@test.com"))
                .andExpect(jsonPath("$.customer.password")
                        .doesNotExist());

        // Vérification DB
        assertTrue(customerRepository
                .findByEmail("john.doe@test.com")
                .isPresent());
    }

    @Test
    void should_login_successfully_and_return_jwt_token() throws Exception {
        // GIVEN - utilisateur existant en DB
        Customer customer = Customer.builder()
                .fullName("John Doe")
                .email("john.doe@test.com")
                .password(passwordEncoder.encode("password123"))
                .build();

        customerRepository.save(customer);

        LoginUserDto loginDto = new LoginUserDto();
        loginDto.setEmail("john.doe@test.com");
        loginDto.setPassword("password123");

        // WHEN / THEN
        mockMvc.perform(post("/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").exists())
                .andExpect(jsonPath("$.expiresIn").isNumber());
    }

    @Autowired
    private JwtService jwtService;

    @Test
    void should_generate_a_valid_jwt_token() throws Exception {
        // GIVEN - utilisateur existant
        Customer customer = Customer.builder()
                .fullName("John Doe")
                .email("john.doe@test.com")
                .password(passwordEncoder.encode("password123"))
                .build();

        customerRepository.save(customer);

        LoginUserDto loginDto = new LoginUserDto();
        loginDto.setEmail("john.doe@test.com");
        loginDto.setPassword("password123");

        // WHEN - appel login
        String response = mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(loginDto)))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        // THEN - extraction du token
        String token = objectMapper
                .readTree(response)
                .get("token")
                .asText();

        // Validation du token
        String username = jwtService.extractUsername(token);

        assertTrue(jwtService.isTokenValid(
                token,
                jwtService.extractUsername(token) != null
                        ? new org.springframework.security.core.userdetails.User(
                        username, "", List.of())
                        : null
        ));

        // Vérification du subject
        org.junit.jupiter.api.Assertions.assertEquals(
                "john.doe@test.com",
                username
        );
    }
}
