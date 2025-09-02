package com.event.demo.repository;

import com.event.demo.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {

    // Optional helper to find event by title (useful for uniqueness check)
    Optional<Event> findByTitle(String title);
}
