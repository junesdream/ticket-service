package com.example.ticketservice.service;

import com.example.ticketservice.model.Event;
import com.example.ticketservice.repository.EventRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BookingServiceTest {

    @Mock
    private EventRepository eventRepository;
    @InjectMocks
    private BookingService bookingService;

    @Test
    public void shouldReturnTrue_WhenSeatsAreAvailable() {
        // GIVEN
        Event testEvent = new Event();
        testEvent.setId(1L);
        testEvent.setAvailableSeats(5);

        when(eventRepository.findById(1L)).thenReturn(Optional.of(testEvent));

        // WHEN
        boolean result = bookingService.hasAvailableSeats(1L);

        // THEN
        assertTrue(result);
    }

    @Test
    public void shouldReturnFalse_WhenNoSeatsLeft() {
        // GIVEN
        Event emptyEvent = new Event();
        emptyEvent.setId(2L);
        emptyEvent.setAvailableSeats(0);

        when(eventRepository.findById(2L)).thenReturn(Optional.of(emptyEvent));

        // WHEN
        boolean result = bookingService.hasAvailableSeats(2L);

        // THEN
        assertFalse(result);
    }

    @Test
    public void shouldDecreaseSeats_WhenBookingIsSuccessful() {
        // GIVEN
        Event event = new Event();
        event.setId(1L);
        event.setAvailableSeats(10);
        when(eventRepository.findById(1L)).thenReturn(Optional.of(event));

        // WHEN
        boolean result = bookingService.bookTicket(1L, 2);

        // THEN
        assertTrue(result);
        assertEquals(8, event.getAvailableSeats());
    }
}