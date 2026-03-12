package com.example.SpringSecurity.repo;

import com.example.SpringSecurity.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsersRepo extends JpaRepository<Users, Long> {

    // Find a user by username (for authentication)
    Optional<Users> findByUsername(String username);

    // Check if a username already exists
    boolean existsByUsername(String username);
}