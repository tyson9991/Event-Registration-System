package com.event.demo.controller;

import com.event.demo.entity.Event;
import com.event.demo.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/event")
public class EventController {

    @Autowired
    private EventService eventService;

    @GetMapping
    public ResponseEntity<?> getAllEvents() {
        List<Event> events = eventService.getAllEvents();
        return (events != null && !events.isEmpty()) ? ResponseEntity.ok(events) :
                ResponseEntity.notFound().build();
    }

    @GetMapping("/id/{eventId}")
    public ResponseEntity<?> getEventById(@PathVariable long eventId) {
        Optional<Event> event = eventService.getEventById(eventId);
        return event.isPresent() ? ResponseEntity.ok(event.get()) :
                ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<?> createEvent(@RequestBody Event event) {
        try {
            eventService.saveEntry(event);
            return ResponseEntity.status(HttpStatus.CREATED).build();
        } catch(Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error creating event");
        }
    }

    @DeleteMapping("/id/{eventId}")
    public ResponseEntity<?> deleteEventById(@PathVariable long eventId) {
        Optional<Event> event = eventService.getEventById(eventId);
        if(event.isPresent()) {
            eventService.deleteEventById(eventId);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.badRequest().build();
    }
}
