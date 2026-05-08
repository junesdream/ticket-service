package com.example.ticketservice.service;


import com.example.ticketservice.model.Event;
import com.example.ticketservice.repository.EventRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    @Autowired
    private EventRepository eventRepository;

    // Show all products
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    //Save the Event
    public Event saveEvent(Event event) {
        return eventRepository.save(event);
    }

    public boolean hasAvailableSeats(Long id) {
        return eventRepository.findById(id)
                .map(event -> event.getAvailableSeats() > 0)
                .orElse(false);
    }

    // Check repository
    @Transactional
    public boolean bookTicket(Long eventId, int amount) {
        return eventRepository.findById(eventId).map(event -> {
            if (event.getAvailableSeats() >= amount) {
                event.setAvailableSeats(event.getAvailableSeats() - amount);
                eventRepository.save(event);
                return true;
            }
            return false;
        }).orElse(false);
    }
}
