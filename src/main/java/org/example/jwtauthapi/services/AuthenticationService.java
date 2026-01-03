package org.example.jwtauthapi.services;

import lombok.AllArgsConstructor;
import org.example.jwtauthapi.dao.entities.Customer;
import org.example.jwtauthapi.dao.repositories.CustomerRepository;
import org.example.jwtauthapi.dtos.LoginUserDto;
import org.example.jwtauthapi.dtos.RegisterUserDto;
import org.example.jwtauthapi.dtos.responses.CustomUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service @AllArgsConstructor
public class AuthenticationService {
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private AuthenticationManager authenticationManager;

    public CustomUser signup(RegisterUserDto input) {
        Customer customer = Customer.builder()
                .email(input.getEmail())
                .password(
                        passwordEncoder.encode(input.getPassword()))
                .fullName(input.getFullName())
                .build();
        customer = customerRepository.save(customer);
        return CustomUser.builder().customer(customer).build();
    }
    public CustomUser authenticate(LoginUserDto input) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        input.getEmail(),
                        input.getPassword()
                )
        );
        Customer customer =  customerRepository.findByEmail(
                input.getEmail()).orElseThrow();
        return CustomUser.builder().customer(customer).build();
    }
}
