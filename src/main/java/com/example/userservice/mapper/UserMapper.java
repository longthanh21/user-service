package com.example.userservice.mapper;

import com.example.userservice.dto.request.UserRequest;
import com.example.userservice.dto.response.UserByAccountIdResponse;
import com.example.userservice.dto.response.UserResponse;
import com.example.userservice.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "accountId", source = "accountId")
    UserResponse toResponse(User entity);

    @Mapping(target = "fullName", source = "fullName")
    UserByAccountIdResponse toUserByAccountIdResponse(User entity);

    User toEntity(UserRequest request);

    List<UserResponse> toResponseList(List<User> entities);
}
