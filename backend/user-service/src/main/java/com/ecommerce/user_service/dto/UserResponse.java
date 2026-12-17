package com.ecommerce.user_service.dto;

import com.ecommerce.user_service.enums.AccountStatus;
import java.time.OffsetDateTime;

public record UserResponse(
    Long userId,
    String email,
    AccountStatus accountStatus,
    OffsetDateTime joinedAt
){}
