package com.nyrissa.wholesale_portal.service;

import com.nyrissa.wholesale_portal.dto.LoginRequest;
import com.nyrissa.wholesale_portal.dto.RegisterRequest;
import com.nyrissa.wholesale_portal.dto.UserResponse;
import com.nyrissa.wholesale_portal.entity.User;
import com.nyrissa.wholesale_portal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;

    // 1. Register Logic Check
    public UserResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered!");
        }
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setPassword(request.getPassword());
        user.setRole("CUSTOMER");

        User savedUser = userRepository.save(user);

        return new UserResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getPhone(),
                savedUser.getRole()
        );
    }

    // 2. Login Logic check
    public UserResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow(() -> new RuntimeException("User not found with this email !"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("invalid Password");

        }

        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getPhone(),
                user.getEmail(),
                user.getRole()
        );
    }


}
