package com.bankledger.account.repository;

import com.bankledger.account.entity.Account;
import com.bankledger.account.entity.AccountStatus;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccountRepository extends MongoRepository<Account, String> {
    List<Account> findAllByUserId(String userId);

    Account findAccountByUserId(String userId);

    boolean existsByIdAndStatus(String id, AccountStatus status);
}
