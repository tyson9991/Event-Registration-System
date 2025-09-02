package com.event.demo.controller;

import com.event.demo.entity.Event;
import com.event.demo.service.EventService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class EventControllerTest {

    @Mock
    private EventService eventService;

    @InjectMocks
    private EventController eventController;

    private Event event;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        event = new Event();
        event.setId(1L);
        event.setTitle("Concert");
    }

    @Test
    void testCreateEvent() {
        doNothing().when(eventService).saveEntry(any(Event.class));

        ResponseEntity<?> response = eventController.createEvent(event);

        assertEquals(201, response.getStatusCodeValue());
        verify(eventService, times(1)).saveEntry(event);
    }

    @Test
    void testGetAllEvents() {
        List<Event> events = new ArrayList<>();
        events.add(event);

        when(eventService.getAllEvents()).thenReturn(events);

        ResponseEntity<?> response = eventController.getAllEvents();

        assertEquals(200, response.getStatusCodeValue());
        verify(eventService, times(1)).getAllEvents();
    }

    @Test
    void testGetEventById() {
        when(eventService.getEventById(1L)).thenReturn(Optional.of(event));

        ResponseEntity<?> response = eventController.getEventById(1L);

        assertEquals(200, response.getStatusCodeValue());
        verify(eventService, times(1)).getEventById(1L);
    }

    @Test
    void testDeleteEventById() {
        when(eventService.getEventById(1L)).thenReturn(Optional.of(event));
        doNothing().when(eventService).deleteEventById(1L);

        ResponseEntity<?> response = eventController.deleteEventById(1L);

        assertEquals(204, response.getStatusCodeValue());
        verify(eventService, times(1)).deleteEventById(1L);
    }
}
