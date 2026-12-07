package com.bankledger.mapper;

import com.bankledger.dto.ledger.LedgerEntryRequest;
import com.bankledger.entity.Ledger;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LedgerMapper {
    Ledger toEntity(LedgerEntryRequest request);
}
