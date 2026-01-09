package com.kabi.auth_msc.service;

import com.kabi.auth_msc.repository.RefreshTokenRepository;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.transaction.Transactional;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Optional;

@Service
public class LogoutService {
    public final RefreshTokenRepository refreshTokenRepository;

    LogoutService(RefreshTokenRepository refreshTokenRepository) {
        this.refreshTokenRepository = refreshTokenRepository;
    }

    @Transactional
    public void logout(
            HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
        Optional<String> refreshToken =
                Optional.ofNullable(httpServletRequest.getCookies()).stream()
                        .flatMap(Arrays::stream)
                        .filter(cookie -> "rf_token".equals(cookie.getName()))
                        .map(Cookie::getValue)
                        .findFirst();
        refreshToken.ifPresent(refreshTokenRepository::deleteByRefreshToken);

        ResponseCookie deleteCookie =
                ResponseCookie.from("rf_token", "")
                        .httpOnly(true)
                        .secure(true)
                        .path("/api/v1/auth/refresh")
                        .maxAge(0)
                        .build();
        httpServletResponse.setHeader(HttpHeaders.SET_COOKIE, deleteCookie.toString());
        return;
    }
}
