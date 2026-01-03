package org.example.jwtauthapi.services;

import lombok.AllArgsConstructor;
import org.example.jwtauthapi.dao.repositories.CustomerRepository;
import org.example.jwtauthapi.dtos.responses.CustomUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service @AllArgsConstructor
public class UserService {
    @Autowired
    private CustomerRepository customerRepository;

    public List<CustomUser> allUsers() {
        List<CustomUser> users =
                customerRepository.findAll()
                        .stream()
                        .map(customer ->
                                CustomUser.builder()
                                        .customer(customer)
                                        .build())
                        .collect(Collectors.toList());
        return users;
    }
}
