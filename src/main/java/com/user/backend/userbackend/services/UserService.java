package com.user.backend.userbackend.services;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.lang.NonNull;

import com.user.backend.userbackend.models.User;

public interface UserService {
    List<User> findAll();

    Optional<User> findById(@NonNull Long id);

    User save(User user);

    void deleteById(Long id);

    Page<User> findAll(Pageable pageable);

}
