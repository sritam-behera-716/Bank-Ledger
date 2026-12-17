package com.bankledger.otp.mapper;

import com.bankledger.otp.dto.OtpRequest;
import com.bankledger.otp.entity.Otp;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OtpMapper {
    Otp toEntity(OtpRequest request);
}
