package com.vikash.User.user.dto;

import com.vikash.User.user.userservice.User;

public final class UserMapper {

    private UserMapper() {}

    public static User toEntity(UserCreateRequest dto) {
        return User.builder()
                .fullName(dto.fullName())
                .email(dto.email())
                .phone(dto.phone())
                .active(true)
                .build();
    }

    public static void updateEntity(User user, UserUpdateRequest dto) {
        user.setFullName(dto.fullName());
        user.setEmail(dto.email());
        user.setPhone(dto.phone());
        if (dto.active() != null) {
            user.setActive(dto.active());
        }
    }

    public static UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getPhone(),
                user.getActive(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }
}
