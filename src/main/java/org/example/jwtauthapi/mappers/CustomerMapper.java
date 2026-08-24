package org.example.jwtauthapi.mappers;

import org.example.jwtauthapi.dao.entities.Customer;
import org.example.jwtauthapi.dtos.responses.UserResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    UserResponse toDto(Customer customer);
    List<UserResponse> toDtoList(List<Customer> customers);
}
