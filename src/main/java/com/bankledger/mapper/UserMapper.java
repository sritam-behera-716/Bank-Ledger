package com.bankledger.mapper;

import com.bankledger.dto.user.RegisterRequest;
import com.bankledger.dto.user.UserResponse;
import com.bankledger.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toEntity(RegisterRequest request);

    UserResponse toResponse(User user);
}
