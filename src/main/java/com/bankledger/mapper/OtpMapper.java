package com.bankledger.mapper;

import com.bankledger.dto.otp.OtpRequest;
import com.bankledger.entity.Otp;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OtpMapper {
    Otp toEntity(OtpRequest request);
}
