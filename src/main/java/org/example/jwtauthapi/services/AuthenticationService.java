package org.example.jwtauthapi.services;

import io.jsonwebtoken.JwtException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.jwtauthapi.common.exception.RegistrationExceptions;
import org.example.jwtauthapi.common.exception.TokenException;
import org.example.jwtauthapi.dao.entities.User;
import org.example.jwtauthapi.dao.entities.Role;
import org.example.jwtauthapi.dao.repositories.UserRepository;
import org.example.jwtauthapi.dtos.LoginUserDto;
import org.example.jwtauthapi.dtos.RegisterUserDto;
import org.example.jwtauthapi.dtos.requests.RefreshRequest;
import org.example.jwtauthapi.dtos.responses.AuthResponse;
import org.example.jwtauthapi.dtos.responses.UserResponse;
import org.example.jwtauthapi.security.UserDetailsServiceImpl;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor @Slf4j
public class AuthenticationService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final UserDetailsServiceImpl userDetailsService;
    private final AuthenticationManager authenticationManager;

    public AuthResponse signup(RegisterUserDto input) {
        log.info("Registering user: {}", input.getEmail());

        //Checking existing email
        String email = input.getEmail().toLowerCase().strip();

        if (userRepository.existsByEmail(email)){
            log.debug("Registration Rejected, Email already Exists: {}", email);
            throw new RegistrationExceptions("Email already Exists: "+email);
        }

        //checking if password and password confirmation are matching
        if (!input.getPassword().equals(input.getPasswordConfirmation())){
            log.debug("Registration Password and Password Confirmation doesn't match for: {}", email);
            throw new RegistrationExceptions("Registration Passwords and Password Confirmation doesn't match for: " +email);
        }

        User user = User.builder()
                .email(input.getEmail())
                .fullName(input.getFullName())
                .password(passwordEncoder.encode(input.getPassword()))
                .phone(input.getPhone())
                .role(Role.User)
                .build();

        userRepository.save(user);
        log.info("New User registered: id:{}, email:{}", user.getId(), email);

        UserDetails userDetails = userDetailsService.loadUserByUsername(email);
        return issueTokens(userDetails);
    }

    public AuthResponse authenticate(LoginUserDto input) {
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
        log.info("User logged in: {}", email);
        return issueTokens(userDetails);
    }

    public AuthResponse refresh(RefreshRequest request) {
        String refreshToken = request.getRefreshToken();
        String email;
        try {
            email = jwtService.extractUsername(refreshToken);
        } catch (JwtException ex) {
            throw new TokenException("Refresh Token is Invalid or Expired!", ex);
        }

        UserDetails userDetails = userDetailsService.loadUserByUsername(email);

        if (!jwtService.isTokenValid(refreshToken, userDetails)) {
            throw new TokenException("Refresh Token is Invalid or Expired!");
        }

        log.debug("Token Refreshed for: {}", email);
        return issueTokens(userDetails);
    }

    private AuthResponse issueTokens(UserDetails userDetails){
        String accessToken = jwtService.generateAccessToken(userDetails);
        String refreshToken = jwtService.generateRefreshToken(userDetails);
        return AuthResponse.bearer(accessToken, refreshToken, jwtService.getJwtExpiration());
    }
}
