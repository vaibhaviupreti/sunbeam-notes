package com.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.backend.dtos.LoginRequestDTO;
import com.backend.dtos.LoginResponseDTO;
import com.backend.security.JwtUtils;
import com.backend.security.UserPrincipal;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;

    @PostMapping("/signin")
    public ResponseEntity<LoginResponseDTO> signin(
            @RequestBody LoginRequestDTO request) {

        // 1. Ask Spring Security to authenticate
        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getPhone(),
                                request.getPassword()
                        )
                );

        // 2. Get authenticated user
        UserPrincipal principal = (UserPrincipal) authentication.getPrincipal();

        // 3. Generate JWT
        String token = jwtUtils.generateToken(principal);

        // 4. Return token + role
        return ResponseEntity.ok(
                new LoginResponseDTO(token, principal.getUserRole())
        );
    }
}
