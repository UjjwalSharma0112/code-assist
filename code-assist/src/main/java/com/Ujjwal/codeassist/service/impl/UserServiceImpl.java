package com.Ujjwal.codeassist.service.impl;

import com.Ujjwal.codeassist.dto.CreateUserRequest;
import com.Ujjwal.codeassist.dto.UserResponse;
import com.Ujjwal.codeassist.entity.User;
import com.Ujjwal.codeassist.repository.UserRepository;
import com.Ujjwal.codeassist.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository  userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponse createUser(CreateUserRequest req){
        User user = User.builder().email(req.getEmail()).password(passwordEncoder.encode(
                req.getPassword()
        )).build();
        User saved = userRepository.save(user);
        return new UserResponse(saved.getId(), saved.getEmail());
    }
}
