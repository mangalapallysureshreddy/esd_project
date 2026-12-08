package com.erp.course.controller;

import com.erp.course.dto.GoogleLoginRequest;
import com.erp.course.dto.LoginResponse;
import com.erp.course.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService auth;

    public AuthController(AuthService auth) { this.auth = auth; }

    @PostMapping("/google")
    public LoginResponse google(@Valid @RequestBody GoogleLoginRequest request) {
        return auth.login(request.credential());
    }
}
