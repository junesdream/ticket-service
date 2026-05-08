package com.example.ticketservice.controller;

import com.example.ticketservice.model.Event;
import com.example.ticketservice.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    // Call all events
    @GetMapping
    public List<Event> getAllEvents() {
        return bookingService.getAllEvents();
    }

    // Create a new event
    @PostMapping
    public Event createEvent(@RequestBody Event event) {
        return bookingService.saveEvent(event);
    }

    // Book a new Ticket
    // URL: /api/events/1/book?amount=2
    @PostMapping("/{id}/book")
    public String bookTicket(@PathVariable Long id, @RequestParam int amount) {
        boolean success = bookingService.bookTicket(id, amount);
        if (success) {
            return "Booking successfully for " + amount + " Persons!";
        } else {
            return "Booking error. Not enough Ticket for this event!.";
        }
    }
}