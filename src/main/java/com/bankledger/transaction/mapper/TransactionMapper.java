package com.bankledger.transaction.mapper;

import com.bankledger.transaction.dto.InitialFundTransactionRequest;
import com.bankledger.transaction.dto.MoneyTransactionRequest;
import com.bankledger.transaction.dto.TransactionResponse;
import com.bankledger.transaction.entity.Transaction;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TransactionMapper {
    Transaction toEntity(InitialFundTransactionRequest request);

    Transaction toEntity(MoneyTransactionRequest request);

    TransactionResponse toResponse(Transaction transaction);
}
