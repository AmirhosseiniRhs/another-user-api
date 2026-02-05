package com.example.anotheruserapi.mapper;

import com.example.anotheruserapi.domain.User;
import com.example.anotheruserapi.dto.CreateUserRequest;
import com.example.anotheruserapi.dto.UpdateUserRequest;
import com.example.anotheruserapi.dto.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;


@Mapper(componentModel = "spring")
public interface UserMapper {

    User toEntity(CreateUserRequest request);

    UserResponse toResponse(User user);
    void updateUser(UpdateUserRequest request, @MappingTarget User user);
}
