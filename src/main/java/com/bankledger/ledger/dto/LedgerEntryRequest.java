package com.bankledger.ledger.dto;

import com.bankledger.ledger.entity.LedgerType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class LedgerEntryRequest {

    @NotBlank(message = "Account id is required")
    @Size(min = 24, max = 24, message = "Invalid account id account")
    private String accountId;

    @NotBlank(message = "Transaction id is required")
    @Size(min = 24, max = 24, message = "Invalid transaction id account")
    private String transactionId;

    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be positive")
    private BigDecimal amount;

    @NotNull(message = "Ledger type is required")
    private LedgerType type;

}
