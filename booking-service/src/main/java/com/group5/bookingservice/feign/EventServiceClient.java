package com.group5.bookingservice.feign;

import com.group5.bookingservice.model.Event;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "event-service")
public interface EventServiceClient {
    
    @GetMapping("/events/{id}")
    Event getEventById(@PathVariable("id") int id);
    
    @PutMapping("/events/{id}")
    Event updateEvent(@PathVariable("id") int id, @RequestBody Event event);
}
