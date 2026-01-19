package org.example.jwtauthapi.services;

import org.example.jwtauthapi.dao.entities.Customer;
import org.example.jwtauthapi.dao.repositories.CustomerRepository;
import org.example.jwtauthapi.dtos.RegisterUserDto;
import org.example.jwtauthapi.dtos.responses.CustomUser;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AuthenticationServiceTest {
    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private AuthenticationManager authenticationManager;

    @InjectMocks
    private AuthenticationService authenticationService;

    @Test
    void signup_shouldCreateCustomerAndReturnCustomUser() {
        // GIVEN
        RegisterUserDto dto = new RegisterUserDto();
        dto.setEmail("test@test.com");
        dto.setPassword("password");
        dto.setFullName("Test User");

        Customer savedCustomer = Customer.builder()
                .id(1)
                .email(dto.getEmail())
                .password("encodedPassword")
                .fullName(dto.getFullName())
                .build();

        when(passwordEncoder.encode(dto.getPassword()))
                .thenReturn("encodedPassword");

        when(customerRepository.save(any(Customer.class)))
                .thenReturn(savedCustomer);

        // WHEN
        CustomUser result = authenticationService.signup(dto);

        // THEN
        assertNotNull(result);
        assertEquals("test@test.com", result.getCustomer().getEmail());

        verify(passwordEncoder).encode("password");
        verify(customerRepository).save(any(Customer.class));
    }
}
