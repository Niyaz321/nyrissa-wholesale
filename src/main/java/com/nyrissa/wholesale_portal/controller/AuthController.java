package com.nyrissa.wholesale_portal.controller;

import com.nyrissa.wholesale_portal.dto.LoginRequest;
import com.nyrissa.wholesale_portal.dto.RegisterRequest;
import com.nyrissa.wholesale_portal.dto.UserResponse;
import com.nyrissa.wholesale_portal.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private AuthService authservice;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest register){

        try{
            UserResponse response = authservice.register(register);
            return ResponseEntity.ok(response);
        }catch (RuntimeException e){
            return ResponseEntity.badRequest().body(e.getMessage());


        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request){
        try {
            UserResponse response = authservice.login(request);
            return ResponseEntity.ok(response);
        }catch (RuntimeException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }
}
