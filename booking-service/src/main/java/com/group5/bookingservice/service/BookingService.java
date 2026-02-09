package com.group5.bookingservice.service;

import com.group5.bookingservice.feign.EventServiceClient;
import com.group5.bookingservice.model.Booking;
import com.group5.bookingservice.model.Event;
import com.group5.bookingservice.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private EventServiceClient eventServiceClient;
    
    @Transactional
    public Booking createBooking(Booking booking) {
        Event event = eventServiceClient.getEventById(booking.getEventId());
        
        if (event == null) {
            throw new RuntimeException("Event not found with id: " + booking.getEventId());
        }
        
        if (event.getCapacity() < booking.getNumberOfTickets()) {
            throw new RuntimeException("Not enough tickets available. Available: " + event.getCapacity());
        }
        
        event.setCapacity(event.getCapacity() - booking.getNumberOfTickets());
        eventServiceClient.updateEvent(booking.getEventId(), event);
        
        booking.setBookingStatus("CONFIRMED");
        return bookingRepository.save(booking);
    }
    
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
    
    public Optional<Booking> getBookingById(Long id) {
        return bookingRepository.findById(id);
    }
    
    public List<Booking> getBookingsByUserId(Long userId) {
        return bookingRepository.findByUserId(userId);
    }
    
    public List<Booking> getBookingsByEventId(Integer eventId) {
        return bookingRepository.findByEventId(eventId);
    }
    
    @Transactional
    public Booking cancelBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + id));
        
        if ("CANCELLED".equals(booking.getBookingStatus())) {
            throw new RuntimeException("Booking is already cancelled");
        }
        
        Event event = eventServiceClient.getEventById(booking.getEventId());
        if (event != null) {
            event.setCapacity(event.getCapacity() + booking.getNumberOfTickets());
            eventServiceClient.updateEvent(booking.getEventId(), event);
        }
        
        booking.setBookingStatus("CANCELLED");
        return bookingRepository.save(booking);
    }
    
    public void deleteBooking(Long id) {
        if (!bookingRepository.existsById(id)) {
            throw new RuntimeException("Booking not found with id: " + id);
        }
        bookingRepository.deleteById(id);
    }
}
