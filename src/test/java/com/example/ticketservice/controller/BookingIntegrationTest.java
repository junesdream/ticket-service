package com.example.ticketservice.controller;

import com.example.ticketservice.model.Event;
import com.example.ticketservice.repository.EventRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@AutoConfigureMockMvc
public class BookingIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EventRepository eventRepository;

    private Long savedEventId;

    @BeforeEach
    void setup() {
        eventRepository.deleteAll();
        // Create a test event
        Event event = new Event();
        event.setName("Konzert");
        event.setAvailableSeats(10);
        Event saved = eventRepository.save(event);
        savedEventId = saved.getId();
    }

    @Test
    public void shouldBookTicketSuccessfullyViaApi() throws Exception {
        // Call the API: Book 3 Tickets for event
        mockMvc.perform(post("/api/events/" + savedEventId + "/book")
                        .param("amount", "3"))
                .andExpect(status().isOk())
                .andExpect(content().string("Booking successfully for 3 Persons!"));

        // Check the database: Are there 7 spots now?
        Event updatedEvent = eventRepository.findById(savedEventId).get();
        assertEquals(7, updatedEvent.getAvailableSeats());
    }
}