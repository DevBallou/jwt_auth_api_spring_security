package org.example.jwtauthapi.mappers;

import org.example.jwtauthapi.dao.entities.User;
import org.example.jwtauthapi.dtos.responses.UserResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse toDto(User user);
    List<UserResponse> toDtoList(List<User> users);
}
