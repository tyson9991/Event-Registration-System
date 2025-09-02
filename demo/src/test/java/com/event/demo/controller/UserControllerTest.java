package com.event.demo.controller;

import org.mockito.InjectMocks;
import org.mockito.Mock;

import com.event.demo.entity.Event;
import com.event.demo.entity.User;
import com.event.demo.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
        import static org.mockito.Mockito.*;

class UserControllerTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    private User user;
    private Event event;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        event = new Event();
        event.setId(1L);
        event.setTitle("Concert");

        user = new User();
        user.setId(1L);
        user.setName("Divyansh");
        user.setEmail("divyansh@event.com");
        user.setPassword("encoded123");
        user.setEvent(event);
    }

    @Test
    void testGetAllUsers() {
        when(userService.getAllUsers()).thenReturn(Arrays.asList(user));
        ResponseEntity<?> response = userController.getAllUsers();
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void testCreateUser() throws Exception {
        when(userService.saveEntry(any(User.class))).thenReturn(user);
        ResponseEntity<?> response = userController.createUser(user);
        assertEquals(201, response.getStatusCodeValue());
    }

    @Test
    void testGetUserById() {
        when(userService.getUserById(1L)).thenReturn(Optional.of(user));
        ResponseEntity<?> response = userController.getUserById(1L);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void testDeleteUser() {
        when(userService.getUserById(1L)).thenReturn(Optional.of(user));
        doNothing().when(userService).deleteUser(1L);

        ResponseEntity<?> response = userController.deleteUser(1L);
        assertEquals(204, response.getStatusCodeValue());
    }
}
