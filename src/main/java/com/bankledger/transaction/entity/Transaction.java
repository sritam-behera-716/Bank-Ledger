package com.bankledger.transaction.entity;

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
@Document(collection = "transactions")
@CompoundIndex(name = "fromAccount_idempotencyKey_unique", def = "{'fromAccount': 1, 'idempotencyKey': 1}", unique = true)
public class Transaction extends BaseEntity {
    @Id
    private String id;
    private String fromAccount;
    private String toAccount;
    private BigDecimal amount;
    @Indexed(unique = true)
    private String idempotencyKey;
    private TransactionStatus status = TransactionStatus.PENDING;
}

