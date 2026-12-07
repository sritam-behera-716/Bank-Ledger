package com.bankledger.dto.transaction;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class MoneyTransactionRequest {

    @NotBlank(message = "From account is required")
    @Size(min = 24, max = 24, message = "Invalid upcoming account")
    private String fromAccount;

    @NotBlank(message = "To account is required")
    @Size(min = 24, max = 24, message = "Invalid receiver account")
    private String toAccount;

    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be positive")
    private BigDecimal amount;

    @NotBlank(message = "Idempotency key is required")
    @Size(min = 36, max = 36, message = "Incorrect idempotency key")
    private String idempotencyKey;

}
