package com.bankledger.transaction.repository;

import com.bankledger.transaction.entity.Transaction;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionRepository extends MongoRepository<Transaction, String> {
    Transaction findTransactionByIdempotencyKey(String idempotencyKey);
}
