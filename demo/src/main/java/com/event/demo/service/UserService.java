package com.event.demo.service;

import com.event.demo.entity.User;
import com.event.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Get all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Get user by ID
    public Optional<User> getUserById(long id) {
        return userRepository.findById(id);
    }

    // Save or update user
    public User saveEntry(User user) {
        return userRepository.save(user);
    }

    // Delete user by ID
    public void deleteUser(long id) {
        userRepository.deleteById(id);
    }

    // Optional: find user by email (useful for security)
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
