package com.bankledger.service;

import com.bankledger.dto.otp.OtpRequest;
import com.bankledger.dto.user.RegisterRequest;
import com.bankledger.dto.user.UserResponse;
import com.bankledger.entity.User;
import com.bankledger.exception.InvalidOtpException;
import com.bankledger.exception.ResourceNotFoundException;
import com.bankledger.exception.UserAlreadyExistsException;
import com.bankledger.mapper.UserMapper;
import com.bankledger.repository.UserRepository;
import com.bankledger.utils.OtpUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final OtpService otpService;
    private final EmailService emailService;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UserResponse createUser(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException("User already exists");
        }

        User user = userMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        User saved = userRepository.save(user);

        String otp = OtpUtil.generateOtp();
        OtpRequest otpRequest = new OtpRequest(saved.getEmail(), otp);
        otpService.createOtp(otpRequest);

        emailService.sendEmailVerificationMail(saved.getEmail(), saved.getName(), otp);

        return userMapper.toResponse(saved);
    }

    public User findUserByEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found with this email " + email));
    }

    public boolean existByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    @Transactional
    public UserResponse verifyEmail(OtpRequest request) {
        boolean matched = otpService.matchOtp(request);
        if (!matched) {
            throw new InvalidOtpException("Invalid OTP");
        }

        User user = findUserByEmail(request.getEmail());
        user.setEmailVerified(true);

        otpService.deleteAllOtp(request.getEmail());

        return userMapper.toResponse(user);
    }

    public User findSystemUser() {
        return userRepository.findByRole("SYSTEM").orElseThrow(() -> new ResourceNotFoundException("System account not found"));
    }
}
