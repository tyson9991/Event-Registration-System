package com.event.demo.service;

import com.event.demo.entity.Event;
import com.event.demo.repository.EventRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EventServiceTest {

    @Mock
    private EventRepository eventRepository;

    @InjectMocks
    private EventService eventService;

    private Event event;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        event = new Event();
        event.setId(1L);
        event.setTitle("Concert");
    }

    @Test
    void testSaveEvent() {
        when(eventRepository.save(any(Event.class))).thenReturn(event);
        eventService.saveEntry(event);
        verify(eventRepository, times(1)).save(event);
    }

    @Test
    void testGetAllEvents() {
        when(eventRepository.findAll()).thenReturn(Arrays.asList(event));
        List<Event> events = eventService.getAllEvents();
        assertFalse(events.isEmpty());
        assertEquals(1, events.size());
    }

    @Test
    void testGetEventById() {
        when(eventRepository.findById(1L)).thenReturn(Optional.of(event));
        Optional<Event> found = eventService.getEventById(1L);
        assertTrue(found.isPresent());
        assertEquals("Concert", found.get().getTitle());
    }

    @Test
    void testDeleteEvent() {
        doNothing().when(eventRepository).deleteById(1L);
        eventService.deleteEventById(1L);
        verify(eventRepository, times(1)).deleteById(1L);
    }
}
