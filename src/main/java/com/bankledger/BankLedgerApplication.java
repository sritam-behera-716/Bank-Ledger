package com.bankledger;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@EnableMongoAuditing
@SpringBootApplication
public class BankLedgerApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankLedgerApplication.class, args);
    }

}
