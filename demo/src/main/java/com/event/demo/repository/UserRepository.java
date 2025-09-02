package com.event.demo.repository;

import com.event.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Optional helper to find user by email (useful for login/security)
    Optional<User> findByEmail(String email);
}
