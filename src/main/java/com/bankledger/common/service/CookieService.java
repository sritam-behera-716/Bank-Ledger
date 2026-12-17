package com.bankledger.common.service;

import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class CookieService {

    public ResponseCookie createCookie(String token) {
        return ResponseCookie.from("token", token)
                .httpOnly(true)
                .secure(true) // true in production with HTTPS
                .path("/")
                .maxAge(Duration.ofDays(1)) // 1 day
                .sameSite("Lax")
                .build();
    }

    public ResponseCookie deleteCookie() {
        return ResponseCookie.from("token", "")
                .httpOnly(true)
                .secure(true)
                .path("/")
                .maxAge(0)
                .sameSite("Lax")
                .build();
    }
}
