package com.bankledger.account.entity;

import com.bankledger.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@EqualsAndHashCode(callSuper = true)
@Document(collection = "accounts")
@CompoundIndex(name = "id_status_unique", def = "{'_id': 1, 'status': 1}", unique = true)
public class Account extends BaseEntity {
    @Id
    private String id;
    @Indexed
    private String userId;
    private AccountStatus status = AccountStatus.ACTIVE;
    private String currency = "INR";
}
