package com.bankledger.transaction.entity;

import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@Document(collection = "transactions")
@CompoundIndex(name = "fromAccount_idempotencyKey_unique", def = "{'fromAccount': 1, 'idempotencyKey': 1}", unique = true)
public class Transaction {
    @Id
    private String id;
    private String fromAccount;
    private String toAccount;
    private BigDecimal amount;
    @Indexed(unique = true)
    private String idempotencyKey;
    private TransactionStatus status = TransactionStatus.PENDING;
    @CreatedDate
    private Instant createdAt;
    @LastModifiedDate
    private Instant updatedAt;
}

