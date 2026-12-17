package com.bankledger.account.service;

import com.bankledger.account.entity.Account;
import com.bankledger.account.entity.AccountStatus;
import com.bankledger.ledger.entity.Ledger;
import com.bankledger.user.entity.User;
import com.bankledger.common.exception.ResourceNotFoundException;
import com.bankledger.ledger.service.LedgerService;
import com.bankledger.account.repository.AccountRepository;
import com.bankledger.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {
    private final UserService userService;
    private final LedgerService ledgerService;
    private final AccountRepository accountRepository;

    @Transactional
    public Account createAccount(String email) {
        User user = userService.findUserByEmail(email);
        Account account = new Account();
        account.setUserId(user.getId());
        return accountRepository.save(account);
    }

    @Transactional
    public List<Account> getAllAccountsOfUser(String email) {
        User user = userService.findUserByEmail(email);
        return accountRepository.findAllByUserId(user.getId());
    }

    @Transactional
    public BigDecimal getBalance(String email, String accountId) {
        User user = userService.findUserByEmail(email);
        Account account = accountRepository.findById(accountId).orElseThrow(() -> new ResourceNotFoundException(accountNotFoundExceptionMessage(accountId)));
        if (!account.getUserId().equals(user.getId())) {
            throw new ResourceNotFoundException("This account is associated with user");
        }

        BigDecimal accountBalance = ledgerService.getAccountBalance(account.getId());
        return accountBalance == null ? BigDecimal.ZERO : accountBalance;
    }

    @Transactional
    public Account findSystemAccount() {
        User systemUser = userService.findSystemUser();
        return accountRepository.findAccountByUserId(systemUser.getId());
    }

    public boolean accountExistsByIDAndStatusActive(String id) {
        return !accountRepository.existsByIdAndStatus(id, AccountStatus.ACTIVE);
    }

    @Transactional
    public Page<Ledger> getAccountHistory(String email, String accountId, Pageable pageable) {
        User user = userService.findUserByEmail(email);
        Account account = accountRepository.findById(accountId).orElseThrow(() -> new ResourceNotFoundException(accountNotFoundExceptionMessage(accountId)));

        if (!account.getUserId().equals(user.getId())) {
            throw new ResourceNotFoundException("Account not found");
        }

        return ledgerService.getLedgerHistory(accountId, pageable);
    }

    public Account updateAccountStatus(String accountId, AccountStatus status) {
        Account account = accountRepository.findById(accountId).orElseThrow(() -> new ResourceNotFoundException(accountNotFoundExceptionMessage(accountId)));
        account.setStatus(status);
        return accountRepository.save(account);
    }

    private String accountNotFoundExceptionMessage(String accountId) {
        return "Account not found with id " + accountId;
    }
}
