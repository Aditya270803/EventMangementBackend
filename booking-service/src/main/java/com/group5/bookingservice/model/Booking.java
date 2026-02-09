package com.group5.bookingservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "bookings")
@AllArgsConstructor
@NoArgsConstructor
public class Booking {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private Integer eventId;
    private Integer numberOfTickets;
    private String bookingStatus; // PENDING, CONFIRMED, CANCELLED
    private LocalDateTime bookingDate;
    
    @PrePersist
    protected void onCreate() {
        bookingDate = LocalDateTime.now();
        if (bookingStatus == null) {
            bookingStatus = "PENDING";
        }
    }
}
