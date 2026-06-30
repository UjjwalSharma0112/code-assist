package com.Ujjwal.codeassist.controller;

import com.Ujjwal.codeassist.dto.CreateUserRequest;
import com.Ujjwal.codeassist.dto.UserResponse;
import com.Ujjwal.codeassist.entity.User;
import com.Ujjwal.codeassist.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public UserController(
            UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping
    public UserResponse create(
            @RequestBody CreateUserRequest user) {
        return userService.createUser(user);

    }
}