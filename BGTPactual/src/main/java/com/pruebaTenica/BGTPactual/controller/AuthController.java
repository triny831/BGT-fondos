package com.pruebaTenica.BGTPactual.controller;

import com.pruebaTenica.BGTPactual.dto.LoginRequest;
import com.pruebaTenica.BGTPactual.dto.TokenResponse;
import com.pruebaTenica.BGTPactual.security.JwtUtil;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtUtil jwtUtil;

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public TokenResponse login(@RequestBody LoginRequest request) {

        String token = jwtUtil.generateToken(request.getUsername());

        return new TokenResponse(token);
    }
}
