package com.bankledger.ledger.entity;

import com.bankledger.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@Document(collection = "ledgers")
@CompoundIndex(name = "accountId_createAt_index", def = "{'accountId': 1, 'createdAt': 1}")
public class Ledger extends BaseEntity {
    @Id
    private String id;
    @Indexed
    private String accountId;
    private String transactionId;
    private BigDecimal amount;
    private LedgerType type;
}
