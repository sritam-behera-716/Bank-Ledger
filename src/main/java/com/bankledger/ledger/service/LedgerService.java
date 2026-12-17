package com.bankledger.ledger.service;

import com.bankledger.ledger.dto.LedgerEntryRequest;
import com.bankledger.ledger.entity.Ledger;
import com.bankledger.ledger.mapper.LedgerMapper;
import com.bankledger.ledger.repository.LedgerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class LedgerService {
    private final LedgerRepository ledgerRepository;
    private final LedgerMapper ledgerMapper;

    public void createLedgerEntry(LedgerEntryRequest request) {
        Ledger ledger = ledgerMapper.toEntity(request);
        ledgerRepository.save(ledger);
    }

    public BigDecimal getAccountBalance(String accountId) {
        return ledgerRepository.calculateBalance(accountId);
    }

    public Page<Ledger> getLedgerHistory(String accountId, Pageable pageable) {
        return ledgerRepository.findLedgerByAccountId(accountId, pageable);
    }
}
