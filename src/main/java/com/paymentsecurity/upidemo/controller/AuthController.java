package com.paymentsecurity.upidemo.controller;

import com.paymentsecurity.upidemo.model.entity.UserEntity;
import com.paymentsecurity.upidemo.repository.UserRepository;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.juli.logging.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.Console;
import java.io.IOException;
import java.util.List;

import com.paymentsecurity.upidemo.model.dto.LoginRequest;
import com.paymentsecurity.upidemo.model.dto.LoginResponse;
import com.paymentsecurity.upidemo.model.dto.SignUpRequest;
import com.paymentsecurity.upidemo.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignUpRequest request) {
        System.out.println("Request SIGNUP");
        authService.signup(request);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request
    ) {
        return ResponseEntity.ok(authService.login(request));
    }
}

