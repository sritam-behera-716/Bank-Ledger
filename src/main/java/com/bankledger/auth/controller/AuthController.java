package com.bankledger.auth.controller;

import com.bankledger.common.dto.ApiResponse;
import com.bankledger.otp.dto.OtpRequest;
import com.bankledger.user.dto.LoginRequest;
import com.bankledger.user.dto.RegisterRequest;
import com.bankledger.user.dto.UserResponse;
import com.bankledger.common.exception.InvalidCredentialsException;
import com.bankledger.common.service.CookieService;
import com.bankledger.user.service.UserService;
import com.bankledger.auth.security.JwtService;
import com.bankledger.common.util.ResponseUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtUtil;
    private final CookieService cookieService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponse>> register(@Valid @RequestBody RegisterRequest request) {
        UserResponse response = userService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ResponseUtil.success("User registered successfully", response));
    }

    @PostMapping("/verify-email")
    public ResponseEntity<ApiResponse<UserResponse>> verifyEmail(@Valid @RequestBody OtpRequest request) {
        UserResponse response = userService.verifyEmail(request);
        return ResponseEntity.status(HttpStatus.OK).body(ResponseUtil.success("Email verified successfully", response));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<Void>> login(@Valid @RequestBody LoginRequest request) {
        if (!userService.existByEmail(request.getEmail())) {
            throw new InvalidCredentialsException("Invalid credentials");
        }

        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        if (userDetails == null) {
            throw new NullPointerException("Failed to fetch user details");
        }

        String token = jwtUtil.generateToken(userDetails.getUsername());
        ResponseCookie cookie = cookieService.createCookie(token);

        return ResponseEntity.status(HttpStatus.OK).header(HttpHeaders.SET_COOKIE, cookie.toString()).body(ResponseUtil.success("User logged-in successfully", null));
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout() {
        ResponseCookie cookie = cookieService.deleteCookie();
        return ResponseEntity.status(HttpStatus.OK).header(HttpHeaders.SET_COOKIE, cookie.toString()).body(ResponseUtil.success("User Logout successfully", null));
    }
}