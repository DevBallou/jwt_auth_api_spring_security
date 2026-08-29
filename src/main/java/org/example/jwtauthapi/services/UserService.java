package org.example.jwtauthapi.services;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.jwtauthapi.common.exception.RegistrationExceptions;
import org.example.jwtauthapi.dao.entities.User;
import org.example.jwtauthapi.dao.entities.Role;
import org.example.jwtauthapi.dao.repositories.UserRepository;
import org.example.jwtauthapi.dtos.requests.CreateAgentRequest;
import org.example.jwtauthapi.dtos.requests.CreateManagerRequest;
import org.example.jwtauthapi.dtos.responses.AuthResponse;
import org.example.jwtauthapi.dtos.responses.UserResponse;
import org.example.jwtauthapi.mappers.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service @AllArgsConstructor @RequiredArgsConstructor @Slf4j
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private PasswordService passwordService;

    public UserResponse findById(UUID id) {
        log.info("Fetching user by id: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(
                        () -> new ResourceNotFoundException("User with Id: {"+id+"} Not Found.")
                );

        return userMapper.toDto(user);
    }

    public List<UserResponse> allUsers() {
        log.info("Fetching all users");
        List<User> users = userRepository.findAll();
        return userMapper.toDtoList(users);
    }

    @Transactional
    public UserResponse createManager(CreateManagerRequest request) {
        log.info("Creating manager user: {}", request.getEmail());

        String email = request.getEmail().toLowerCase().strip();
        if (userRepository.existsByEmail(email)) {
            log.debug("Manager Creation Rejected, Email already Exists: {}", email);
            throw new RegistrationExceptions("Email already Exists: " + email);
        }

        User user = User.builder()
                .email(email)
                .fullName(request.getFullName())
                .password(passwordService.hashPassword(request.getPassword()))
                .phone(request.getPhone())
                .role(Role.MANAGER)
                .build();

        user = userRepository.save(user);
        log.info("New Manager registered: id:{}, email:{}", user.getId(), email);
        return userMapper.toDto(user);
    }

    @Transactional
    public UserResponse createAgent(CreateAgentRequest request) {
        log.info("Creating agent user: {}", request.getEmail());

        String email = request.getEmail().toLowerCase().strip();
        if (userRepository.existsByEmail(email)) {
            log.debug("Agent Creation Rejected, Email already Exists: {}", email);
            throw new RegistrationExceptions("Email already Exists: " + email);
        }

        User user = User.builder()
                .email(email)
                .fullName(request.getFullName())
                .password(passwordService.hashPassword(request.getPassword()))
                .phone(request.getPhone())
                .role(Role.AGENT)
                .build();

        user = userRepository.save(user);
        log.info("New Agent registered: id:{}, email:{}", user.getId(), email);
        return userMapper.toDto(user);
    }
}
