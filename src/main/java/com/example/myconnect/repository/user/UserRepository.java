package com.example.myconnect.repository.user;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.myconnect.entity.user.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByUsername(String username);
    boolean existsByEmail(String email);
}