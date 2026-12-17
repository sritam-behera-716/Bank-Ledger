package com.bankledger.otp.entity;

import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Data
@Document(collection = "otps")
public class Otp {
    @Id
    private String id;
    @Indexed(unique = true)
    private String email;
    private String otpHash;
    @Indexed(expireAfter = "0s")
    private Instant expiredAt;
    @CreatedDate
    private Instant createdAt;
}
