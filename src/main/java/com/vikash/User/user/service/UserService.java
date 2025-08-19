package com.vikash.User.user.service;

import com.vikash.User.user.dto.UserCreateRequest;
import com.vikash.User.user.dto.UserResponse;
import com.vikash.User.user.dto.UserUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface UserService {
    UserResponse create(UserCreateRequest request);
    UserResponse getById(UUID id);
    Page<UserResponse> getAll(Pageable pageable);
    UserResponse update(UUID id, UserUpdateRequest request);
    void delete(UUID id);
    UserResponse getByEmail(String email);
}
