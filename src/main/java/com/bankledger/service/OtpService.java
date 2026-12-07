package com.bankledger.service;

import com.bankledger.dto.otp.OtpRequest;
import com.bankledger.entity.Otp;
import com.bankledger.exception.OtpExpiredException;
import com.bankledger.exception.ResourceNotFoundException;
import com.bankledger.mapper.OtpMapper;
import com.bankledger.repository.OtpRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
@RequiredArgsConstructor
public class OtpService {
    private final OtpRepository otpRepository;
    private final OtpMapper otpMapper;
    private final PasswordEncoder passwordEncoder;

    public void createOtp(OtpRequest request) {
        Otp otp = otpMapper.toEntity(request);
        otp.setOtpHash(passwordEncoder.encode(request.getOtp()));
        otp.setExpiredAt(Instant.now().plus(5, ChronoUnit.MINUTES));
        otpRepository.save(otp);
    }

    public boolean matchOtp(OtpRequest request) {
        Otp otp = otpRepository.findByEmail(request.getEmail()).orElseThrow(() -> new ResourceNotFoundException("Otp not found"));

        if (Instant.now().isAfter(otp.getExpiredAt())) {
            throw new OtpExpiredException("Otp has expired");
        }

        return passwordEncoder.matches(request.getOtp(), otp.getOtpHash());
    }

    public void deleteAllOtp(String email) {
        otpRepository.deleteAllByEmail(email);
    }
}
