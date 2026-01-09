package com.kabi.auth_msc.controller;

import com.kabi.auth_msc.service.jwt.RefreshTokenService;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
public class RefreshTokenController {
    private final RefreshTokenService refreshTokenService;

    RefreshTokenController(RefreshTokenService refreshTokenService) {
        this.refreshTokenService = refreshTokenService;
    }

    @PostMapping("/refresh")
    public ResponseEntity<Map<String, String>> refresh(HttpServletRequest request)
            throws Exception {
        Map<String, String> token =
                Map.of("token", refreshTokenService.generateAccessToken(request));
        return ResponseEntity.ok().body(token);
    }
}
