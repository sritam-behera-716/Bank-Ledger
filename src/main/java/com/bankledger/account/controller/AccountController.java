package com.bankledger.account.controller;

import com.bankledger.common.dto.ApiResponse;
import com.bankledger.account.entity.Account;
import com.bankledger.ledger.entity.Ledger;
import com.bankledger.account.service.AccountService;
import com.bankledger.common.util.ResponseUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/account")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<ApiResponse<Account>> createAccount(@AuthenticationPrincipal UserDetails userDetails) {
        Account account = accountService.createAccount(userDetails.getUsername());
        return ResponseEntity.status(HttpStatus.CREATED).body(ResponseUtil.success("Account created successfully", account));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Account>>> getAllAccountsOfUser(@AuthenticationPrincipal UserDetails userDetails) {
        List<Account> accounts = accountService.getAllAccountsOfUser(userDetails.getUsername());
        return ResponseEntity.status(HttpStatus.OK).body(ResponseUtil.success("Accounts fetched successfully", accounts));
    }

    @GetMapping("/{accountId}/balance")
    public ResponseEntity<ApiResponse<BigDecimal>> getAccountBalance(@AuthenticationPrincipal UserDetails userDetails, @PathVariable String accountId) {
        BigDecimal balance = accountService.getBalance(userDetails.getUsername(), accountId);
        return ResponseEntity.status(HttpStatus.OK).body(ResponseUtil.success("Balance fetched successfully", balance));
    }

    @GetMapping("/{accountId}/ledger")
    public ResponseEntity<ApiResponse<Page<Ledger>>> getLedgerHistory(@AuthenticationPrincipal UserDetails userDetails, @PathVariable String accountId, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        Page<Ledger> accountLedgerHistory = accountService.getAccountHistory(userDetails.getUsername(), accountId, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(ResponseUtil.success("Ledger history fetched successfully", accountLedgerHistory));
    }
}
