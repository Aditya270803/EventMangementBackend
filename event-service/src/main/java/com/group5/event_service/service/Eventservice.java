package com.group5.event_service.service;

import com.group5.event_service.model.Event;
import com.group5.event_service.repository.Eventrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Eventservice {

    @Autowired
    Eventrepo repo;

    public List<Event> getAllEvents() {
        return repo.findAll();
    }
    
    public Optional<Event> getEventById(int id) {
        return repo.findById(id);
    }
    
    public Event createEvent(Event event) {
        return repo.save(event);
    }
    
    public Event updateEvent(int id, Event eventDetails) {
        Event event = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + id));
        
        event.setEvent_name(eventDetails.getEvent_name());
        event.setEvent_description(eventDetails.getEvent_description());
        event.setEvent_date_time(eventDetails.getEvent_date_time());
        event.setCapacity(eventDetails.getCapacity());
        event.setLocation(eventDetails.getLocation());
        
        return repo.save(event);
    }
    
    public void deleteEvent(int id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Event not found with id: " + id);
        }
        repo.deleteById(id);
    }
    
    public List<Event> getAvailableEvents() {
        return repo.findAll().stream()
                .filter(event -> event.getCapacity() > 0)
                .toList();
    }
}
