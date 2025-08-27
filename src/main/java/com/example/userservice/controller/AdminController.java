package com.example.userservice.controller;

import com.example.userservice.dto.request.UserRequest;
import com.example.userservice.dto.response.UserResponse;
import com.example.userservice.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;

    @PostMapping("/create-account")
    public ResponseEntity<String> createUser(@RequestBody @Valid UserRequest request, Long accountId) {
        userService.createUser(request);
        return ResponseEntity.ok("Tạo tài khoản thành công.");
    }
}
