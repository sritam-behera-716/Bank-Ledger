package com.bankledger.repository;

import com.bankledger.entity.Transaction;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionRepository extends MongoRepository<Transaction, String> {
    Transaction findTransactionByIdempotencyKey(String idempotencyKey);
}
