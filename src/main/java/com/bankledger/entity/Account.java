package com.bankledger.entity;

import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Data
@Document(collection = "accounts")
public class Account {
    @Id
    private String id;
    private String userId;
    private AccountStatus status = AccountStatus.ACTIVE;
    private String currency = "INR";
    @CreatedDate
    private Instant createdAt;
    @LastModifiedDate
    private Instant updatedAt;
}

