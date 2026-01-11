package com.role.role_based.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.role.role_based.model.User;

public interface UserRepository extends JpaRepository <User, Long> {
    Optional<User> fidnByUsername(String username);
}
