package com.bankledger.controller;

import com.bankledger.dto.ServiceResult;
import com.bankledger.dto.api.ApiResponse;
import com.bankledger.dto.transaction.MoneyTransactionRequest;
import com.bankledger.dto.transaction.TransactionResponse;
import com.bankledger.service.TransactionService;
import com.bankledger.utils.ResponseUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transaction")
@RequiredArgsConstructor
public class TransactionController {
    private final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<ApiResponse<TransactionResponse>> createTransaction(@AuthenticationPrincipal UserDetails userDetails, @Valid @RequestBody MoneyTransactionRequest request) {
        ServiceResult<TransactionResponse> result = transactionService.createTransaction(userDetails.getUsername(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ResponseUtil.success(result.getMessage(), result.getData()));
    }
}
