package com.bankledger.controller;

import com.bankledger.dto.ServiceResult;
import com.bankledger.dto.api.ApiResponse;
import com.bankledger.dto.transaction.InitialFundTransactionRequest;
import com.bankledger.dto.transaction.TransactionResponse;
import com.bankledger.entity.Account;
import com.bankledger.entity.AccountStatus;
import com.bankledger.service.AccountService;
import com.bankledger.service.TransactionService;
import com.bankledger.utils.ResponseUtil;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/system")
@RequiredArgsConstructor
public class SystemController {
    private final AccountService accountService;
    private final TransactionService transactionService;

    @PostMapping("/transaction")
    public ResponseEntity<ApiResponse<TransactionResponse>> createInitialFundTransaction(@Valid @RequestBody InitialFundTransactionRequest request) {
        ServiceResult<TransactionResponse> result = transactionService.createInitialFundTransaction(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ResponseUtil.success(result.getMessage(), result.getData()));
    }

    @PatchMapping("/account/{accountId}")
    public ResponseEntity<ApiResponse<Account>> updateAccountStatus(@PathVariable String accountId, @RequestParam @NotNull(message = "Status can not be empty") AccountStatus status) {
        Account account = accountService.updateAccountStatus(accountId, status);
        return ResponseEntity.status(HttpStatus.OK).body(ResponseUtil.success("Account is " + status + " successfully", account));
    }
}
