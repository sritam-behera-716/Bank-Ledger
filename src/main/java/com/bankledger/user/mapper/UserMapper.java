package com.bankledger.user.mapper;

import com.bankledger.user.dto.RegisterRequest;
import com.bankledger.user.dto.UserResponse;
import com.bankledger.user.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toEntity(RegisterRequest request);

    UserResponse toResponse(User user);
}
