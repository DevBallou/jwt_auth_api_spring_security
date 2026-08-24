package org.example.jwtauthapi.services;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.jwtauthapi.dao.entities.Customer;
import org.example.jwtauthapi.dao.repositories.CustomerRepository;
import org.example.jwtauthapi.dtos.responses.UserResponse;
import org.example.jwtauthapi.mappers.CustomerMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service @AllArgsConstructor @RequiredArgsConstructor @Slf4j
public class UserService {
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private CustomerMapper customerMapper;

    public UserResponse findById(Integer id) {
        log.info("Fetching user by id: {}", id);
        Customer customer = customerRepository.findById(id)
                .orElseThrow(
                        () -> new ResourceNotFoundException("User with Id: {"+id+"} Not Found.")
                );

        return customerMapper.toDto(customer);
    }

    public List<UserResponse> allUsers() {
        log.info("Fetching all users");
        List<Customer> customers = customerRepository.findAll();
        return customerMapper.toDtoList(customers);
    }
}
