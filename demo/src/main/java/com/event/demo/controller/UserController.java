package com.event.demo.controller;

import com.event.demo.entity.User;
import com.event.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping
    public ResponseEntity<?> getAllUsers() {
        List<User> list = userService.getAllUsers();
        return list.isEmpty() ? ResponseEntity.notFound().build() :
                ResponseEntity.ok(list);
    }

    @GetMapping("/id/{userId}")
    public ResponseEntity<?> getUserById(@PathVariable long userId) {
        Optional<User> user = userService.getUserById(userId);
        return user.isPresent() ? ResponseEntity.ok(user.get()) :
                ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody User user) {
        try {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            userService.saveEntry(user);
            return ResponseEntity.status(HttpStatus.CREATED).body(user);
        } catch(Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error creating user");
        }
    }


    @DeleteMapping("/id/{userId}")
    public ResponseEntity<?> deleteUser(@PathVariable long userId) {
        Optional<User> user = userService.getUserById(userId);
        if(user.isPresent()) {
            userService.deleteUser(userId);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
