package com.vikash.User.user.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

public record UserResponse(
        UUID id,
        String fullName,
        String email,
        String phone,
        Boolean active,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt
) {}
