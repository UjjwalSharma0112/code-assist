package com.Ujjwal.codeassist.service;


import com.Ujjwal.codeassist.dto.CreateUserRequest;
import com.Ujjwal.codeassist.dto.UserResponse;

public interface UserService {
    public UserResponse createUser(CreateUserRequest user);
}
