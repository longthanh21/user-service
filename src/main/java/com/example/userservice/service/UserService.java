package com.example.userservice.service;

import com.example.userservice.dto.request.UserRequest;
import com.example.userservice.dto.response.UserByAccountIdResponse;
import com.example.userservice.dto.response.UserResponse;

public interface UserService {

    UserResponse createUser(UserRequest request);
    UserResponse getUser(Long id);
    UserResponse updateUser(Long id, UserRequest request);
    UserByAccountIdResponse getUserByAccountId(Long accountId);
}
