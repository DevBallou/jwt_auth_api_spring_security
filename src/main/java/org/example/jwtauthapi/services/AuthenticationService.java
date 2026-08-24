package org.example.jwtauthapi.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.jwtauthapi.common.exception.RegistrationExceptions;
import org.example.jwtauthapi.dao.entities.Customer;
import org.example.jwtauthapi.dao.entities.Role;
import org.example.jwtauthapi.dao.repositories.CustomerRepository;
import org.example.jwtauthapi.dtos.LoginUserDto;
import org.example.jwtauthapi.dtos.RegisterUserDto;
import org.example.jwtauthapi.dtos.responses.CustomerResponse;
import org.example.jwtauthapi.mappers.CustomerMapper;
import org.example.jwtauthapi.security.CustomUserDetails;
import org.example.jwtauthapi.security.CustomUserDetailsService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor @Slf4j
public class AuthenticationService {
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;
    private final AuthenticationManager authenticationManager;

    public CustomerResponse signup(RegisterUserDto input) {
        log.info("Registering user: {}", input.getEmail());

        //Checking existing email
        String email = input.getEmail().toLowerCase().strip();

        if (customerRepository.existsByEmail(email)){
            log.debug("Registration Rejected, Email already Exists: {}", email);
            throw new RegistrationExceptions("Email already Exists: "+email);
        }

        //checking if password and password confirmation are matching
        if (!input.getPassword().equals(input.getPasswordConfirmation())){
            log.debug("Registration Password and Password Confirmation doesn't match for: {}", email);
            throw new RegistrationExceptions("Registration Passwords and Password Confirmation doesn't match for: " +email);
        }

        Customer user = Customer.builder()
                .email(input.getEmail())
                .fullName(input.getFullName())
                .password(passwordEncoder.encode(input.getPassword()))
                .phone(input.getPhone())
                .role(Role.CUSTOMER)
                .build();

        customerRepository.save(user);
        log.info("New User registered: id:{}, email:{}", user.getId(), email);

        UserDetails userDetails = userDetailsService.loadUserByUsername(email);
        return issueTokens(userDetails);
    }

    public CustomerResponse authenticate(LoginUserDto input) {
        log.info("Logging in user: {}", input.getEmail());
        String email = input.getEmail().toLowerCase().strip();

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            email,
                            input.getPassword()
                    )
            );
        } catch (AuthenticationException ex) {
            // BadCredentialsException, UsernameNotFoundException, etc.
            log.debug("Login failed for {}: {}", email, ex.getClass().getSimpleName());
            throw new BadCredentialsException("Invalid Credentials!");
        }

        UserDetails userDetails =  userDetailsService.loadUserByUsername(email);
        return issueTokens(userDetails);
    }

    private CustomerResponse issueTokens(UserDetails userDetails){
        String accessToken = jwtService.generateAccessToken(userDetails);
        String refreshToken = jwtService.generateRefreshToken(userDetails);
        return CustomerResponse.bearer(accessToken, refreshToken, jwtService.getJwtExpiration());
    }
}
