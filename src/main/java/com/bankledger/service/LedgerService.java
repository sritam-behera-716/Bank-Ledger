package com.bankledger.service;

import com.bankledger.dto.ledger.LedgerEntryRequest;
import com.bankledger.entity.Ledger;
import com.bankledger.mapper.LedgerMapper;
import com.bankledger.repository.LedgerRepository;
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
