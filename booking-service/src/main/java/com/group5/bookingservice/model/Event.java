package com.group5.bookingservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Event {
    private int id;
    private String event_name;
    private String event_description;
    private LocalDateTime event_date_time;
    private int capacity;
    private String location;
}
