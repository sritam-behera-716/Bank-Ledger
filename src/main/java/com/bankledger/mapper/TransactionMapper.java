package com.bankledger.mapper;

import com.bankledger.dto.transaction.InitialFundTransactionRequest;
import com.bankledger.dto.transaction.MoneyTransactionRequest;
import com.bankledger.dto.transaction.TransactionResponse;
import com.bankledger.entity.Transaction;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TransactionMapper {
    Transaction toEntity(InitialFundTransactionRequest request);

    Transaction toEntity(MoneyTransactionRequest request);

    TransactionResponse toResponse(Transaction transaction);
}
