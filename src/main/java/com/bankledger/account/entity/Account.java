package com.bankledger.account.entity;

import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Data
@Document(collection = "accounts")
@CompoundIndex(name = "id_status_unique", def = "{'_id': 1, 'status': 1}", unique = true)
public class Account {
    @Id
    private String id;
    @Indexed
    private String userId;
    private AccountStatus status = AccountStatus.ACTIVE;
    private String currency = "INR";
    @CreatedDate
    private Instant createdAt;
    @LastModifiedDate
    private Instant updatedAt;
}
