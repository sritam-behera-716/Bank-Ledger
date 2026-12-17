package com.bankledger.ledger.entity;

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
@Document(collection = "ledgers")
@CompoundIndex(name = "accountId_createAt_index", def = "{'accountId': 1, 'createdAt': 1}")
public class Ledger {
    @Id
    private String id;
    @Indexed
    private String accountId;
    private String transactionId;
    private BigDecimal amount;
    private LedgerType type;
    @CreatedDate
    private Instant createdAt;
    @LastModifiedDate
    private Instant updatedAt;
}
