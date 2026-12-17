package com.bankledger.transaction.service;

import com.bankledger.common.dto.ServiceResult;
import com.bankledger.ledger.dto.LedgerEntryRequest;
import com.bankledger.account.service.AccountService;
import com.bankledger.transaction.dto.InitialFundTransactionRequest;
import com.bankledger.transaction.dto.MoneyTransactionRequest;
import com.bankledger.transaction.dto.TransactionResponse;
import com.bankledger.account.entity.Account;
import com.bankledger.ledger.entity.LedgerType;
import com.bankledger.transaction.entity.Transaction;
import com.bankledger.transaction.entity.TransactionStatus;
import com.bankledger.common.exception.ResourceConflictException;
import com.bankledger.common.exception.ResourceNotFoundException;
import com.bankledger.common.exception.TransactionException;
import com.bankledger.ledger.service.LedgerService;
import com.bankledger.transaction.mapper.TransactionMapper;
import com.bankledger.transaction.repository.TransactionRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class TransactionService {
    private final AccountService accountService;
    private final LedgerService ledgerService;
    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;

    @Transactional
    public ServiceResult<TransactionResponse> createInitialFundTransaction(InitialFundTransactionRequest request) {
        if (accountService.accountExistsByIDAndStatusActive(request.getToAccount())) {
            throw new ResourceNotFoundException("Receiver account not found");
        }

        ServiceResult<TransactionResponse> result = isExistingTransaction(request.getIdempotencyKey());
        if (result != null) {
            return result;
        }

        Account systemAccount = accountService.findSystemAccount();

        Transaction transaction = transactionMapper.toEntity(request);
        transaction.setFromAccount(systemAccount.getId());

        transactionRepository.save(transaction);
        saveLedgerEntry(transaction, systemAccount.getId(), request.getToAccount(), request.getAmount());

        transaction.setStatus(TransactionStatus.COMPLETED);
        transactionRepository.save(transaction);

        return new ServiceResult<>("Initial fund transaction completed successfully", transactionMapper.toResponse(transaction));
    }

    @Transactional
    public ServiceResult<TransactionResponse> createTransaction(String email, @Valid MoneyTransactionRequest request) {
        if (request.getFromAccount().equals(request.getToAccount())) {
            throw new ResourceConflictException("Sender and receiver bank account can not be same");
        }

        if (accountService.accountExistsByIDAndStatusActive(request.getFromAccount())) {
            throw new ResourceNotFoundException("Your account not found");
        }

        if (accountService.accountExistsByIDAndStatusActive(request.getToAccount())) {
            throw new ResourceNotFoundException("Receiver account not found");
        }

        ServiceResult<TransactionResponse> result = isExistingTransaction(request.getIdempotencyKey());
        if (result != null) {
            return result;
        }

        BigDecimal balance = accountService.getBalance(email, request.getFromAccount());
        if (balance.compareTo(request.getAmount()) < 0) {
            throw new TransactionException("Insufficient balance");
        }

        Transaction transaction = transactionMapper.toEntity(request);
        transaction.setFromAccount(request.getFromAccount());

        transactionRepository.save(transaction);
        saveLedgerEntry(transaction, request.getFromAccount(), request.getToAccount(), request.getAmount());

        transaction.setStatus(TransactionStatus.COMPLETED);
        transactionRepository.save(transaction);

        return new ServiceResult<>("Money transaction completed successfully", transactionMapper.toResponse(transaction));
    }

    protected void saveLedgerEntry(Transaction transaction, String fromAccount, String toAccount, BigDecimal amount) {
        LedgerEntryRequest debitLedgerEntryRequest = new LedgerEntryRequest(fromAccount, transaction.getId(), amount, LedgerType.DEBIT);
        ledgerService.createLedgerEntry(debitLedgerEntryRequest);

        LedgerEntryRequest creditLedgerEntryRequest = new LedgerEntryRequest(toAccount, transaction.getId(), amount, LedgerType.CREDIT);
        ledgerService.createLedgerEntry(creditLedgerEntryRequest);
    }

    private ServiceResult<TransactionResponse> isExistingTransaction(String idempotencyKey) {
        Transaction existingTransaction = isIdempotencyKeyExist(idempotencyKey);
        if (existingTransaction != null) {
            switch (existingTransaction.getStatus()) {
                case COMPLETED -> {
                    return new ServiceResult<>("Transaction already processed", transactionMapper.toResponse(existingTransaction));
                }
                case PENDING -> {
                    return new ServiceResult<>("Transaction is still processing", transactionMapper.toResponse(existingTransaction));
                }
                case FAILED -> {
                    return new ServiceResult<>("Transaction processing failed, please retry", transactionMapper.toResponse(existingTransaction));
                }
                case REVERSED -> {
                    return new ServiceResult<>("Transaction was reversed, please retry", transactionMapper.toResponse(existingTransaction));
                }
            }
        }
        return null;
    }

    private Transaction isIdempotencyKeyExist(String idempotencyKey) {
        return transactionRepository.findTransactionByIdempotencyKey(idempotencyKey);
    }
}
