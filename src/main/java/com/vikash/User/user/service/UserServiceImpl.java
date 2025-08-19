package com.vikash.User.user.service;

import com.vikash.User.user.dto.UserCreateRequest;
import com.vikash.User.user.dto.UserMapper;
import com.vikash.User.user.dto.UserResponse;
import com.vikash.User.user.dto.UserUpdateRequest;
import com.vikash.User.user.exception.EmailAlreadyExistsException;
import com.vikash.User.user.exception.ResourceNotFoundException;
import com.vikash.User.user.repository.UserRepository;
import com.vikash.User.user.userservice.User;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository repository;

    @Override
    public UserResponse create(UserCreateRequest request) {
        if (repository.existsByEmail(request.email())) {
            throw new EmailAlreadyExistsException("Email already exists: " + request.email());
        }
        User user = UserMapper.toEntity(request);
        return UserMapper.toResponse(repository.save(user));
    }

    @Override
    public UserResponse getById(UUID id) {
        User user = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
        return UserMapper.toResponse(user);
    }

    @Override
    public Page<UserResponse> getAll(Pageable pageable) {
        return repository.findAll(pageable).map(UserMapper::toResponse);
    }

    @Override
    public UserResponse update(UUID id, UserUpdateRequest request) {
        User user = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));

        if (!user.getEmail().equals(request.email()) && repository.existsByEmail(request.email())) {
            throw new EmailAlreadyExistsException("Email already exists: " + request.email());
        }

        UserMapper.updateEntity(user, request);
        return UserMapper.toResponse(repository.save(user));
    }

    @Override
    public void delete(UUID id) {
        User user = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
        repository.delete(user);
    }

    @Override
    public UserResponse getByEmail(String email) {
        User user = repository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
        return UserMapper.toResponse(user);
    }
}