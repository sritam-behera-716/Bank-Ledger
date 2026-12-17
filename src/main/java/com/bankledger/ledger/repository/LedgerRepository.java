package com.bankledger.ledger.repository;

import com.bankledger.ledger.entity.Ledger;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

@Repository
public interface LedgerRepository extends MongoRepository<Ledger, String> {
    @Aggregation(pipeline = {
            """
                    {
                        $match: {
                            accountId: ?0
                        }
                    }
                    """,
            """
                    {
                        $group: {
                            _id: "$accountId",
                            balance: {
                                $sum: {
                                    $cond: [
                                        { $eq: ["$type", "CREDIT"] },
                                        "$amount",
                                        { $multiply: ["$amount", -1] }
                                    ]
                                }
                            }
                        }
                    }
                    """
    })
    BigDecimal calculateBalance(String accountId);

    Page<Ledger> findLedgerByAccountId(String accountId, Pageable pageable);
}
