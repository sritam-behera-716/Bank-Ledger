package com.bankledger.ledger.mapper;

import com.bankledger.ledger.dto.LedgerEntryRequest;
import com.bankledger.ledger.entity.Ledger;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LedgerMapper {
    Ledger toEntity(LedgerEntryRequest request);
}
