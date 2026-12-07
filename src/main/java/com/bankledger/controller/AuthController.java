package com.bankledger.controller;

import com.bankledger.dto.api.ApiResponse;
import com.bankledger.dto.otp.OtpRequest;
import com.bankledger.dto.user.LoginRequest;
import com.bankledger.dto.user.RegisterRequest;
import com.bankledger.dto.user.UserResponse;
import com.bankledger.exception.InvalidCredentialsException;
import com.bankledger.service.CookieService;
import com.bankledger.service.UserService;
import com.bankledger.utils.JwtUtil;
import com.bankledger.utils.ResponseUtil;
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
    private final JwtUtil jwtUtil;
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