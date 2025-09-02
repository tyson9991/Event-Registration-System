package com.event.demo.service;

import com.event.demo.entity.Event;
import com.event.demo.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    // Get all events
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    // Get event by ID
    public Optional<Event> getEventById(long id) {
        return eventRepository.findById(id);
    }

    // Save or update event
    public void saveEntry(Event event) {
        eventRepository.save(event);
    }

    // Delete event by ID
    public void deleteEventById(long id) {
        eventRepository.deleteById(id);
    }

    // Optional: find event by title (useful for uniqueness check)
    public Optional<Event> getEventByTitle(String title) {
        return eventRepository.findByTitle(title);
    }
}
