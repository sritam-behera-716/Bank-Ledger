package com.bankledger.user.controller;

import com.bankledger.common.dto.ServiceResult;
import com.bankledger.common.dto.ApiResponse;
import com.bankledger.transaction.dto.InitialFundTransactionRequest;
import com.bankledger.transaction.dto.TransactionResponse;
import com.bankledger.account.entity.Account;
import com.bankledger.account.entity.AccountStatus;
import com.bankledger.account.service.AccountService;
import com.bankledger.transaction.service.TransactionService;
import com.bankledger.common.util.ResponseUtil;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/system")
@RequiredArgsConstructor
public class SystemUserController {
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
