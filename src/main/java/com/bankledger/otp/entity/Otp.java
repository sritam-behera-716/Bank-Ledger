package com.bankledger.otp.entity;

import com.bankledger.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Data
@EqualsAndHashCode(callSuper = true)
@Document(collection = "otps")
public class Otp extends BaseEntity {
    @Id
    private String id;
    @Indexed(unique = true)
    private String email;
    private String otpHash;
    @Indexed(expireAfter = "0s")
    private Instant expiredAt;
}
