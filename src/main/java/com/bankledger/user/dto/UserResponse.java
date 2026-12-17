package com.bankledger.user.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@Getter
@AllArgsConstructor
public class UserResponse {
    private String id;
    private String name;
    private String email;
    private boolean emailVerified;
    private String role;
    private Instant createdAt;
    private Instant updatedAt;
}
